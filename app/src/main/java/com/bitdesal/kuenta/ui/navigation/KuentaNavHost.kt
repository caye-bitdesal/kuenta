package com.bitdesal.kuenta.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.ui.screens.activity.ActivityScreen
import com.bitdesal.kuenta.ui.screens.activity.ActivityUiState
import com.bitdesal.kuenta.ui.screens.detail.TransactionDetailScreen
import com.bitdesal.kuenta.ui.screens.detail.TransactionDetailUiState
import com.bitdesal.kuenta.ui.screens.home.HomeDialogState
import com.bitdesal.kuenta.ui.screens.home.HomeScreen
import com.bitdesal.kuenta.ui.screens.home.HomeUiState
import com.bitdesal.kuenta.ui.screens.profile.ProfileScreen
import com.bitdesal.kuenta.ui.screens.profile.ProfileUiState
import com.bitdesal.kuenta.ui.screens.send.SendMoneyFlowScreen
import com.bitdesal.kuenta.ui.screens.send.SendMoneyUiState

@Composable
fun KuentaNavHost(
    modifier: Modifier = Modifier
) {
    val topLevelBackStack = remember { TopLevelBackStack(Home) }
    var homeState by remember { mutableStateOf(DemoData.homeSuccess()) }
    var profileState by remember { mutableStateOf(DemoData.profileContent()) }

    val currentKey = topLevelBackStack.backStack.lastOrNull()
    val showBottomBar = currentKey in TopLevelKeys

    Scaffold(
        modifier = modifier,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    TopLevelDestinations.forEach { destination ->
                        val isSelected = destination.key == topLevelBackStack.topLevelKey
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { topLevelBackStack.addTopLevel(destination.key) },
                            icon = {
                                Icon(
                                    imageVector = destination.icon,
                                    contentDescription = stringResource(destination.labelRes)
                                )
                            },
                            label = { Text(stringResource(destination.labelRes)) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = topLevelBackStack.backStack,
            onBack = { topLevelBackStack.removeLast() },
            modifier = Modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<Home> {
                    HomeRoute(
                        state = homeState,
                        onStateChange = { homeState = it },
                        onSendClick = { topLevelBackStack.addTopLevel(SendMoney) },
                        onTransactionClick = { id ->
                            topLevelBackStack.add(TransactionDetail(id))
                        },
                        onSeeAllClick = { topLevelBackStack.addTopLevel(Activity) }
                    )
                }
                entry<Activity> {
                    ActivityRoute(
                        onTransactionClick = { id ->
                            topLevelBackStack.add(TransactionDetail(id))
                        }
                    )
                }
                entry<Profile> {
                    ProfileRoute(
                        state = profileState,
                        onStateChange = { profileState = it }
                    )
                }
                entry<SendMoney> {
                    SendMoneyRoute(
                        onBackToHome = {
                            topLevelBackStack.clearAndSwitchTo(Home)
                        },
                        onViewActivity = {
                            topLevelBackStack.clearAndSwitchTo(Activity)
                        },
                        onBackClick = { topLevelBackStack.removeLast() }
                    )
                }
                entry<TransactionDetail> { key ->
                    TransactionDetailRoute(
                        transactionId = key.transactionId,
                        onBackClick = { topLevelBackStack.removeLast() }
                    )
                }
            }
        )
    }
}

@Composable
private fun HomeRoute(
    state: HomeUiState.Success,
    onStateChange: (HomeUiState.Success) -> Unit,
    onSendClick: () -> Unit,
    onTransactionClick: (String) -> Unit,
    onSeeAllClick: () -> Unit
) {
    HomeScreen(
        state = state,
        onSendClick = onSendClick,
        onRequestClick = {
            onStateChange(state.copy(activeDialog = HomeDialogState.RequestMoney))
        },
        onTopUpClick = {
            onStateChange(state.copy(activeDialog = HomeDialogState.TopUp))
        },
        onTransactionClick = onTransactionClick,
        onSeeAllClick = onSeeAllClick,
        onToggleBalanceVisibility = {
            onStateChange(state.copy(isBalanceVisible = !state.isBalanceVisible))
        },
        onCurrencySelected = { newCurrency ->
            onStateChange(
                state.copy(
                    currency = newCurrency,
                    totalBalance = Money(state.totalBalance.amount, newCurrency),
                    availableBalance = Money(state.availableBalance.amount, newCurrency)
                )
            )
        },
        onCardDetailsClick = {
            onStateChange(state.copy(activeDialog = HomeDialogState.CardDetails))
        },
        onDismissDialog = {
            onStateChange(state.copy(activeDialog = null))
        }
    )
}

@Composable
private fun ActivityRoute(
    onTransactionClick: (String) -> Unit
) {
    var state by remember {
        mutableStateOf(
            ActivityUiState.Content(
                transactionsGroupedByDate = mapOf(
                    "Today" to DemoData.transactions.take(2),
                    "Yesterday" to DemoData.transactions.drop(2)
                )
            )
        )
    }

    ActivityScreen(
        state = state,
        onSearchQueryChange = { query ->
            val content = state as? ActivityUiState.Content ?: return@ActivityScreen
            state = content.copy(searchQuery = query)
        },
        onCategorySelect = { category ->
            val content = state as? ActivityUiState.Content ?: return@ActivityScreen
            state = content.copy(selectedCategory = category)
        },
        onTransactionClick = onTransactionClick,
        onRefresh = {
            val content = state as? ActivityUiState.Content ?: return@ActivityScreen
            state = content.copy(isRefreshing = false)
        }
    )
}

@Composable
private fun ProfileRoute(
    state: ProfileUiState.Content,
    onStateChange: (ProfileUiState.Content) -> Unit
) {
    ProfileScreen(
        state = state,
        onToggleDarkMode = { enabled ->
            onStateChange(state.copy(isDarkMode = enabled))
        },
        onLanguageClick = {
            onStateChange(state.copy(showLanguageDialog = true))
        },
        onLanguageSelect = { language ->
            onStateChange(
                state.copy(
                    currentLanguage = language,
                    showLanguageDialog = false
                )
            )
        },
        onDismissLanguageDialog = {
            onStateChange(state.copy(showLanguageDialog = false))
        },
        onSecurityClick = {},
        onHelpClick = {},
        onLogoutClick = {}
    )
}

@Composable
private fun SendMoneyRoute(
    onBackToHome: () -> Unit,
    onViewActivity: () -> Unit,
    onBackClick: () -> Unit
) {
    var state by remember { mutableStateOf<SendMoneyUiState>(DemoData.sendRecipientSelection()) }

    SendMoneyFlowScreen(
        state = state,
        onSelectRecipient = { contact ->
            state = SendMoneyUiState.AmountEntry(
                selectedContact = contact,
                availableBalance = Money(1180000, "EUR")
            )
        },
        onSearchQueryChange = { query ->
            val selection = state as? SendMoneyUiState.RecipientSelection ?: return@SendMoneyFlowScreen
            state = selection.copy(searchQuery = query)
        },
        onDigitClick = { digit ->
            val amount = state as? SendMoneyUiState.AmountEntry ?: return@SendMoneyFlowScreen
            val nextInput = when {
                amount.amountInputString == "0" -> digit.toString()
                else -> amount.amountInputString + digit
            }
            state = amount.copy(
                amountInputString = nextInput,
                amountInMinorUnits = nextInput.toLongOrNull() ?: 0L
            )
        },
        onBackspaceClick = {
            val amount = state as? SendMoneyUiState.AmountEntry ?: return@SendMoneyFlowScreen
            val nextInput = amount.amountInputString.dropLast(1).ifEmpty { "0" }
            state = amount.copy(
                amountInputString = nextInput,
                amountInMinorUnits = nextInput.toLongOrNull() ?: 0L
            )
        },
        onContinueClick = {
            val amount = state as? SendMoneyUiState.AmountEntry ?: return@SendMoneyFlowScreen
            val money = Money(amount.amountInMinorUnits, amount.selectedCurrency)
            state = SendMoneyUiState.Review(
                selectedContact = amount.selectedContact,
                amount = money,
                transferFee = Money(0, money.currency),
                total = money
            )
        },
        onCurrencyChange = { currency ->
            val amount = state as? SendMoneyUiState.AmountEntry ?: return@SendMoneyFlowScreen
            state = amount.copy(selectedCurrency = currency)
        },
        onToggleBiometricOverlay = { show ->
            val review = state as? SendMoneyUiState.Review ?: return@SendMoneyFlowScreen
            state = review.copy(showFingerprintOverlay = show)
        },
        onChangeDemoResult = { success ->
            val review = state as? SendMoneyUiState.Review ?: return@SendMoneyFlowScreen
            state = review.copy(demoPaymentResultSuccess = success)
        },
        onUpdateNote = { note ->
            val review = state as? SendMoneyUiState.Review ?: return@SendMoneyFlowScreen
            state = review.copy(note = note)
        },
        onConfirmSend = {
            val review = state as? SendMoneyUiState.Review ?: return@SendMoneyFlowScreen
            state = SendMoneyUiState.Result(
                recipientContact = review.selectedContact,
                sentAmount = review.amount,
                isSuccess = review.demoPaymentResultSuccess,
                transactionMessage = if (review.demoPaymentResultSuccess) {
                    "Ref ID: #TXN-98415 • Sent instantly"
                } else {
                    "Payment could not be completed"
                }
            )
        },
        onBackToHome = onBackToHome,
        onViewActivity = onViewActivity,
        onBackClick = {
            when (val current = state) {
                is SendMoneyUiState.AmountEntry -> {
                    state = DemoData.sendRecipientSelection()
                }
                is SendMoneyUiState.Review -> {
                    state = SendMoneyUiState.AmountEntry(
                        selectedContact = current.selectedContact,
                        amountInputString = current.amount.amount.toString(),
                        amountInMinorUnits = current.amount.amount,
                        availableBalance = Money(1180000, current.amount.currency),
                        selectedCurrency = current.amount.currency
                    )
                }
                else -> onBackClick()
            }
        }
    )
}

@Composable
private fun TransactionDetailRoute(
    transactionId: String,
    onBackClick: () -> Unit
) {
    var state by remember(transactionId) {
        mutableStateOf(DemoData.transactionDetail(transactionId))
    }

    TransactionDetailScreen(
        state = state,
        onBackClick = onBackClick,
        onFavoriteClick = {
            val content = state as? TransactionDetailUiState.Content ?: return@TransactionDetailScreen
            state = content.copy(isFavorite = !content.isFavorite)
        },
        onEditNoteClick = {},
        onReportProblemClick = {}
    )
}
