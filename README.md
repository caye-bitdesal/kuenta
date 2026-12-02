# Kuenta

**Kuenta** is a training Android project: a peer-to-peer payments and wallet-style app built with Jetpack Compose and Material 3. The UI, navigation shells, and domain models are in place so you can practice wiring **state**, **ViewModels**, **data layers**, and **adaptive layouts** without starting from a blank screen.

This is not a production banking app. Balances, contacts, and transfers are driven by **in-memory demo data** for learning and iteration.

---

## What the app does (initial state)

When you build and run the `:app` module, you get a navigable demo with:

| Area | Behavior |
|------|----------|
| **Home** | Balance card, Send / Request / Top-up quick actions, recent transactions, optional dialogs (request money, top-up, card details). |
| **Activity** | Search, category filters, transactions grouped by date; tap a row to open detail. |
| **Send money** | Multi-step flow: pick recipient → amount (custom keypad) → review (note, demo biometric overlay) → success/failure result. |
| **Transaction detail** | Metadata, status timeline, favorites/notes (UI only). Tablet-style two-pane preview composable for list + detail. |
| **Profile** | User info, dark mode toggle, language selection UI, account dialogs. |

**Entry point:** [`MainActivity`](app/src/main/java/com/bitdesal/kuenta/MainActivity.kt) applies [`KuentaTheme`](app/src/main/java/com/bitdesal/kuenta/ui/theme/Theme.kt) and hosts [`KuentaNavHost`](app/src/main/java/com/bitdesal/kuenta/ui/navigation/KuentaNavHost.kt).

**Navigation:** Jetpack **Navigation 3** with a bottom bar for Home / Activity / Profile, nested routes for Send Money and Transaction Detail, and [`TopLevelBackStack`](app/src/main/java/com/bitdesal/kuenta/ui/navigation/TopLevelBackStack.kt) for multiple top-level back stacks.

**Data:** No Room, Retrofit, or real backend in the baseline. Screen state is held in `remember { mutableStateOf(...) }` inside `KuentaNavHost`, seeded from [`DemoData`](app/src/main/java/com/bitdesal/kuenta/ui/navigation/DemoData.kt).

**Screens are stateless:** Each feature exposes a `*UiState` type and a composable that takes `state` plus callback lambdas—ready for you to connect to `ViewModel` + `StateFlow`.

---

## Purpose for training

Typical exercises on this codebase:

1. **MVVM wiring** — Move UI state out of `KuentaNavHost` into per-screen ViewModels; collect `StateFlow` in composables.
2. **Unidirectional data flow** — Map user actions to intents/events; reduce to `UiState` using the contracts in [`WIRING.md`](WIRING.md).
3. **Navigation 3** — Extend `NavKey` types in [`KuentaRoute.kt`](app/src/main/java/com/bitdesal/kuenta/ui/navigation/KuentaRoute.kt), add entries in `KuentaNavHost`, and practice back-stack rules with `TopLevelBackStack`.
4. **Adaptive UI** — Build on Material 3 Adaptive and the list-detail patterns in transaction detail previews.
5. **Compose fundamentals** — Reusable pieces live under `ui/components`; compare with exercise stubs in [`KatasComposables.kt`](app/src/main/java/com/bitdesal/kuenta/ui/composables/KatasComposables.kt).
6. **Domain modeling** — Extend [`model`](app/src/main/java/com/bitdesal/kuenta/model/) types (`Money` in minor units, `TransactionStatus`, etc.) when adding fake or real repositories.

Historical bootstrap requirements and task breakdown: [`.agent/plan.md`](.agent/plan.md) (agent/planning artifact, not required to run the app).

---

## Project structure

Single-module Gradle project (`settings.gradle.kts` includes only `:app`).

```
kuenta/
├── app/                          # Android application module
│   ├── build.gradle.kts          # Compose, Navigation 3, Coil, serialization
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/bitdesal/kuenta/
│       │   ├── MainActivity.kt
│       │   ├── model/            # Money, Transaction, Contact, Category, TransactionStatus
│       │   └── ui/
│       │       ├── theme/        # Color, Type, Shape, Dimens, KuentaTheme
│       │       ├── components/   # Shared Compose widgets (rows, keypad, cards, …)
│       │       ├── composables/  # Training / kata composables
│       │       ├── navigation/   # NavHost, routes, DemoData, TopLevelBackStack
│       │       └── screens/      # Feature folders: home, activity, profile, send, detail
│       └── res/
│           ├── values/           # strings, colors, themes (English)
│           └── values-es/        # Spanish strings
├── gradle/
│   └── libs.versions.toml        # Version catalog (dependencies & plugins)
├── gradle.properties
├── build.gradle.kts              # Root plugins
├── WIRING.md                     # UiState fields & callback reference for each screen
├── LICENSE
└── README.md                     # This file
```

### Where to find things

| You need… | Look here |
|-----------|-----------|
| Screen layouts & previews | `app/src/main/java/.../ui/screens/<feature>/` (`*Screen.kt`, `*UiState.kt`) |
| Shared UI building blocks | `app/src/main/java/.../ui/components/` |
| Colors, typography, spacing | `app/src/main/java/.../ui/theme/` |
| Domain types (no Android deps) | `app/src/main/java/.../model/` |
| Routes & bottom navigation | `app/src/main/java/.../ui/navigation/KuentaRoute.kt`, `KuentaNavHost.kt` |
| Sample transactions & contacts | `app/src/main/java/.../ui/navigation/DemoData.kt` |
| User-visible copy | `app/src/main/res/values/strings.xml`, `values-es/strings.xml` |
| Dependency versions | `gradle/libs.versions.toml` |
| Wiring cheat sheet (ViewModels) | [`WIRING.md`](WIRING.md) |

### Screen packages

| Feature | Package / path |
|---------|----------------|
| Home dashboard | `ui/screens/home/` |
| Activity history | `ui/screens/activity/` |
| User profile | `ui/screens/profile/` |
| Send money flow | `ui/screens/send/` (`SendMoneyFlowScreen` orchestrates steps) |
| Transaction detail | `ui/screens/detail/` |

---

## Tech stack (baseline)

- **Kotlin**, **minSdk 26**, single `:app` module, package `com.bitdesal.kuenta`
- **Jetpack Compose** + **Material 3** (+ **Material 3 Adaptive**)
- **Navigation 3** (`androidx.navigation3`, Kotlin Serialization `NavKey` types)
- **Coil** for images
- **No** Hilt, Room, or Retrofit in the original training baseline (you may add them as exercises)

Unit / instrumented test placeholders: `app/src/test/`, `app/src/androidTest/`.

---

## Build & run

1. Open the project in Android Studio (or use the Gradle wrapper).
2. Create or sync `local.properties` with your Android SDK path (not committed; see `.gitignore`).
3. From the repo root:

   ```bash
   ./gradlew :app:assembleDebug
   ```

4. Run the **app** configuration on an emulator or device (API 26+).

Use Compose **@Preview** functions in screen files for light/dark and phone/tablet without deploying.

---

## Suggested reading order

1. [`MainActivity.kt`](app/src/main/java/com/bitdesal/kuenta/MainActivity.kt) → [`KuentaNavHost.kt`](app/src/main/java/com/bitdesal/kuenta/ui/navigation/KuentaNavHost.kt) to see how demo state and navigation connect.
2. One screen pair, e.g. [`HomeUiState.kt`](app/src/main/java/com/bitdesal/kuenta/ui/screens/home/HomeUiState.kt) + [`HomeScreen.kt`](app/src/main/java/com/bitdesal/kuenta/ui/screens/home/HomeScreen.kt).
3. [`WIRING.md`](WIRING.md) when implementing ViewModels and replacing `DemoData`.
4. [`TopLevelBackStack.kt`](app/src/main/java/com/bitdesal/kuenta/ui/navigation/TopLevelBackStack.kt) when learning Navigation 3 multiple back stacks.

---

## License

See [LICENSE](LICENSE) in the repository root.