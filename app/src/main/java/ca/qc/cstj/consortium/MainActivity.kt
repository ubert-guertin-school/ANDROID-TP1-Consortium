package ca.qc.cstj.consortium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.navigation3.ui.NavDisplay
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import ca.qc.cstj.consortium.core.Constants
import ca.qc.cstj.consortium.ui.navigation.Route
import ca.qc.cstj.consortium.ui.screens.deliveries.add.NewDeliveryScreen
import ca.qc.cstj.consortium.ui.screens.deliveries.list.DeliveriesScreen
import ca.qc.cstj.consortium.ui.screens.home.HomeScreen
import ca.qc.cstj.consortium.ui.theme.ConsortiumTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConsortiumTheme(dynamicColor = false) {

                val backStack = remember { mutableStateListOf<Route>(Route.HomeRoute) }

                NavDisplay(
                    modifier = Modifier.fillMaxSize(),
                    backStack = backStack,

                    popTransitionSpec = {
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(Constants.ANIMATION_DURATION)
                        ) + fadeIn() togetherWith slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(Constants.ANIMATION_DURATION)
                        ) + fadeOut()
                    },

                    transitionSpec = {
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(Constants.ANIMATION_DURATION)
                        ) + fadeIn() togetherWith slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(Constants.ANIMATION_DURATION)
                        ) + fadeOut()
                    },

                    predictivePopTransitionSpec = {
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(Constants.ANIMATION_DURATION)
                        ) + fadeIn() togetherWith slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(Constants.ANIMATION_DURATION)
                        ) + fadeOut()
                    },

                    entryProvider = { route ->
                        when(route) {
                            is Route.HomeRoute -> NavEntry(route) {
                                HomeScreen(
                                    toDeliveriesScreen = { username ->
                                        backStack.add(Route.ListDeliveriesRoute(username = username))
                                    }
                                )
                            }

                            is Route.ListDeliveriesRoute -> NavEntry(route) {
                                DeliveriesScreen(
                                    toNewDeliveryScreen = { backStack.add(Route.AddDeliveryRoute) },
                                    onNavigateBack = { backStack.removeAt(backStack.lastIndex) },
                                    username = route.username
                                )
                            }

                            is Route.AddDeliveryRoute -> NavEntry(route) {
                                NewDeliveryScreen(
                                    toDeliveriesScreen = { backStack.removeAt(backStack.lastIndex) }
                                )
                            }
                        }
                    }
                )
            }
        }
    }
}