# Apps for Kids

## Brain Break 🧠📚

A kid-friendly Android app that locks a child's tablet every 30 minutes until they solve a math problem or read a short story — turning screen time into learning time.

---

## 📖 Description

**Brain Break** is a parental control and educational app for Android tablets. It runs a background timer service that periodically presents educational challenges. Children must complete either a math problem or a reading comprehension exercise before returning to their apps. Parents control all settings through a PIN-protected dashboard.

---

## ✨ Features

- **Automatic Break Timer**: Triggers a full-screen lock overlay every 30 minutes (configurable 5–60 min)
- **Math Challenges**: Age-appropriate problems with 3 difficulty levels:
  - 🟢 **Easy** – Single-digit addition/subtraction (ages 5–7)
  - 🟡 **Medium** – Two-digit operations & basic multiplication (ages 7–9)
  - 🔴 **Hard** – Multiplication & division tables (ages 9–12)
- **Reading Challenges**: 12 original kid-friendly short stories with comprehension questions
- **Parent Dashboard** (PIN-protected):
  - Enable/disable the timer service
  - Set break interval (5–60 minutes)
  - Choose difficulty level
  - View progress stats (challenges completed, accuracy %)
  - Change parent PIN
- **Persistent**: Restarts automatically after device reboot if enabled
- **Fully Offline**: All data stored locally — no internet or accounts required

---

## 📸 Screenshots

| Lock Screen – Math | Lock Screen – Reading | Parent Dashboard |
|---|---|---|
| *(screenshot placeholder)* | *(screenshot placeholder)* | *(screenshot placeholder)* |

---

## 🏗️ Project Structure

```
brain-break/
├── app/
│   ├── src/main/
│   │   ├── java/com/brainbreak/
│   │   │   ├── MainActivity.kt                  # Entry point / Parent Dashboard host
│   │   │   ├── LockScreenActivity.kt            # Full-screen lock overlay
│   │   │   ├── service/
│   │   │   │   ├── TimerService.kt              # Background foreground service
│   │   │   │   └── BootReceiver.kt              # Restarts service after reboot
│   │   │   ├── challenge/
│   │   │   │   ├── ChallengeType.kt             # Enum: MATH, READING
│   │   │   │   ├── MathProblemGenerator.kt      # Generates math problems
│   │   │   │   └── StoryProvider.kt             # Loads stories from JSON
│   │   │   ├── data/
│   │   │   │   ├── StoryRepository.kt           # Story access layer
│   │   │   │   ├── ProgressTracker.kt           # Tracks challenge results
│   │   │   │   ├── ParentSettings.kt            # SharedPreferences wrapper
│   │   │   │   └── db/
│   │   │   │       ├── AppDatabase.kt           # Room database singleton
│   │   │   │       ├── ChallengeResult.kt       # Room entity
│   │   │   │       └── ChallengeResultDao.kt    # DAO
│   │   │   └── ui/
│   │   │       ├── theme/
│   │   │       │   ├── Theme.kt                 # Kid-friendly colorful theme
│   │   │       │   └── Typography.kt            # Large readable fonts
│   │   │       ├── MathChallengeScreen.kt       # Math challenge UI
│   │   │       ├── ReadingChallengeScreen.kt    # Reading challenge UI
│   │   │       ├── ParentDashboardScreen.kt     # Settings & stats UI
│   │   │       └── PinEntryScreen.kt            # PIN entry for parent access
│   │   ├── res/
│   │   │   ├── raw/stories.json                 # 12 bundled stories
│   │   │   └── values/
│   │   │       ├── strings.xml
│   │   │       ├── colors.xml
│   │   │       └── themes.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── gradle/libs.versions.toml
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM with Repository pattern |
| Local Storage | SharedPreferences (settings) + Room (progress) |
| Serialization | Gson |
| Min SDK | 26 (Android 8.0 Oreo) |

---

## 🔧 Build Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17+
- Android SDK with API 35 (compile) and API 26 (minimum)

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/badpanda83/Apps-for-Kids.git
   cd Apps-for-Kids/brain-break
   ```

2. **Open in Android Studio**
   - File → Open → select the `brain-break` folder

3. **Sync Gradle**
   - Android Studio will prompt to sync automatically, or click **Sync Now**

4. **Build the project**
   ```bash
   ./gradlew assembleDebug
   ```

5. **Run on device or emulator**
   - Connect an Android device (API 26+) or start an emulator
   - Click the Run ▶ button in Android Studio

---

## 📲 Installation on a Child's Tablet

1. Build the APK:
   ```bash
   ./gradlew assembleRelease
   ```
2. Transfer `app/build/outputs/apk/release/app-release-unsigned.apk` to the tablet
3. Enable **Install from Unknown Sources** in the tablet's security settings
4. Tap the APK file to install
5. Open **Brain Break**, enter the parent PIN (`1234` by default), and configure settings
6. Toggle the service **ON** — the child's tablet will now present challenges every 30 minutes

### Required Permissions
When first run, the app will request:
- **Draw Over Other Apps** (`SYSTEM_ALERT_WINDOW`) — needed to show the lock overlay on top of all apps

Grant this permission in **Settings → Apps → Brain Break → Display over other apps**.

---

## ⚙️ Configuration Options

| Setting | Default | Range | Description |
|---|---|---|---|
| Break Interval | 30 min | 5–60 min | How often to show a challenge |
| Difficulty | Easy | Easy/Medium/Hard | Math problem complexity |
| Parent PIN | 1234 | 4–6 digits | PIN for accessing settings |

---

## 🔒 Privacy

- **No internet access required** — all stories, math logic, and progress data are stored entirely on-device
- **No accounts, no tracking, no ads**
- Progress stats (challenge completions, accuracy) are stored in a local Room database and never leave the device

---

## 📚 Story Library

The app includes **12 original short stories** covering themes of kindness, curiosity, friendship, and wonder — all appropriate for ages 5–11. Each story includes a comprehension question with 4 multiple-choice answers.

Stories are loaded from `app/src/main/res/raw/stories.json`. You can add more stories by following the format:

```json
{
  "id": 13,
  "title": "Your Story Title",
  "body": "Once upon a time...",
  "question": "What happened in the story?",
  "choices": ["Option A", "Option B", "Option C", "Option D"],
  "correctAnswer": 0,
  "ageRange": [5, 9]
}
```

---

## 🤝 Contributing

Contributions welcome! Please open an issue or pull request. When adding new stories, ensure they are:
- Age-appropriate (no violence, scary content, or adult themes)
- Encouraging and positive in tone
- 200–400 words in length
- Paired with a comprehension question that has exactly 4 answer choices
