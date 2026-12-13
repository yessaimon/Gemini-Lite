# Gemini Lite

<details open>
<summary><b>🇬🇧 English</b></summary>

<br>

Gemini Lite is a lightweight Xposed module that optimizes the Google Gemini interface on low-end and mid-range Android devices. It disables heavy shaders, gradient animations, background blur, typing micro-vibrations, and background telemetry to reduce GPU/CPU load and eliminate UI lag while preserving smooth text streaming.

### Features

- Disables heavy shaders and gradients (`RuntimeShader`, `SweepGradient`, `LinearGradient`, `RadialGradient`)
- Stops infinite loop animations and spinning vector drawables (`ValueAnimator`, `AnimatedVectorDrawable`)
- Removes window background blur, `RenderEffect`, and unnecessary hardware layers
- Blocks typing micro-vibrations during response streaming
- Blocks Google telemetry (`ClearcutLogger`, Firebase Analytics, and background `/log` network requests)

### Caveats & Notes

- **Affects the entire Google App:** Because Gemini runs inside the main Google package (`com.google.android.googlequicksearchbox`), visual effects, gradients, and animations will also be stripped from Google Search, Discover feed, and Google Assistant.
- **Made for personal use:** I built this module primarily for myself since I only use Gemini and don't use standard Google App features — keep this in mind if you rely on full UI animations in Google Search or Discover.

### Requirements

- Android 8.0 and above (Android 12+ for shader and blur hooks)
- Xposed framework (LSPosed or compatible)
- Google App (`com.google.android.googlequicksearchbox`)

### License

This project follows MIT License.

</details>

<details>
<summary><b>🇷🇺 Русский</b></summary>

<br>

Gemini Lite — лёгкий Xposed-модуль для оптимизации интерфейса Google Gemini на слабых и среднебюджетных Android-устройствах. Он отключает тяжёлые шейдеры, градиентные анимации, размытие фона, микровибрации при печати и фоновую телеметрию, снижая нагрузку на GPU/CPU и убирая лаги интерфейса при сохранении плавного вывода текста.

### Возможности

- Отключает тяжёлые шейдеры и градиенты (`RuntimeShader`, `SweepGradient`, `LinearGradient`, `RadialGradient`)
- Останавливает бесконечные анимации и вращающиеся векторные иконки (`ValueAnimator`, `AnimatedVectorDrawable`)
- Убирает размытие фона окна, `RenderEffect` и лишние аппаратные слои GPU
- Блокирует микровибрации во время потоковой генерации ответа
- Вырезает телеметрию Google (`ClearcutLogger`, Firebase Analytics и фоновые сетевые запросы на `/log`)

### Нюансы и особенности

- **Затрагивает всё приложение Google:** Так как Gemini работает внутри основного пакета Google (`com.google.android.googlequicksearchbox`), визуальные эффекты, градиенты и анимации также урезаются в обычном Поиске Google, ленте Discover и Ассистенте.
- **Сделано под себя:** Модуль изначально писался для личного использования (я пользуюсь только Gemini и не использую остальной функционал приложения Google), поэтому учитывайте это, если вам важны стандартные анимации в самом приложении Google.

### Требования

- Android 8.0 и выше (Android 12+ для отключения шейдеров и размытия)
- Xposed-фреймворк (LSPosed или совместимый)
- Приложение Google (`com.google.android.googlequicksearchbox`)

### Лицензия

Проект распространяется под лицензией MIT License.

</details>
