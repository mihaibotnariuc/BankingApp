package com.banking.carddetails.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.banking.carddetails.CardDetailsScreen
import com.banking.carddetails.SmartSubscriptionsScreen
import com.banking.carddetails.SubscriptionDetailScreen
import com.banking.carddetails.LoadingScreen
import com.banking.carddetails.WebViewScreen

object Routes {
    const val CARD = "card"
    const val SMART = "smart_subscriptions"
    const val DETAIL = "subscription_detail"
    const val LOADING = "loading"
    const val WEB = "webview"
}

@Composable
fun AppNavHost(nav: NavHostController) {
    NavHost(
        navController = nav,
        startDestination = Routes.CARD
    ) {
        composable(Routes.CARD) {
            CardDetailsScreen(
                onBack = { nav.popBackStack() },
                onOpenSubscriptions = { nav.navigate(Routes.SMART) },
                onOpenSubscriptionDetail = { nav.navigate(Routes.DETAIL) }
            )
        }

        composable(Routes.SMART) {
            SmartSubscriptionsScreen(
                onBack = { nav.popBackStack() },
                onSubscriptionClick = { nav.navigate(Routes.DETAIL) }
            )
        }

        composable(Routes.DETAIL) {
            SubscriptionDetailScreen(
                onBack = { nav.popBackStack() },
                onManage = { nav.navigate(Routes.WEB) },
                onViewReceipt = { nav.navigate(Routes.LOADING) }
            )
        }

        composable(Routes.LOADING) {
            LoadingScreen(onBack = { nav.popBackStack() })
        }

        composable(Routes.WEB) {
            WebViewScreen(
                onBack = { nav.popBackStack() },
                url = "https://accounts.spotify.com/en/login?continue=https%3A%2F%2Fwww.spotify.com%2Fus%2Faccount%2Fsubscription%2Fmanage%2F"
            )
        }
    }
}
