package com.example.jetpackcompose.Navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.jetpackcompose.R
import com.example.jetpackcompose.model.NavigationItem
import com.example.jetpackcompose.model.Screen


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavigationBar(
    navController: NavController
) {
    val selectedNavigationIndex = rememberSaveable {
        mutableStateOf(0)
    }
    val navigationItem = listOf(
        NavigationItem(
            title = "Transferir",
            icon = painterResource(R.drawable.outline_compare_arrows_24),
            route = Screen.Detials.rout
        ), NavigationItem(
            title = "Pager",
            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
            route = Screen.FruitList.rout
        ), NavigationItem(
            title = "Codigo \n ncash",
            icon = painterResource(R.drawable.outline_arrow_circle_right_24),
            route = Screen.SateRecompositon.rout
        ), NavigationItem(
            title = "Solicitar \n productors",
            icon = painterResource(R.drawable.outline_hand_package_24),
            route = Screen.TodoListScreen.rout
        )

    )
    NavigationBar(contentColor = Color.White) {
        navigationItem.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedNavigationIndex.value == index,
                onClick = {
                    selectedNavigationIndex.value = index
                    navController.navigate(item.route)
                },
                icon = {
                    Icon(painter = item.icon, contentDescription = item.title)
                }, label = {
                    Text(
                        item.title,
                        color = if (index == selectedNavigationIndex.value)
                            Color.Black
                        else Color.Gray
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = colorResource(id = R.color.saffron)
//                    indicatorColor = MaterialTheme.colorScheme.primary
                )

            )
        }
    }
}