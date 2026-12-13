# Gemini Lite

<details open>
<summary><b>🇬🇧 English</b></summary>

<br>

Gemini Lite is a lightweight Xposed module that optimizes the Google Gemini interface on low-end and mid-range Android devices. It disables heavy shaders, gradient animations, background blur, and typing micro-vibrations to reduce GPU load and eliminate UI lag while preserving smooth text streaming.

### Features

- Disables heavy shaders and gradients (`RuntimeShader`, `SweepGradient`, `LinearGradient`, `RadialGradient`)
- Stops infinite loop animations and spinning vector drawables (`ValueAnimator`, `AnimatedVectorDrawable`)
- Removes window background blur, `RenderEffect`, and unnecessary hardware layers
- Blocks typing micro-vibrations during response streaming
- Suppresses background Firebase analytics events

### Requirements

- Android 8.0 and above (Android 12+ for shader and blur hooks)
- Xposed framework (LSPosed or compatible)
- Google App (`com.google.android.googlequicksearchbox`)

### License

This project follows GNU General Public License v3.0.

</details>

<details>
<summary><b>🇷🇺 Русский</b></summary>

<br>

Gemini Lite — лёгкий Xposed-модуль для оптимизации интерфейса Google Gemini на слабых и среднебюджетных Android-устройствах. Он отключает тяжёлые шейдеры, градиентные анимации, размытие фона и микровибрации при печати, снижая нагрузку на GPU и убирая лаги интерфейса при сохранении плавного вывода текста.

### Возможности

- Отключает тяжёлые шейдеры и градиенты (`RuntimeShader`, `SweepGradient`, `LinearGradient`, `RadialGradient`)
- Останавливает бесконечные анимации и вращающиеся векторные иконки (`ValueAnimator`, `AnimatedVectorDrawable`)
- Убирает размытие фона окна, `RenderEffect` и лишние аппаратные слои GPU
- Блокирует микровибрации во время потоковой генерации ответа
- Подавляет фоновую отправку аналитики Firebase

### Требования

- Android 8.0 и выше (Android 12+ для отключения шейдеров и размытия)
- Xposed-фреймворк (LSPosed или совместимый)
- Приложение Google (`com.google.android.googlequicksearchbox`)

### Лицензия

Проект распространяется под лицензией GNU General Public License v3.0.

</details>
