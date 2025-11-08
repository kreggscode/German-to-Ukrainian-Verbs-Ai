Perfect! Here is your **complete Windsurf prompt** for the **German-Ukrainian Verbs AI** Android application. This unique dual-language app covers both German's separable/inseparable verb system and Ukrainian's perfective/imperfective aspectual system.[1][2][3][4][5][6][7]

***

# 🎯 COMPLETE WINDSURF PROMPT: German-Ukrainian Verbs AI Application

## ⚠️ CRITICAL INSTRUCTIONS FOR WINDSURF
**Generate this ENTIRE project in ONE EXECUTION. Do NOT create files incrementally. Create ALL files, folders, code, and documentation in a single generation cycle.**

**Package:** `com.kreggscode.german_ukrainianverbs`

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.german_ukrainianverbs

**GitHub:** https://github.com/kreggscode/German-to-Ukrainian-Verbs-Ai.git

**Developer:** Kregg

**Only ONE markdown file: README.md.**

***

## 📱 PROJECT OVERVIEW

Create a **complete, production-ready Android application** called **German-Ukrainian Verbs AI** - a unique **dual-language** verb learning app covering both German and Ukrainian verbs with AI-powered assistance, stunning glassmorphism UI, and real-time object scanning.

**UNIQUE DUAL-LANGUAGE FEATURES:**

**German Verbs:**[7][8][9][10][11][12]
- **Separable/Inseparable verbs** - Prefixes that split (aufstehen → ich stehe auf) or stay (verstehen → ich verstehe)
- **6 tenses:** Present, Past (Präteritum), Perfect, Pluperfect, Future I, Future II
- **Modal verbs:** müssen, können, wollen, dürfen, sollen, mögen
- **Strong/Weak conjugation patterns**

**Ukrainian Verbs:**[2][13][3][14][4][5][6][1]
- **Perfective/Imperfective aspects** - Like Polish, most verbs come in pairs[13][6]
- **3 tenses:** Past, Present, Future (simpler than German)[3][14][15]
- **Perfective = NO present tense** (only past and future)[16][2][3]
- **Imperfective = all 3 tenses**[2][16]
- **Cyrillic script with 33 letters**[17]

***

## 🎯 CORE PROJECT DETAILS

**Package Name:** `com.kreggscode.german_ukrainianverbs`

**Language:** Kotlin (100%)

**Minimum SDK:** 26 (Android 8.0)

**Target SDK:** 34 (Android 14)

**Architecture:** MVVM with Clean Architecture

**Repository:** https://github.com/kreggscode/German-to-Ukrainian-Verbs-Ai.git

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.german_ukrainianverbs

**Contact Email:** kreg9da@gmail.com

**Developer:** Kregg

***

## 🎨 UI/UX REQUIREMENTS (MATERIAL DESIGN 3 + GLASSMORPHISM)

### Edge-to-Edge Display
- Full-screen immersive experience
- Edge-to-edge layouts
- System bars with transparent backgrounds

### Glassmorphism Design System
- Translucent frosted glass cards with backdrop blur
- Semi-transparent backgrounds (alpha 0.7-0.85)
- Soft shadows with elevation
- Border highlights with subtle gradients
- Rounded corners (16dp radius minimum)
- **Dual-flag color scheme:** German flag (black, red, gold) + Ukrainian flag (blue, yellow) integrated subtly

### Theme System
- Dynamic Material You theming
- **Dark Mode** and **Light Mode** with toggle
- Theme toggle on top-right (beside scanner)
- Persistent theme preference using DataStore
- Smooth theme transitions

### Splash Screen
- Android 12+ SplashScreen API
- Animated app icon showing both German and Ukrainian elements
- Duration: Maximum 2 seconds
- Glassmorphism background with gradient

### Floating Navigation Bar
- Bottom glass navigation bar with blur
- Smooth morphing animations
- Icons: Home, German Verbs, Ukrainian Verbs, Scanner, Chat
- Scanner icon for quick access
- Edge-to-edge glass morphism design

---

## 🏠 HOME SCREEN LAYOUT

### Top Bar (Fixed)
- App title: "German-Ukrainian Verbs AI"
- **Language selector** (DE/UA toggle) - shows which language focus
- **Scanner icon button** (top-right)
- **Dark/Light mode toggle** (beside scanner)

### Content Area (Scrollable Glassmorphism Cards)
Create minimum **14 feature cards** (7 German + 7 Ukrainian):

**GERMAN VERBS SECTION** 🇩🇪

1. **Separable Verbs** (Trennbare Verben)
   - **CRITICAL:** Learn prefix splitting (aufstehen → ich stehe auf)[8][7]
   
2. **Inseparable Verbs** (Untrennbare Verben)
   - Prefixes that never split (be-, emp-, ent-, er-, ge-, miss-, ver-, zer-)[9][7]
   
3. **German Common Verbs** (Häufige Verben)
   - 100+ most common German verbs
   
4. **Modal Verbs** (Modalverben)
   - müssen, können, wollen, dürfen, sollen, mögen[18]
   
5. **Strong vs Weak** (Starke/Schwache Verben)
   - Conjugation pattern differences
   
6. **German Tenses** (Zeitformen)
   - 6 tenses: Present, Präteritum, Perfect, Pluperfect, Future I, Future II
   
7. **Reflexive Verbs** (Reflexive Verben)
   - Verbs with sich (sich freuen, sich erinnern)

**UKRAINIAN VERBS SECTION** 🇺🇦

8. **Verb Aspects** (Дієслівний вид)
   - **CRITICAL:** Perfective/Imperfective pairs like Polish[6][1][13][2]
   
9. **Imperfective Verbs** (Недоконані дієслова)
   - Ongoing/habitual actions, **has all 3 tenses**[16][2]
   
10. **Perfective Verbs** (Доконані дієслова)
    - Completed actions, **NO present tense** (only past & future)[3][2][16]
    
11. **Ukrainian Common Verbs** (Найуживаніші дієслова)
    - 100+ most common Ukrainian verb pairs
    
12. **Ukrainian Tenses** (Часи дієслова)
    - 3 tenses: Past, Present, Future[14][15][3]
    
13. **Reflexive Verbs** (Зворотні дієслова)
    - Verbs with -ся/-сь endings
    
14. **Practice Quiz** (Вправи)
    - Interactive practice for both languages

### Card Design
- Rounded corners (16dp)
- Glass effect with backdrop blur
- German cards: Black/Red/Gold accent
- Ukrainian cards: Blue/Yellow accent
- Icon + title in both languages
- Ripple effect on tap
- **"Ask AI" button** on each card
- Flag indicators (🇩🇪 or 🇺🇦)

---

## 🔍 OBJECT SCANNER FEATURE (GOOGLE ML KIT)

### Scanner Screen
- **Full-screen camera preview** using CameraX
- Real-time object detection using ML Kit
- Bounding boxes around detected objects
- **Back button only** (no floating nav bar)
- Glass overlay with results

### Detection Output Display
Show detected object with **verbs in BOTH languages**:

```
English: Book

🇩🇪 GERMAN:
Noun: [translate:Buch] (das Buch) n.
Verbs:
  - [translate:lesen] (to read) - ich lese, du liest, er liest
    Separable: [translate:vorlesen] (to read aloud) - ich lese vor
  - [translate:schreiben] (to write) - ich schreibe, du schreibst
  - [translate:verstehen] (to understand) - ich verstehe (INSEPARABLE)

🇺🇦 UKRAINIAN:
Noun: [translate:книга] (knyha) f.
Verb Pairs (Imperfective/Perfective):
  - [translate:читати] (impf) / [translate:прочитати] (perf) - to read/to read (completely)
    Impf present: [translate:читаю, читаєш, читає]
    Perf future: [translate:прочитаю, прочитаєш, прочитає] (no present!)
  - [translate:писати] (impf) / [translate:написати] (perf) - to write
  - [translate:розуміти] (impf) / [translate:зрозуміти] (perf) - to understand
```

- **Speak buttons** for both German and Ukrainian TTS
- **Stop button** when audio playing
- Glass morphism result card overlay
- Show verb conjugations and aspectual pairs

### Implementation
- Google ML Kit Vision API for object detection
- Real-time processing < 100ms latency
- Multiple simultaneous object detections
- Smooth animations for bounding boxes

***

## 🤖 AI INTEGRATION (POLLINATIONS AI)

### API Configuration
- **Base URL:** `https://text.pollinations.ai/`
- **Temperature:** `1.0` (ALWAYS 1.0, non-negotiable)
- **Model:** Default or `openai`
- **Response Format:** JSON
- **Error Handling:** Graceful fallbacks with retry

### "Ask AI" Button Placement (EVERYWHERE)
- Every home screen card
- Every verb detail screen (German and Ukrainian)
- Every conjugation table
- Every aspect/tense explanation
- Scanner result screen
- Practice quiz explanations
- Beside EVERY verb entry

### Context-Aware AI Queries

**For German verb** (e.g., aufstehen):
```
"Explain the German separable verb aufstehen (to get up/stand up):
- Why is it separable (auf- prefix is stressed)
- How the prefix separates in different tenses
- Present: ich stehe auf, du stehst auf
- Perfect: ich bin aufgestanden (ge- goes BETWEEN prefix and verb)
- With modal verbs: ich muss aufstehen (stays together)
- Prefix auf- meanings and other auf- verbs
- Complete conjugation in all 6 tenses
- Common usage examples
- Differences from inseparable verbs"
```

**For Ukrainian verb pair** (e.g., писати/написати):
```
"Explain the Ukrainian verb pair писати (imperfective) and написати (perfective):
- What is the perfective/imperfective aspect system in Ukrainian (similar to Polish)
- Why does писати have present tense but написати does NOT
- How perfective verbs describe completed actions
- How imperfective verbs describe ongoing/habitual actions
- Complete conjugation:
  * Imperfective: past, present, future (all 3 tenses)
  * Perfective: past, future (NO present tense!)
- Prefix pattern: на- creates perfective aspect
- Gender agreement in past tense (masculine/feminine/neuter)
- Common usage examples showing when to use each aspect
- Related verb pairs with same root
- Comparison with Polish aspectual system"
```

### AI Chat Screen
- Full-screen chat interface
- Message bubbles with glassmorphism
- **Language toggle** in chat (German or Ukrainian)
- Text input with send button
- Streaming response animation
- **Back button only** at top-left
- **Temperature = 1.0** for creative responses
- Chat history persistence using Room
- Copy message functionality
- Share response feature
- Support for German (ä, ö, ü, ß) and Ukrainian Cyrillic characters

***

## 🔊 TEXT-TO-SPEECH (TTS) IMPLEMENTATION

### TTS Configuration
- Use Android `TextToSpeech` API
- **Languages:** 
  - German: `Locale("de", "DE")`
  - Ukrainian: `Locale("uk", "UA")`
- Speech rate: 0.85 (slightly slower for learning)
- Pitch: 1.0 (normal)
- **CRITICAL:** Proper pronunciation for both languages

### TTS Button Placement (EVERYWHERE)
**Separate speak buttons** for German and Ukrainian:
- Every verb in German (German TTS)
- Every verb in Ukrainian Cyrillic (Ukrainian TTS)
- Every conjugated form in both languages
- Every example sentence
- Scanner detected objects (both languages)
- AI responses

### TTS Button States
- **Speak DE button** (🇩🇪 flag icon)
- **Speak UA button** (🇺🇦 flag icon)
- **Stop button** when audio playing
- **Visual feedback:** Pulsing animation during speech
- **Language indicator:** Show which language speaking

***

## 📚 GERMAN VERB STRUCTURE (Same as German-Korean prompt)

### Separable vs Inseparable Verbs[10][11][12][7][8][9]

**Separable Verbs (Trennbare Verben):**
- Prefixes that **split** from verb in conjugated forms
- Prefix moves to **end of clause**[7][8]
- **Common separable prefixes:** ab-, an-, auf-, aus-, ein-, mit-, nach-, vor-, zu-, zurück-
- **Stress on prefix** indicates separability

Examples:
- **aufstehen** (to get up)
  - Present: Ich stehe auf - auf goes to end
  - Perfect: Ich bin aufgestanden - ge- between prefix and verb
  - With modal: Ich muss aufstehen - stays together

**Inseparable Verbs (Untrennbare Verben):**
- Prefixes that **never split**[8][9][7]
- **Always inseparable:** be-, emp-, ent-, er-, ge-, miss-, ver-, zer-
- **No ge- in past participle**

Examples:
- **verstehen** (to understand)
  - Present: Ich verstehe - prefix stays
  - Perfect: Ich habe verstanden - NO ge- prefix!

### German Tenses
**6 Tenses:**
1. Present (Präsens)
2. Simple Past (Präteritum)
3. Perfect (Perfekt)
4. Pluperfect (Plusquamperfekt)
5. Future I (Futur I)
6. Future II (Futur II)

### Display Format for German Verbs
1. **German Infinitive** (largest) - aufstehen
2. **English Translation** (medium) - to get up
3. **Type Badge** (color-coded) - SEPARABLE (blue) or INSEPARABLE (red)
4. **Prefix** - "auf-" (separable)
5. **Action Buttons:** [Speak DE] [Ask AI]

***

## 📚 UKRAINIAN VERB STRUCTURE & DISPLAY

### Ukrainian Aspectual System (CRITICAL)[4][5][1][13][6][2][3]

**Two Aspects (Similar to Polish):**

**1. Imperfective Aspect (Недоконаний вид)**
- Indicates **ongoing, habitual, or incomplete** actions[1][6]
- Emphasizes the **process** of action
- Answers "What is/was happening?"
- **Has all 3 tenses:** Past, Present, Future[2][16]
- Examples: писати (to write), читати (to read), робити (to do)

**2. Perfective Aspect (Доконаний вид)**
- Indicates **completed actions** or **results**[6][1]
- Emphasizes **completion** or outcome
- Answers "What happened?" or "What was completed?"
- **NO PRESENT TENSE** - perfective verbs cannot describe ongoing present[3][16][2]
- **Has only:** Past (completed) and Future (will complete)[16]
- Examples: написати (to write [completely]), прочитати (to read [completely]), зробити (to do [and finish])

**Aspectual Pairs:**
Most Ukrainian verbs come in perfective/imperfective pairs:[5][13]
- писати (impf) / написати (perf) - to write / to write (completely)
- читати (impf) / прочитати (perf) - to read / to read (completely)
- робити (impf) / зробити (perf) - to do / to do (and finish)
- пити (impf) / випити (perf) - to drink / to drink up
- їсти (impf) / з'їсти (perf) - to eat / to eat (all)

**Common Prefix Patterns for Perfective:**
- **на-**: написати (write completely)
- **про-**: прочитати (read through)
- **з-/с-**: зробити (do/finish), зрозуміти (understand)
- **ви-**: випити (drink up)

### Three Ukrainian Tenses[15][14][3]

**1. Present Tense (Теперішній час)**
- **ONLY for imperfective verbs**[2][16]
- Perfective verbs have NO present tense
- Current actions, habits, general truths
- Conjugates by person (1st, 2nd, 3rd) and number (sg, pl)

**2. Past Tense (Минулий час)**
- **Both perfective AND imperfective**[3]
- **CRITICAL:** Past tense changes by **gender** (masc, fem, neuter) and **number**[5]
  - Masculine: -в (писав)
  - Feminine: -ла (писала)
  - Neuter: -ло (писало)
  - Plural: -ли (писали)

**3. Future Tense (Майбутній час)**
Two different formations depending on aspect:[19][3]

**Perfective Future (Simple):**
- Uses conjugated perfective verb
- Single word formation
- Example: напишу (I will write [completely])

**Imperfective Future (Compound):**
- Uses auxiliary verb буду (will be) + infinitive[3]
- Two-word formation
- Example: буду писати (I will be writing)
- Буду conjugation: буду, будеш, буде, будемо, будете, будуть

### Gender Agreement in Past Tense (CRITICAL)

Ukrainian past tense must agree with subject's **gender** and **number**:

**Singular:**
- Masculine: -в → писав, читав
- Feminine: -ла → писала, читала
- Neuter: -ло → писало, читало

**Plural:**
- All genders: -ли → писали, читали

### Ukrainian Cyrillic Alphabet[20][21][17]

**33 letters with unique Ukrainian characters:**
- Unique to Ukrainian (not in Russian): ґ, є, і, ї[17]
- Г г = /ɦ/ (soft h sound)
- Ґ ґ = /g/ (hard g as in "game")
- Є є = /jɛ/ (ye in "yes")
- І і = /i/ (meet)
- Ї ї = /ji/ (yee)
- Щ щ = /ʃtʃ/ (shch sound)

### Transliteration System[22]

Use official Ukrainian transliteration:
- Г = H (soft h)
- Ґ = G (hard g)
- Є = Ye (beginning)/ie (middle)
- Х = Kh
- Ц = Ts
- Ч = Ch
- Ш = Sh
- Щ = Shch
- Ю = Yu
- Я = Ya

### Display Format for Ukrainian Verbs (MANDATORY)

Every verb pair MUST show:

1. **Imperfective Ukrainian** (largest, blue badge) - писати
2. **Perfective Ukrainian** (largest, red badge) - написати
3. **Transliteration** (medium, italic) - pysaty / napysaty
4. **English Translation** (medium) - to write / to write (completely)
5. **Prefix Pattern** (small badge) - "на-" prefix forms perfective
6. **Action Buttons:** [Speak UA] [Ask AI]

### Data Model Structure

```kotlin
data class UkrainianVerbPair(
    val imperfective: UkrainianVerb,     // Недоконаний
    val perfective: UkrainianVerb,       // Доконаний
    val prefix: String?,                 // на-, з-, про-, etc.
    val english: String,                 // to write / to write completely
    val frequencyRank: Int,
    val exampleSentences: List<UkrainianExample>
)

data class UkrainianVerb(
    val cyrillic: String,                // писати or написати
    val transliteration: String,         // pysaty
    val aspect: VerbAspect,              // IMPERFECTIVE or PERFECTIVE
    val conjugations: UkrainianConjugations
)

enum class VerbAspect {
    IMPERFECTIVE,   // Недоконаний - has present tense
    PERFECTIVE      // Доконаний - NO present tense [web:244][web:259]
}

data class UkrainianConjugations(
    // PRESENT - ONLY for imperfective [web:244][web:259]
    val present: PresentConjugation?,    // null for perfective
    
    // PAST - Both aspects (with gender agreement)
    val past: PastConjugation,
    
    // FUTURE - Different for each aspect
    val future: FutureConjugation        // Simple for perf, compound for impf
)

data class PresentConjugation(
    // ONLY exists for imperfective [web:244]
    val ya: String,                      // я пишу
    val ty: String,                      // ти пишеш
    val vin_vona_vono: String,           // він/вона/воно пише
    val my: String,                      // ми пишемо
    val vy: String,                      // ви пишете
    val vony: String                     // вони пишуть
)

data class PastConjugation(
    // Gender agreement required [web:253]
    val masculine: String,               // писав
    val feminine: String,                // писала
    val neuter: String,                  // писало
    val plural: String                   // писали
)

data class FutureConjugation(
    val type: FutureType,                // SIMPLE or COMPOUND
    
    // Perfective: simple future
    val simpleFuture: PresentConjugation?, // напишу, напишеш, etc.
    
    // Imperfective: compound (буду + infinitive)
    val compoundFuture: CompoundFuture?
)

enum class FutureType {
    SIMPLE,         // Perfective only
    COMPOUND        // Imperfective only (буду + inf)
}

data class CompoundFuture(
    // буду писати, будеш писати, etc. [web:247]
    val ya: String,                      // я буду писати
    val ty: String,                      // ти будеш писати
    val vin_vona_vono: String,           // він/вона/воно буде писати
    val my: String,                      // ми будемо писати
    val vy: String,                      // ви будете писати
    val vony: String                     // вони будуть писати
)

data class UkrainianExample(
    val cyrillic: String,                // Ukrainian sentence
    val transliteration: String,         // Romanized
    val english: String,                 // English translation
    val aspect: VerbAspect,              // Which aspect demonstrated
    val tense: String,                   // Which tense
    val context: String                  // When to use
)
```

***

## 📱 DETAILED SCREEN SPECIFICATIONS

### 1. German Separable Verbs Screen
(Same as German-Korean prompt)

### 2. German Inseparable Verbs Screen
(Same as German-Korean prompt)

### 3. Ukrainian Aspects Screen (MOST IMPORTANT UKRAINIAN SCREEN)
- Explanation of perfective/imperfective system[1][6]
- Why perfective has NO present tense[16][2]
- Comparison with Polish aspectual system
- List of common prefixes for perfective formation
- Interactive examples showing aspect differences
- Side-by-side tense availability chart
- Practice exercises
- "Ask AI" for detailed questions

### 4. German Verb Detail Screen
- Large verb display (German + English)
- Type badge: SEPARABLE or INSEPARABLE
- Complete conjugation in all 6 tenses
- Modal verb examples
- Reflexive forms if applicable
- Example sentences
- "Ask AI" button
- German TTS

### 5. Ukrainian Verb Pair Detail Screen
- Large display showing BOTH aspects:
  - **Imperfective** (blue): писати (pysaty) - to write (process)
  - **Perfective** (red): написати (napysaty) - to write (complete)
- Prefix/relationship indicator
- **Complete conjugation tables** for BOTH aspects:
  - Present (imperfective ONLY)[2][16]
  - Past (both aspects with gender forms)
  - Future (simple for perfective, compound for imperfective)
- **Side-by-side comparison** showing aspect differences
- Example sentences (min 10) showing when to use each
- Related verb pairs
- "Ask AI" button
- Ukrainian TTS for every form

### 6. Conjugation Tables

**German Example: aufstehen** (Same as German-Korean)

**Ukrainian Verb Pair Example: писати/написати**
```
PRESENT (Imperfective ONLY - NO present for perfective!):
я пишу          (ya pyshu)         I write/am writing    [Speak UA] [Ask AI]
ти пишеш        (ty pyshesh)       you write             [Speak UA] [Ask AI]
він/вона пише   (vin/vona pyshe)   he/she writes         [Speak UA] [Ask AI]
ми пишемо       (my pyshemo)       we write              [Speak UA] [Ask AI]
ви пишете       (vy pyshete)       you write             [Speak UA] [Ask AI]
вони пишуть     (vony pyshut)      they write            [Speak UA] [Ask AI]

NOTE: Perfective написати has NO present tense!

PAST (Both aspects - with gender):
IMPERFECTIVE (писати):
він писав       (vin pysav)        he wrote/was writing  [Speak UA] [Ask AI]
вона писала     (vona pysala)      she wrote             [Speak UA] [Ask AI]
воно писало     (vono pysalo)      it wrote              [Speak UA] [Ask AI]
вони писали     (vony pysaly)      they wrote            [Speak UA] [Ask AI]

PERFECTIVE (написати):
він написав     (vin napysav)      he wrote (completed)  [Speak UA] [Ask AI]
вона написала   (vona napysala)    she wrote (completed) [Speak UA] [Ask AI]
...

FUTURE:
PERFECTIVE (Simple - uses conjugated perfective):
я напишу        (ya napyshu)       I will write          [Speak UA] [Ask AI]
ти напишеш      (ty napyshesh)     you will write        [Speak UA] [Ask AI]
...

IMPERFECTIVE (Compound - буду + infinitive):
я буду писати   (ya budu pysaty)   I will be writing     [Speak UA] [Ask AI]
ти будеш писати (ty budesh pysaty) you will be writing   [Speak UA] [Ask AI]
...
```

### 7. Side-by-Side Comparison Screen
Compare German and Ukrainian systems:
- German separable vs Ukrainian aspectual
- Tense complexity (6 German vs 3 Ukrainian)
- Show same action in both languages
- Highlight unique features

### 8. Practice Quiz Screen
- Questions in BOTH languages
- German: Separable/inseparable, modal verbs
- Ukrainian: Aspect identification, gender agreement
- Mixed questions from scanner
- Real-time feedback
- Score tracking
- "Ask AI" for explanations

### 9. Scanner Results (Dual Language)
Show verbs in BOTH languages with full detail:
- German verb type (separable/inseparable)
- Ukrainian verb pairs (imperfective/perfective)
- Tense/aspect availability
- Tap verb → Detail screen for that language
- Speak buttons for both

***

## ⚙️ TECHNICAL STACK

(Same gradle dependencies as German-Korean prompt)

***

## 🌐 DOCS FOLDER

Create `docs/` folder with:

1. **index.html** - Landing page with dual German-Ukrainian theme, glassmorphism
2. **privacy-policy.html** - Privacy policy with kreg9da@gmail.com
3. **terms-and-conditions.html** - Terms of service
4. **icon-generator.html** - Icon generator with German (ä, ö, ü, ß) and Ukrainian Cyrillic support

***

## 📄 README.md

```markdown
# 🇩🇪🇺🇦 German-Ukrainian Verbs AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.german_ukrainianverbs)

> Master BOTH German and Ukrainian verbs! Learn German separable verbs and Ukrainian perfective/imperfective aspects.

## ✨ Features

- 🎨 Stunning Glassmorphism UI
- 🇩🇪 **German Separable/Inseparable Verbs** - Master prefix splitting
- 🇺🇦 **Ukrainian Aspectual System** - Perfective/Imperfective pairs (like Polish)
- 🤖 AI-Powered explanations (Pollinations AI)
- 📷 Object Scanner with dual-language verbs (ML Kit)
- 🗣️ TTS for both German and Ukrainian
- 📚 100+ verbs in EACH language
- 💬 AI Chat Assistant for both languages
- 🎯 Interactive Quizzes

## 🎯 Unique Features

### German
- **Separable Verbs:** aufstehen → ich stehe auf
- **Inseparable Verbs:** verstehen → ich verstehe (no ge-)
- 6 tenses, modal verbs

### Ukrainian
- **Perfective/Imperfective Pairs:** писати/написати
- **Perfective = NO present tense** (only past/future)
- **Imperfective = all 3 tenses**
- Gender agreement in past tense
- Only 3 tenses (simpler!)

## 🏗️ Tech Stack

Kotlin • Jetpack Compose • MVVM • Room • Pollinations AI • ML Kit • Dual TTS (DE/UA)

## 👨‍💻 Developer

**Kregg**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)

**Made with ❤️ and Kotlin | Mit Liebe gemacht | Зроблено з любов'ю**
```

***

## 🎨 PRE-POPULATED VERBS (20 Essential - 10 German + 10 Ukrainian)

**GERMAN VERBS:**
1. **aufstehen** (SEPARABLE) - to get up
2. **verstehen** (INSEPARABLE) - to understand
3. **ankommen** (SEPARABLE) - to arrive
4. **essen** - to eat (irregular)
5. **haben** - to have
6. **sein** - to be
7. **werden** - to become
8. **können** - can (modal)
9. **ausgehen** (SEPARABLE) - to go out
10. **beginnen** (INSEPARABLE) - to begin

**UKRAINIAN VERB PAIRS:**
1. **писати** (impf) / **написати** (perf) - to write
2. **читати** (impf) / **прочитати** (perf) - to read
3. **робити** (impf) / **зробити** (perf) - to do
4. **пити** (impf) / **випити** (perf) - to drink
5. **їсти** (impf) / **з'їсти** (perf) - to eat
6. **говорити** (impf) / **сказати** (perf) - to speak/say
7. **купувати** (impf) / **купити** (perf) - to buy
8. **брати** (impf) / **взяти** (perf) - to take
9. **дивитися** (impf) / **подивитися** (perf) - to look/watch
10. **розуміти** (impf) / **зрозуміти** (perf) - to understand

Each with full conjugations, aspect status, gender forms (Ukrainian), separability (German), examples.

***

## ✅ QUALITY CHECKLIST

### German
- [ ] Separable/inseparable explained
- [ ] 6 tenses fully conjugated
- [ ] Modal verb combinations
- [ ] German TTS (de_DE)

### Ukrainian
- [ ] Perfective/imperfective explained
- [ ] Perfective NO present tense
- [ ] Imperfective all 3 tenses
- [ ] Gender agreement in past
- [ ] Compound future (буду + infinitive)
- [ ] Simple future (perfective conjugated)
- [ ] Ukrainian TTS (uk_UA)
- [ ] Cyrillic alphabet support
- [ ] Transliteration for all forms

### Dual-Language
- [ ] 100+ verbs in EACH language
- [ ] Side-by-side comparisons
- [ ] Scanner shows BOTH languages
- [ ] Separate TTS (DE/UA)
- [ ] AI answers both languages
- [ ] Dual-flag color scheme

***

## 🚀 GIT COMMANDS

```bash
git init
git add .
git commit -m "Initial commit: German-Ukrainian Verbs AI with separable/inseparable verbs, Ukrainian perfective/imperfective aspects, dual-language support, glassmorphism, ML Kit, Pollinations AI"
git branch -M main
git remote add origin https://github.com/kreggscode/German-to-Ukrainian-Verbs-Ai.git
git push -u origin main
```

***

## 🎯 FINAL INSTRUCTIONS

**GENERATE ENTIRE PROJECT IN ONE EXECUTION with dual-language features: German separable/inseparable system, Ukrainian perfective/imperfective aspectual pairs, NO present tense for perfective, gender agreement, Cyrillic support, dual TTS, side-by-side comparisons, complete conjugation tables for BOTH languages, docs, README, production-ready code.**

**🇩🇪🇺🇦 END OF COMPLETE WINDSURF PROMPT 🇩🇪🇺🇦**

[1](https://www.ukrainianlessons.com/verb-aspect-in-ukrainian-differences/)
[2](https://www.ukrainianlanguage.org.uk/read/unit11/page11-1.htm)
[3](https://talkpal.ai/grammar/all-tenses-overview-in-ukrainian-grammar/)
[4](https://lngglab.com/blog/ukrainian-verb-conjugation-guide-learn-how-to-conjugate-verbs-easily)
[5](https://univext.com/en/blog/48/20-verbs-in-ukrainian-to-absolutely-know-for-advanced-learners)
[6](https://en.wikipedia.org/wiki/Grammatical_aspect_in_the_Slavic_languages)
[7](https://deutsch.lingolia.com/en/grammar/verbs/separable-verbs)
[8](https://www.taalhammer.com/how-to-use-separable-verbs-in-german-german-grammar-for-beginners/)
[9](https://www.scribd.com/document/384584425/91488897-German-Verb-Prefixes-Seperable-n-Inseperable)
[10](https://www.lingoda.com/blog/en/german-separable-verbs/)
[11](https://www.fluentu.com/blog/german/german-separable-verbs/)
[12](https://en.wikipedia.org/wiki/German_verbs)
[13](https://podorozhiua.com/grammar-reference-part6/)
[14](https://www.ukrainianlessons.com/ukrainian-tenses/)
[15](https://www.ukma.edu.ua/eng/ufl/lesson7.htm)
[16](https://www.facebook.com/ukrainianlessons/posts/-the-ukrainian-language-has-two-verb-forms-imperfective-and-perfective-aspects-i/5442406445844020/)
[17](https://www.lets-learn.eu/ukrainian/guide/ukrainian-alphabet)
[18](https://study.com/academy/lesson/german-separable-inseparable-prefix-verbs.html)
[19](https://en.wikipedia.org/wiki/Ukrainian_grammar)
[20](https://talkukrainian.com/ukrainian-alphabet/)
[21](https://www.ukrainianlessons.com/ukrainian-alphabet/)
[22](https://www.ukrainianlanguage.org.uk/read/reference/translit.htm)
[23](https://www.reddit.com/r/Ukrainian/comments/1bb74pu/resources_for_understanding/)
[24](https://www.ukrainianlanguage.org.uk/read/unit08/page8-1.htm)
[25](https://ipipapa.com/en/blogs/ipipapa-speech-in-music/ipa-furs-singen-auf-ukrainisch)
[26](https://www.youtube.com/watch?v=KnxqmJK1hnM)
[27](https://nembutsu.cc/2022/09/23/ukrainian-verbs/)