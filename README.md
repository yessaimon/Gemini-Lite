# Gemini Lite

Gemini Lite is a lightweight Xposed module that optimizes the Google Gemini interface on low-end and mid-range Android devices. It disables heavy shaders, gradient animations, background blur, and typing micro-vibrations to reduce GPU load and eliminate UI lag while preserving smooth text streaming.

## Features

- Disables heavy shaders and gradients (`RuntimeShader`, `SweepGradient`, `LinearGradient`, `RadialGradient`)
- Stops infinite loop animations and spinning vector drawables (`ValueAnimator`, `AnimatedVectorDrawable`)
- Removes window background blur, `RenderEffect`, and unnecessary hardware layers
- Blocks typing micro-vibrations during response streaming
- Suppresses background Firebase analytics events

## Requirements

- Android 8.0 and above (Android 12+ for shader and blur hooks)
- Xposed framework (LSPosed or compatible)
- Google App (`com.google.android.googlequicksearchbox`)

## License

This project follows GNU General Public License v3.0.
