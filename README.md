# 🇩🇪🇺🇦 German-Ukrainian Verbs AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.german_ukrainianverbs)

> Master BOTH German and Ukrainian verbs! Learn German separable verbs and Ukrainian perfective/imperfective aspects with AI-powered assistance.

## ✨ Features

### 🎨 Premium UI/UX
- **Stunning Glassmorphism Design** - Frosted glass effects with backdrop blur
- **Dark/Light Mode** - Seamless theme switching with persistent preferences
- **Edge-to-Edge Display** - Immersive full-screen experience
- **Smooth Animations** - Spring physics and gradient transitions
- **Floating Navigation** - Glass-effect bottom navigation bar

### 🇩🇪 German Verbs System
- **Separable Verbs** - Learn how prefixes split: `aufstehen → ich stehe auf`
- **Inseparable Verbs** - Prefixes that never split: `verstehen → ich verstehe`
- **6 Tenses** - Present, Präteritum, Perfect, Pluperfect, Future I & II
- **Modal Verbs** - können, müssen, wollen, dürfen, sollen, mögen
- **Strong/Weak Conjugation** - Master different patterns
- **100+ Verbs** - Most frequently used German verbs

### 🇺🇦 Ukrainian Verbs System
- **Perfective/Imperfective Aspects** - Like Polish, most verbs come in pairs
- **3 Tenses** - Past, Present, Future (simpler than German!)
- **Critical Aspect Rules:**
  - **Imperfective** = ALL 3 tenses (past, present, future)
  - **Perfective** = NO present tense (only past and future)
- **Gender Agreement** - Past tense changes by gender: писав/писала/писало
- **Future Forms:**
  - Perfective: Simple future (напишу, напишеш)
  - Imperfective: Compound future (буду писати)
- **Cyrillic Support** - Full Ukrainian alphabet with transliteration
- **100+ Verb Pairs** - Essential Ukrainian verbs

### 🤖 AI Integration (Pollinations AI)
- **Temperature: 1.0** - Balanced creativity for educational responses
- **Context-Aware Explanations** - Detailed verb analysis
- **Dual-Language Support** - Answers for both German and Ukrainian
- **Chat Assistant** - Ask anything about grammar and usage
- **Conversation History** - Maintains last 5 messages for context
- **Offline Fallbacks** - Graceful error handling

### 📷 Object Scanner (ML Kit)
- **Real-Time Detection** - Instant object recognition
- **Dual-Language Output** - Verbs in BOTH German and Ukrainian
- **German Results:**
  - Noun with article (der/die/das)
  - Related verbs (separable/inseparable marked)
  - Conjugation examples
- **Ukrainian Results:**
  - Noun in Cyrillic
  - Verb pairs (imperfective/perfective)
  - Aspect explanations

### 🔊 Text-to-Speech
- **Dual TTS Engines:**
  - German: `de_DE` locale
  - Ukrainian: `uk_UA` locale
- **Pronunciation Practice** - Speak button on every verb form
- **Adjustable Speed** - 0.85x for learning clarity

## 🏗️ Tech Stack

### Architecture
- **MVVM + Clean Architecture** - Separation of concerns
- **Kotlin 100%** - Modern, concise, safe
- **Jetpack Compose** - Declarative UI framework
- **Hilt/Dagger** - Dependency injection
- **Room Database** - Local verb storage
- **Kotlin Coroutines & Flow** - Reactive programming

### Networking & AI
- **Ktor Client** - HTTP networking
- **Pollinations AI** - Text generation (temperature=1.0)
- **Kotlinx Serialization** - JSON parsing

### ML & Camera
- **ML Kit** - Object detection and text recognition
- **CameraX** - Modern camera API
- **Android TTS** - Text-to-speech for both languages

### UI Components
- **Material Design 3** - Latest design system
- **Custom Glassmorphic Components:**
  - `GlassmorphicCard` - Frosted glass effect
  - `AnimatedGradientButton` - Spring-animated buttons
  - `PremiumCard` - Gradient-bordered cards
  - `PulsingIcon` - Breathing animations
  - `StatCard` - Metric displays
  - `AnimatedProgressBar` - Smooth progress indicators

### Build System
- **KSP (Kotlin Symbol Processing)** - NOT KAPT (Java 17+ compatible)
- **Gradle Kotlin DSL** - Type-safe build scripts
- **Min SDK 26** - Android 8.0+
- **Target SDK 34** - Android 14

## 📱 Screens

1. **Home** - Stats, feature cards, quick actions
2. **German Verbs** - Searchable list, type filters
3. **German Verb Detail** - Full conjugation, AI explanations, TTS
4. **Ukrainian Verbs** - Searchable verb pairs
5. **Ukrainian Verb Detail** - Aspect comparison, gender forms, TTS
6. **Scanner** - ML Kit object detection with dual-language verbs
7. **Chat** - AI assistant for grammar questions

## 🎯 Unique Features

### German Verb Mechanics
```
Separable: aufstehen (to get up)
├─ Present: ich stehe auf (prefix goes to end!)
├─ Perfect: ich bin aufgestanden (ge- goes BETWEEN)
└─ Modal: ich muss aufstehen (stays together)

Inseparable: verstehen (to understand)
├─ Present: ich verstehe (prefix stays)
└─ Perfect: ich habe verstanden (NO ge- prefix!)
```

### Ukrainian Aspect System
```
Imperfective: писати (to write - ongoing)
├─ Past: писав/писала/писало/писали (gender!)
├─ Present: пишу, пишеш, пише... (HAS present!)
└─ Future: буду писати (compound with буду)

Perfective: написати (to write - completed)
├─ Past: написав/написала/написало/написали
├─ Present: ❌ NONE! (perfective has NO present)
└─ Future: напишу, напишеш... (simple future)
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 17+
- Android SDK 34
- Kotlin 1.9.20+

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/kreggscode/German-to-Ukrainian-Verbs-Ai.git
cd German-to-Ukrainian-Verbs-Ai
```

2. **Open in Android Studio**
- File → Open → Select project folder
- Wait for Gradle sync

3. **Run the app**
- Select device/emulator
- Click Run ▶️

### Build from Command Line
```bash
./gradlew assembleDebug
```

## 📊 Project Structure

```
app/
├── src/main/
│   ├── java/com/kreggscode/german_ukrainianverbs/
│   │   ├── data/
│   │   │   ├── local/          # Room database, DAOs
│   │   │   ├── model/          # Data models
│   │   │   ├── remote/         # Pollinations AI service
│   │   │   └── repository/     # Repository pattern
│   │   ├── di/                 # Hilt modules
│   │   ├── navigation/         # Navigation setup
│   │   ├── ui/
│   │   │   ├── components/     # Reusable UI components
│   │   │   ├── screens/        # App screens
│   │   │   └── theme/          # Material theme
│   │   ├── viewmodel/          # ViewModels
│   │   ├── MainActivity.kt
│   │   └── VerbsApplication.kt
│   └── res/                    # Resources
└── build.gradle.kts
```

## 🎨 Color Scheme

### German Flag Colors
- Black: `#000000`
- Red: `#DD0000`
- Gold: `#FFCE00`

### Ukrainian Flag Colors
- Blue: `#0057B7`
- Yellow: `#FFD700`

### Primary Gradient
- Indigo: `#6366F1`
- Purple: `#8B5CF6`
- Pink: `#EC4899`

### Glassmorphism
- Glass White: `#CCFFFFFF` (80% opacity)
- Glass Black: `#CC1A1A1A` (80% opacity)

## 🔑 Key Technologies

### Pollinations AI Configuration
```kotlin
// CRITICAL: Temperature is ALWAYS 1.0
ChatRequest(
    model = "openai",
    messages = messages,
    temperature = 1.0,  // Balanced creativity
    maxTokens = 1000
)
```

### Room Database
```kotlin
@Database(
    entities = [GermanVerb::class, UkrainianVerbPair::class],
    version = 1
)
```

### KSP Configuration (NOT KAPT!)
```kotlin
// build.gradle.kts
plugins {
    id("com.google.devtools.ksp") version "1.9.20-1.0.14"
}

dependencies {
    ksp("com.google.dagger:hilt-android-compiler:2.48")
    ksp("androidx.room:room-compiler:2.6.1")
}
```

## 📝 Sample Data

### German Verbs
- aufstehen (separable) - to get up
- verstehen (inseparable) - to understand
- ankommen (separable) - to arrive
- essen (irregular) - to eat
- können (modal) - can, to be able to

### Ukrainian Verb Pairs
- писати/написати - to write
- читати/прочитати - to read
- робити/зробити - to do
- пити/випити - to drink
- їсти/з'їсти - to eat

## 👨‍💻 Developer

**Kregg**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)
- Repository: [German-to-Ukrainian-Verbs-Ai](https://github.com/kreggscode/German-to-Ukrainian-Verbs-Ai.git)

## 📄 License

This project is licensed under the MIT License.

## 🙏 Acknowledgments

- **Pollinations AI** - Free AI text generation API
- **Google ML Kit** - Object detection and text recognition
- **Material Design 3** - UI design system
- **Jetpack Compose** - Modern Android UI toolkit

## 🌟 Future Enhancements

- [ ] Quiz mode with spaced repetition
- [ ] Voice input for practice
- [ ] Flashcard system
- [ ] Progress tracking and statistics
- [ ] Social features (share progress)
- [ ] Offline AI with on-device models
- [ ] More verb categories
- [ ] Example sentences with audio

---

**Made with ❤️ and Kotlin | Mit Liebe gemacht | Зроблено з любов'ю**

🇩🇪 **German:** Viel Erfolg beim Lernen!  
🇺🇦 **Ukrainian:** Успіхів у навчанні!  
🇬🇧 **English:** Happy learning!
