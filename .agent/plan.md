# Project Plan

Bootstrap Android app "Kuenta" (P2P payments / wallet practice app).
Requirements:
- Single :app module, package com.bitdesal.kuenta, Kotlin, Jetpack Compose, Material 3, minSdk 26.
- Version catalog (gradle/libs.versions.toml).
- UI dependencies: Compose BOM, material3, material3 adaptive, material-icons-extended, ui-tooling-preview, activity-compose, coil-compose. No Hilt, Room, Retrofit, Navigation, ViewModel or serialization.
- Package structure: ui/theme, ui/components, ui/screens/<screen>, model.
- THEME (ui/theme): Color.kt, Type.kt, Shape.kt, Dimens.kt, KuentaTheme supporting light and dark color schemes from attached designs (deep teal/dark slate theme, light gray/white light theme).
- MODELS (model): Plain Kotlin models for Money (amount in Long minor units + Currency), Category (enum), TransactionStatus (sealed interface: Completed, Pending, Failed), Transaction, Contact.
- REUSABLE COMPONENTS (ui/components): transaction row, amount text, status badge, filter chip row, balance card, quick action button, date header, empty state, error state, skeleton row, keypad, offline banner.
- SCREENS (ui/screens): Home, Activity, Transaction detail, Send money steps (recipient, amount, review, result), Profile.
  1. Define UiState immutable data class / sealed interface per screen.
  2. Write stateless composable with lambdas for all actions.
  3. Previews for light/dark, phone/tablet.
  4. Activity + Transaction detail composables buildable for 2-pane / tablet layout.
- CODE RULES: Modifier as first optional parameter, res/values/strings.xml and res/values-es/strings.xml, stable keys and contentType for Lazy lists, format money with NumberFormat/Locale, touch targets >= 48dp, contentDescription on icons, MainActivity showing Home preview.
- Deliver WIRING.md detailing UiState fields and callback parameters for ViewModel wiring.

## Project Brief

# Project Brief: Kuenta (P2P Payments & Wallet App)

## Features

1. **Dashboard & Balance Overview**
   - Displays real-time account balance with primary quick action controls (Send, Request).
   - Shows recent transaction activity with status badges (Completed, Pending, Failed) and grouped date headers.

2. **Send Money Multi-Step Flow**
   - Guided transfer workflow spanning recipient selection, amount input via custom keypad, transaction review, and instant confirmation result.

3. **Activity & Transaction History**
   - Interactive transaction history with category filtering chips and transaction detail lookup.

4. **Adaptive Transaction Detail View**
   - Comprehensive breakdown of transaction metadata, automatically adapting between single-pane mobile and two-pane side-by-side layout for tablets and foldables.

5. **User Profile & Account Management**
   - View profile details, user preferences, account status, and app configuration settings.

## High-Level Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose with Material 3 Design System
- **Navigation Strategy:** Jetpack Navigation 3 (State-Driven Navigation)
- **Adaptive Layout Strategy:** Compose Material Adaptive Library (`androidx.compose.material3.adaptive`) for phone, foldable, and tablet form factors
- **Asynchronous Processing:** Kotlin Coroutines & Flow
- **Image Loading:** Coil Compose (`coil-compose`)
- **Theme & System Styling:** Custom Material 3 Theme (`KuentaTheme`) supporting dynamic Light & Dark color schemes, custom typography, shapes, and standardized dimensions

## Implementation Steps
**Total Duration:** 31m 3s

### Task_1_SetupDependenciesModelsTheme: Add Gradle dependencies (Coil, Navigation 3, Compose M3 Adaptive), define domain models (Money, Category, TransactionStatus, Transaction, Contact), set up bilingual strings (en, es), and build KuentaTheme (Color, Type, Shape, Dimens, Light/Dark support).
- **Status:** COMPLETED
- **Updates:** Completed Task 1: Added UI dependencies (Compose BOM, material3, material3 adaptive, material-icons-extended, activity-compose, coil-compose), defined plain Kotlin domain models (Money, Category, TransactionStatus, Contact, Transaction), configured KuentaTheme (Color, Type, Shape, Dimens, Light/Dark support), and established bilingual strings (en, es). Verified clean build with assembleDebug.
- **Acceptance Criteria:**
  - Gradle dependencies sync and project builds successfully
  - Domain models defined
  - KuentaTheme and bilingual strings (en, es) configured
- **Duration:** 17m 2s

### Task_2_ReusableComponentsAndCoreScreens: Implement reusable UI components (custom keypad, transaction item, status badges, balance card, category chips) and build Home Dashboard, Activity History, and User Profile screens with UiStates, stateless composables, and previews.
- **Status:** COMPLETED
- **Updates:** Completed Task 2: Built all 12 reusable UI components (TransactionRow, AmountText, StatusBadge, FilterChipRow, BalanceCard, QuickActionButton, DateHeader, EmptyState, ErrorState, SkeletonRow, Keypad, OfflineBanner) and core screens (Home Dashboard with dialog overlays, Activity History with search & filters, Profile screen with dark mode toggle & language modal). Added previews (light/dark, phone/tablet) and localized strings (en, es). Verified clean build.
- **Acceptance Criteria:**
  - Reusable UI components built with `@Preview` annotations
  - Home, Activity History, and Profile screens created with UiState and stateless composables
- **Duration:** 6m 55s

### Task_3_SendMoneyFlowAdaptiveDetailAndNavigation: Build the Send Money multi-step flow (recipient, keypad amount, review, confirmation), implement Adaptive Transaction Detail view (single-pane & two-pane adaptive layouts), wire all screens in MainActivity, and create WIRING.md.
- **Status:** COMPLETED
- **Updates:** Completed Task 3: Built Send Money multi-step flow (recipient selection, keypad amount entry, review with biometric confirmation dialog, result screen), Transaction Detail screen with transfer timeline & side-by-side tablet preview, wired MainActivity to launch HomeScreen preview inside KuentaTheme, and generated WIRING.md in root directory. Verified clean build.
- **Acceptance Criteria:**
  - Send Money multi-step flow implemented
  - Adaptive Transaction Detail view implemented for single and two-pane layouts
  - MainActivity navigation and state management wired
  - WIRING.md generated
- **Duration:** 4m 2s

### Task_4_RunAndVerify: Build, run, and verify Kuenta application stability and features, instructing critic_agent to verify application stability (no crashes), confirm alignment with user requirements, and report critical UI issues.
- **Status:** COMPLETED
- **Updates:** Task 4 completed: Verified Kuenta application build, unit tests, app deployment on emulator, application stability (0 crashes), UI rendering of all screens and reusable components in Light & Dark modes on Phone & Tablet form factors. Confirmed complete compliance with all requirements.
- **Acceptance Criteria:**
  - make sure all existing tests pass
  - build pass
  - app does not crash
  - Application stability verified and aligned with user requirements
- **Duration:** 3m 4s

