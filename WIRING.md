# Kuenta Architecture & Screen Wiring Guide

This document provides a comprehensive guide for connecting ViewModels, State Flows, and Navigation to all Kuenta screens.

---

## 1. Home Screen

- **Package**: `com.bitdesal.kuenta.ui.screens.home`
- **File**: [`HomeScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/home/HomeScreen.kt)
- **UiState File**: [`HomeUiState.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/home/HomeUiState.kt)

### `HomeUiState` Structure
```kotlin
sealed interface HomeDialogState {
    data object RequestMoney : HomeDialogState
    data object TopUp : HomeDialogState
    data object CardDetails : HomeDialogState
    data object SecurityInfo : HomeDialogState
}

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Error(val message: String) : HomeUiState
    data class Success(
        val totalBalance: Money,
        val availableBalance: Money,
        val currency: String = "EUR",
        val isBalanceVisible: Boolean = true,
        val recentTransactions: List<Transaction> = emptyList(),
        val isOffline: Boolean = false,
        val activeDialog: HomeDialogState? = null
    ) : HomeUiState
}
```

### Composable Signature & Callbacks
```kotlin
@Composable
fun HomeScreen(
    state: HomeUiState,
    onSendClick: () -> Unit,
    onRequestClick: () -> Unit,
    onTopUpClick: () -> Unit,
    onTransactionClick: (String) -> Unit,
    onSeeAllClick: () -> Unit,
    onToggleBalanceVisibility: () -> Unit,
    onCurrencySelected: (String) -> Unit,
    onCardDetailsClick: () -> Unit,
    onDismissDialog: () -> Unit,
    modifier: Modifier = Modifier
)
```

| Parameter | Type | Description |
|---|---|---|
| `state` | `HomeUiState` | Current screen state (`Loading`, `Error`, `Success`). |
| `onSendClick` | `() -> Unit` | Navigates to the Send Money flow. |
| `onRequestClick` | `() -> Unit` | Displays Request Money dialog. |
| `onTopUpClick` | `() -> Unit` | Displays Top Up balance dialog. |
| `onTransactionClick` | `(String) -> Unit` | Navigates to Transaction Detail screen for transaction ID. |
| `onSeeAllClick` | `() -> Unit` | Navigates to Activity tab. |
| `onToggleBalanceVisibility` | `() -> Unit` | Toggles balance visibility state. |
| `onCurrencySelected` | `(String) -> Unit` | Changes default display currency ("EUR", "USD", "GBP"). |
| `onCardDetailsClick` | `() -> Unit` | Opens Kuenta card details dialog. |
| `onDismissDialog` | `() -> Unit` | Dismisses any active dialog. |
| `modifier` | `Modifier` | Layout modifier. |

---

## 2. Activity Screen

- **Package**: `com.bitdesal.kuenta.ui.screens.activity`
- **File**: [`ActivityScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/activity/ActivityScreen.kt)
- **UiState File**: [`ActivityUiState.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/activity/ActivityUiState.kt)

### `ActivityUiState` Structure
```kotlin
sealed interface ActivityUiState {
    data object Loading : ActivityUiState
    data class Error(val message: String) : ActivityUiState
    data object Empty : ActivityUiState
    data class Content(
        val searchQuery: String = "",
        val selectedCategory: Category? = null,
        val transactionsGroupedByDate: Map<String, List<Transaction>> = emptyMap(),
        val isRefreshing: Boolean = false
    ) : ActivityUiState
}
```

### Composable Signature & Callbacks
```kotlin
@Composable
fun ActivityScreen(
    state: ActivityUiState,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelect: (Category?) -> Unit,
    onTransactionClick: (String) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
)
```

| Parameter | Type | Description |
|---|---|---|
| `state` | `ActivityUiState` | Current activity screen state (`Loading`, `Error`, `Empty`, `Content`). |
| `onSearchQueryChange` | `(String) -> Unit` | Filters transactions by search query. |
| `onCategorySelect` | `(Category?) -> Unit` | Filters transactions by selected category (or null for All). |
| `onTransactionClick` | `(String) -> Unit` | Navigates to Transaction Detail screen for transaction ID. |
| `onRefresh` | `() -> Unit` | Triggers a refresh of transaction list. |
| `modifier` | `Modifier` | Layout modifier. |

---

## 3. Profile Screen

- **Package**: `com.bitdesal.kuenta.ui.screens.profile`
- **File**: [`ProfileScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/profile/ProfileScreen.kt)
- **UiState File**: [`ProfileUiState.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/profile/ProfileUiState.kt)

### `ProfileUiState` Structure
```kotlin
sealed interface ProfileDialogState {
    data object SecurityInfo : ProfileDialogState
    data object LanguageSelection : ProfileDialogState
    data object AccountDetails : ProfileDialogState
}

data class ProfileUiState(
    val userName: String = "Elena Rostova",
    val userHandle: String = "@elena_r",
    val userEmail: String = "elena.rostova@example.com",
    val accountType: String = "Personal Standard",
    val isDarkMode: Boolean = false,
    val selectedLanguage: String = "English",
    val activeDialog: ProfileDialogState? = null
)
```

### Composable Signature & Callbacks
```kotlin
@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onDarkModeToggle: (Boolean) -> Unit,
    onLanguageSelect: (String) -> Unit,
    onSecurityPrivacyClick: () -> Unit,
    onAccountDetailsClick: () -> Unit,
    onHelpSupportClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onDismissDialog: () -> Unit,
    modifier: Modifier = Modifier
)
```

| Parameter | Type | Description |
|---|---|---|
| `state` | `ProfileUiState` | Current profile state. |
| `onDarkModeToggle` | `(Boolean) -> Unit` | Toggles app light/dark theme preference. |
| `onLanguageSelect` | `(String) -> Unit` | Selects app language ("English", "Español"). |
| `onSecurityPrivacyClick` | `() -> Unit` | Opens security & privacy dialog. |
| `onAccountDetailsClick` | `() -> Unit` | Opens account details dialog. |
| `onHelpSupportClick` | `() -> Unit` | Triggers help & support action. |
| `onLogoutClick` | `() -> Unit` | Triggers user log out. |
| `onDismissDialog` | `() -> Unit` | Dismisses active profile dialog. |
| `modifier` | `Modifier` | Layout modifier. |

---

## 4. Send Money Multi-Step Flow

- **Package**: `com.bitdesal.kuenta.ui.screens.send`
- **Files**:
  - [`SendMoneyFlowScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/send/SendMoneyFlowScreen.kt)
  - [`SendRecipientScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/send/SendRecipientScreen.kt)
  - [`SendAmountScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/send/SendAmountScreen.kt)
  - [`SendReviewScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/send/SendReviewScreen.kt)
  - [`SendResultScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/send/SendResultScreen.kt)
- **UiState File**: [`SendMoneyUiState.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/send/SendMoneyUiState.kt)

### `SendMoneyUiState` Structure
```kotlin
sealed interface SendMoneyUiState {
    val stepIndex: Int
    val totalSteps: Int get() = 4

    data class RecipientSelection(
        val recentContacts: List<Contact> = emptyList(),
        val allContacts: List<Contact> = emptyList(),
        val searchQuery: String = ""
    ) : SendMoneyUiState

    data class AmountEntry(
        val selectedContact: Contact,
        val amountInputString: String = "0",
        val amountInMinorUnits: Long = 0L,
        val availableBalance: Money = Money(118000, "EUR"),
        val selectedCurrency: String = "EUR"
    ) : SendMoneyUiState

    data class Review(
        val selectedContact: Contact,
        val amount: Money,
        val transferFee: Money = Money(0, amount.currency),
        val total: Money = amount,
        val note: String = "",
        val demoPaymentResultSuccess: Boolean = true,
        val showFingerprintOverlay: Boolean = false
    ) : SendMoneyUiState

    data class Result(
        val recipientContact: Contact,
        val sentAmount: Money,
        val isSuccess: Boolean,
        val transactionMessage: String
    ) : SendMoneyUiState
}
```

### Flow Container Composable Signature & Callbacks
```kotlin
@Composable
fun SendMoneyFlowScreen(
    state: SendMoneyUiState,
    onSelectRecipient: (Contact) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onDigitClick: (Char) -> Unit,
    onBackspaceClick: () -> Unit,
    onContinueClick: () -> Unit,
    onCurrencyChange: (String) -> Unit,
    onToggleBiometricOverlay: (Boolean) -> Unit,
    onChangeDemoResult: (Boolean) -> Unit,
    onUpdateNote: (String) -> Unit,
    onConfirmSend: () -> Unit,
    onBackToHome: () -> Unit,
    onViewActivity: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
)
```

| Parameter | Type | Description |
|---|---|---|
| `state` | `SendMoneyUiState` | Current flow step state (`RecipientSelection`, `AmountEntry`, `Review`, `Result`). |
| `onSelectRecipient` | `(Contact) -> Unit` | Selects contact and moves to Amount Entry step. |
| `onSearchQueryChange` | `(String) -> Unit` | Updates contact search query. |
| `onDigitClick` | `(Char) -> Unit` | Appends keypad digit to amount input string. |
| `onBackspaceClick` | `() -> Unit` | Removes last digit from amount input string. |
| `onContinueClick` | `() -> Unit` | Confirms entered amount and moves to Review step. |
| `onCurrencyChange` | `(String) -> Unit` | Updates currency ("EUR", "USD", "GBP"). |
| `onToggleBiometricOverlay` | `(Boolean) -> Unit` | Opens or closes biometric/fingerprint authentication dialog. |
| `onChangeDemoResult` | `(Boolean) -> Unit` | Toggles demo result (True = Success, False = Failed). |
| `onUpdateNote` | `(String) -> Unit` | Updates transaction optional note text. |
| `onConfirmSend` | `() -> Unit` | Executes send transfer and moves to Result step. |
| `onBackToHome` | `() -> Unit` | Navigates back to Home screen. |
| `onViewActivity` | `() -> Unit` | Navigates to Activity tab. |
| `onBackClick` | `() -> Unit` | Returns to previous step in the flow. |
| `modifier` | `Modifier` | Layout modifier. |

---

## 5. Transaction Detail Screen

- **Package**: `com.bitdesal.kuenta.ui.screens.detail`
- **File**: [`TransactionDetailScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/detail/TransactionDetailScreen.kt)
- **UiState File**: [`TransactionDetailUiState.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/detail/TransactionDetailUiState.kt)

### `TransactionDetailUiState` Structure
```kotlin
data class TimelineStep(
    val title: String,
    val timestamp: String,
    val isCompleted: Boolean,
    val isCurrent: Boolean = false
)

sealed interface TransactionDetailUiState {
    data object Loading : TransactionDetailUiState
    data class Error(val message: String) : TransactionDetailUiState
    data class Content(
        val transaction: Transaction,
        val timelineSteps: List<TimelineStep> = emptyList(),
        val note: String? = null,
        val isFavorite: Boolean = false
    ) : TransactionDetailUiState
}
```

### Composable Signature & Callbacks
```kotlin
@Composable
fun TransactionDetailScreen(
    state: TransactionDetailUiState,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onEditNoteClick: () -> Unit,
    onReportProblemClick: () -> Unit,
    modifier: Modifier = Modifier
)
```

| Parameter | Type | Description |
|---|---|---|
| `state` | `TransactionDetailUiState` | Current detail state (`Loading`, `Error`, `Content`). |
| `onBackClick` | `() -> Unit` | Pops backstack or returns to previous screen. |
| `onFavoriteClick` | `() -> Unit` | Toggles transaction favorite status. |
| `onEditNoteClick` | `() -> Unit` | Triggers edit/add note action or dialog. |
| `onReportProblemClick` | `() -> Unit` | Triggers support / report problem action. |
| `modifier` | `Modifier` | Layout modifier. |

---

## 6. Tablet 2-Pane Support

The project includes an adaptive 2-pane tablet preview composable:
- **Composable**: `ActivityWithDetailTabletPreview` in [`TransactionDetailScreen.kt`](file:///home/caye/workspace/Kuenta/app/src/main/java/com/bitdesal/kuenta/ui/screens/detail/TransactionDetailScreen.kt)
- Renders `ActivityScreen` on the left pane (`weight(1f)`) and `TransactionDetailScreen` on the right pane (`weight(1f)`).
