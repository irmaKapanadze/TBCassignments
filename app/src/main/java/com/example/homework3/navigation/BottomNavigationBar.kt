package com.example.homework3.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.homework3.R
import com.example.homework3.presentation.screen.favorites.navigation.FavoritesTabRoute
import com.example.homework3.presentation.screen.home.navigation.HomeTabRoute
import com.example.homework3.presentation.screen.messages.navigation.MessagesTabRoute
import com.example.homework3.ui.theme.theme.LocalColors
import com.example.homework3.ui.theme.general.Spacer

@Composable
fun BottomNavigationBar(
    navController: NavHostController
) {
    val items = listOf(
        BottomNavItem(
            route = FavoritesTabRoute,
            routeName = FavoritesTabRoute::class.qualifiedName!!,
            iconRes = R.drawable.heart_icon
        ),
        BottomNavItem(
            route = HomeTabRoute,
            routeName = HomeTabRoute::class.qualifiedName!!,
            iconRes = R.drawable.home_icon
        ),
        BottomNavItem(
            route = MessagesTabRoute,
            routeName = MessagesTabRoute::class.qualifiedName!!,
            iconRes = R.drawable.message_icon
        )
    )

    Box(
        modifier = Modifier
            .clip(
                RoundedCornerShape(
                    topStart = Spacer.spacing16,
                    topEnd = Spacer.spacing16
                )
            )
            .background(LocalColors.current.primary)
    ) {
        NavigationBar(containerColor =LocalColors.current.primary){
            val currentRoute =
                navController.currentBackStackEntryAsState().value
                    ?.destination
                    ?.route

            items.forEach { item ->
                val isSelected = currentRoute == item.routeName

                NavigationBarItem(
                    selected = isSelected,
                    onClick = {
                        navController.navigate(item.route) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                        }
                    },
                    icon = {
                            Icon(
                                painter = painterResource(item.iconRes),
                                contentDescription = null,
                                tint =if (isSelected) LocalColors.current.secondary else LocalColors.current.onPrimary
                            )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = LocalColors.current.surfaceVariant
                    )
                )
            }
        }
    }
}

data class BottomNavItem(
    val route: Any,
    val routeName: String,
    val iconRes: Int
)



