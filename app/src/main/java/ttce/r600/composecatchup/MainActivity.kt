package ttce.r600.composecatchup

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import dagger.hilt.android.AndroidEntryPoint
import ttce.r600.composecatchup.base.BaseActivity
import ttce.r600.composecatchup.presentation.navigation.Route
import ttce.r600.composecatchup.presentation.screens.*
import ttce.r600.composecatchup.ui.theme.ComposeCatchupTheme

@AndroidEntryPoint
class MainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val settingsViewModel: SettingsViewModel = hiltViewModel()
            val isDarkModePref by settingsViewModel.isDarkMode.collectAsState()
            val darkTheme = isDarkModePref

            ComposeCatchupTheme(darkTheme = darkTheme) {
                MainNavigation()
            }
        }
    }
}

@Composable
fun MainNavigation() {
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(Route.Splash)

    NavDisplay(
        backStack = backStack,
        onBack = { 
            if (backStack.size > 1) {
                backStack.removeAt(backStack.size - 1)
            }
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Splash> {
                SplashScreen(
                    onNavigateToLogin = {
                        backStack.clear()
                        backStack.add(Route.Login)
                    },
                    onNavigateToHome = {
                        backStack.clear()
                        backStack.add(Route.Home)
                    }
                )
            }
            entry<Route.Login> {
                LoginScreen(
                    onNavigateToHome = {
                        backStack.clear()
                        backStack.add(Route.Home)
                    }
                )
            }
            entry<Route.Home> {
                HomeScreen(
                    onNavigateToSettings = {
                        backStack.add(Route.Settings)
                    }
                )
            }
            entry<Route.Settings> {
                SettingsScreen(
                    onNavigateBack = {
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.size - 1)
                        }
                    }
                )
            }
        }
    )
}
