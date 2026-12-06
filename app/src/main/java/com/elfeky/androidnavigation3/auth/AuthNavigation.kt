package com.elfeky.androidnavigation3.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.elfeky.androidnavigation3.navigation.Route

@Composable
fun AuthNavigation(
    modifier: Modifier = Modifier,
    onLogin:()-> Unit
) {
    val authBackStack = rememberNavBackStack(Route.Auth.Login)
    val sharedAuthViewModel = viewModel{ SharedAuthViewModel() }
    NavDisplay(
        backStack = authBackStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Auth.Login>{
                LoginScreen(
                    sharedAuthViewModel = sharedAuthViewModel,
                    onLogin = {onLogin()},
                    onRegister = {authBackStack.add(Route.Auth.Register)}
                )
            }
            entry<Route.Auth.Register>{
                RegisterScreen(
                    sharedAuthViewModel = sharedAuthViewModel
                )
            }
        }
    )
}