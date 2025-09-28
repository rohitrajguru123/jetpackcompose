//package com.example.jetpackcompose.Navigation
//
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowDropDown
//import androidx.compose.material.icons.filled.Info
//import androidx.compose.material.icons.filled.List
//import androidx.compose.material.icons.filled.Lock
//import androidx.compose.material.icons.filled.Menu
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import com.example.jetpackcompose.R
//import com.example.jetpackcompose.model.NavigationItem
//import com.example.jetpackcompose.model.Screen
//import com.example.jetpackcompose.screens.UserViewModel
//import kotlinx.coroutines.launch
//
//@Composable
//fun TopDrawerContent(
//    navController: NavController,
//    drawerState: DrawerState,
//    currentRoute: String?
//) {
//    val coroutineScope = rememberCoroutineScope()
//
//    val navigationItems = listOf(
//        NavigationItem(
//            "Detials",
//            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
//            Screen.Detials.rout
//        ),
//        NavigationItem(
//            "Fruit List",
//            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
//            Screen.FruitList.rout
//        ),
//        NavigationItem(
//            "State",
//            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
//            Screen.SateRecompositon.rout
//        ),
//        NavigationItem(
//            "Todo List",
//            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
//            Screen.TodoListScreen.rout
//        ),
//        NavigationItem(
//            "Product List",
//            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
//            Screen.ProductListScreen.rout
//        ),
//        NavigationItem(
//            "User List",
//            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
//            Screen.UserDataListScreen.rout
//        )
//    )
//
//    ModalDrawerSheet {
//        Spacer(modifier = Modifier.height(12.dp))
//        Text(
//            text = "Navigation Menu",
//            style = MaterialTheme.typography.titleLarge,
//            modifier = Modifier.padding(16.dp)
//        )
//        navigationItems.forEach { item ->
//            NavigationDrawerItem(
//                label = { Text(item.title) },
//                icon = { Icon(item.icon, contentDescription = item.title) },
//                selected = currentRoute == item.route,
//                onClick = {
//                    coroutineScope.launch {
//                        drawerState.close()
//                    }
//                    navController.navigate(item.route) {
//                        launchSingleTop = true
//                        popUpTo(Screen.Detials.rout) { inclusive = false }
//                    }
//                },
//                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
//            )
//        }
//
//        NavigationDrawerItem(
//            label = { Text("Logout") },
//            icon = { Icon(Icons.Default.Lock, contentDescription = "Logout") },
//            selected = false,
//            onClick = {
//                coroutineScope.launch {
//                    drawerState.close()
//                }
//                val context = navController.context
//                val viewModel = UserViewModel()
//                viewModel.logout(context) {
//                    navController.navigate("register") {
//                        popUpTo(0) { inclusive = true }
//                    }
//                }
//            },
//            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
//        )
//
//    }
//}
