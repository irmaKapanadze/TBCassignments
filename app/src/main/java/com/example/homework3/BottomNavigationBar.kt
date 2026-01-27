package com.example.homework3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.homework3.ui.theme.Radius
import com.example.homework3.ui.theme.Spacer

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
            .background(MaterialTheme.colorScheme.background)
    ) {
        NavigationBar(containerColor =MaterialTheme.colorScheme.secondaryContainer){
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
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                                    shape = CircleShape
                                )
                                .padding(Spacer.spacing10)
                        ) {
                            Icon(
                                painter = painterResource(item.iconRes),
                                contentDescription = null,
                                tint = if (isSelected) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSecondary
                            )
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.surfaceVariant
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



