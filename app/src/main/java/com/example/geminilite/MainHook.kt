package com.example.geminilite

import android.animation.ValueAnimator
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.graphics.Shader
import android.graphics.SweepGradient
import android.graphics.drawable.AnimatedVectorDrawable
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.View
import android.view.Window
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage
import java.io.IOException
import java.net.URL

class MainHook : IXposedHookLoadPackage {

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (lpparam.packageName != "com.google.android.googlequicksearchbox") return

        fun hookSafe(tag: String, action: () -> Unit) {
            try {
                action()
            } catch (t: Throwable) {
                XposedBridge.log("GeminiLite [$tag] err: ${t.javaClass.simpleName}: ${t.message}")
            }
        }

        XposedBridge.log("GeminiLite Pure Optimization + NoTelemetry: Запуск в ${lpparam.processName}")

        hookSafe("ValueAnimator.start") {
            XposedHelpers.findAndHookMethod(
                ValueAnimator::class.java, "start",
                object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        val animator = param.thisObject as ValueAnimator
                        if (animator.repeatCount == ValueAnimator.INFINITE) {
                            param.result = null
                        }
                    }
                }
            )
        }

        hookSafe("AnimatedVectorDrawable.start") {
            XposedHelpers.findAndHookMethod(
                AnimatedVectorDrawable::class.java, "start",
                object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        param.result = null
                    }
                }
            )
        }

        hookSafe("Paint.setShader") {
            XposedHelpers.findAndHookMethod(
                Paint::class.java, "setShader",
                Shader::class.java,
                object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        val shader = param.args[0] ?: return
                        val isRuntime = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && shader is RuntimeShader
                        if (isRuntime || shader is SweepGradient || shader is LinearGradient || shader is RadialGradient) {
                            param.args[0] = null
                        }
                    }
                }
            )
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            hookSafe("Window.setBackgroundBlurRadius") {
                XposedHelpers.findAndHookMethod(
                    Window::class.java, "setBackgroundBlurRadius",
                    Int::class.javaPrimitiveType,
                    object : XC_MethodHook() {
                        override fun beforeHookedMethod(param: MethodHookParam) {
                            param.args[0] = 0
                        }
                    }
                )
            }
            hookSafe("View.setRenderEffect") {
                XposedHelpers.findAndHookMethod(
                    View::class.java, "setRenderEffect",
                    RenderEffect::class.java,
                    object : XC_MethodHook() {
                        override fun beforeHookedMethod(param: MethodHookParam) {
                            param.args[0] = null
                        }
                    }
                )
            }
        }

        hookSafe("View.setLayerType") {
            XposedHelpers.findAndHookMethod(
                View::class.java, "setLayerType",
                Int::class.javaPrimitiveType,
                Paint::class.java,
                object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        if (param.args[0] == View.LAYER_TYPE_HARDWARE) {
                            param.args[0] = View.LAYER_TYPE_NONE
                        }
                    }
                }
            )
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            hookSafe("Vibrator.vibrate") {
                XposedHelpers.findAndHookMethod(
                    Vibrator::class.java, "vibrate",
                    VibrationEffect::class.java,
                    object : XC_MethodHook() {
                        override fun beforeHookedMethod(param: MethodHookParam) {
                            param.result = null
                        }
                    }
                )
            }
        }

        hookSafe("ClearcutLogger") {
            val clearcutBuilder = XposedHelpers.findClassIfExists(
                "com.google.android.gms.clearcut.ClearcutLogger\$LogEventBuilder",
                lpparam.classLoader
            )
            if (clearcutBuilder != null) {
                XposedBridge.hookAllMethods(clearcutBuilder, "log", object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        param.result = null
                    }
                })
            }
        }

        hookSafe("FirebaseAnalytics") {
            val analyticsClass = XposedHelpers.findClassIfExists(
                "com.google.firebase.analytics.FirebaseAnalytics",
                lpparam.classLoader
            )
            if (analyticsClass != null) {
                XposedHelpers.findAndHookMethod(
                    analyticsClass, "logEvent",
                    String::class.java,
                    Bundle::class.java,
                    object : XC_MethodHook() {
                        override fun beforeHookedMethod(param: MethodHookParam) {
                            param.result = null
                        }
                    }
                )
                XposedHelpers.findAndHookMethod(
                    analyticsClass, "setAnalyticsCollectionEnabled",
                    Boolean::class.javaPrimitiveType,
                    object : XC_MethodHook() {
                        override fun beforeHookedMethod(param: MethodHookParam) {
                            param.args[0] = false
                        }
                    }
                )
            }
        }

        hookSafe("TelemetryNetworkBlock") {
            val blockedHosts = listOf(
                "firebaselogging-pa.googleapis.com",
                "firebaselogging.googleapis.com",
                "play.googleapis.com",
                "crashlyticsreports-pa.googleapis.com",
                "firebase-settings.crashlytics.com",
                "firebaseinstallations.googleapis.com",
                "device-provisioning.googleapis.com",
                "app-measurement.com",
                "google-analytics.com",
                "ssl.google-analytics.com",
                "stats.g.doubleclick.net",
                "adservice.google.com"
            )
            XposedHelpers.findAndHookMethod(
                URL::class.java, "openConnection",
                object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        val url = param.thisObject as URL
                        val host = url.host?.lowercase() ?: return
                        val path = url.path?.lowercase() ?: ""
                        if (blockedHosts.any { host == it || host.endsWith(".$it") } || path.contains("/log")) {
                            param.throwable = IOException("Blocked telemetry by GeminiLite")
                        }
                    }
                }
            )
        }
    }
}