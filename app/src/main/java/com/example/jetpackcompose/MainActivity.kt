package com.example.jetpackcompose

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.jetpackcompose.Navigation.BottomNavigationBar
//import com.example.jetpackcompose.Navigation.TopDrawerContent
import com.example.jetpackcompose.model.Screen
import com.example.jetpackcompose.repository.ProductRepository

import com.example.jetpackcompose.screens.*
import com.example.jetpackcompose.util.EncryptedPrefsManager
import com.example.jetpackcompose.viewmodel.FruitViewModel
import com.example.jetpackcompose.viewmodel.ProductViewModel

import com.example.jetpackcompose.viewmodel.TodoViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val todoViewModel = ViewModelProvider(this)[TodoViewModel::class.java]

        val productRepository = ProductRepository()
        val productViewModelFactory = ProductViewModelFactory(productRepository)

        val productViewModel = ViewModelProvider(this, productViewModelFactory)[ProductViewModel::class.java]


        setContent {
            val navController = rememberNavController()
            val userViewModel: UserViewModel = viewModel()
            val fruitViewModel: FruitViewModel = viewModel()
            val productViewModel : ProductViewModel = viewModel()
            var isLoggedIn by remember { mutableStateOf<Boolean?>(null) }
            val drawerState = rememberDrawerState(DrawerValue.Closed)
            val coroutineScope = rememberCoroutineScope()

            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            val showNavigationBars = currentRoute in listOf(
                Screen.Detials.rout,
                Screen.FruitList.rout,
                Screen.SateRecompositon.rout,
                Screen.TodoListScreen.rout
            )

            LaunchedEffect(Unit) {
                isLoggedIn = EncryptedPrefsManager.getLoginState(this@MainActivity)
            }

            if (isLoggedIn == null) {
                SplashScreen(navController)
            }
            else {
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
//                        TopDrawerContent(navController, drawerState, currentRoute)
                    }
                ) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
//                        topBar = {
//                            if (showNavigationBars) {
//                                TopAppBar(
//                                    title = { Text("Hola, Roberto \n 22 de Septiembre, 2023", fontSize = 15.sp) },
//                                    navigationIcon = {
//                                        IconButton(onClick = {
//                                            coroutineScope.launch {
//                                                drawerState.open()
//                                            }
//                                        }) {
//                                            Icon(Icons.Default.Menu, contentDescription = "Menu")
//                                        }
//                                    }
//                                )
//                            }
//                        },
                        bottomBar = {
                            if (showNavigationBars) {
                                BottomNavigationBar(navController)
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = if (isLoggedIn == true)
//                                Screen.PassCheckScreen.rout
                                Screen.Detials.rout
                            else
                                Screen.Register.rout,
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable(Screen.Splash.rout) {
                                SplashScreen(navController)
                            }
                            composable(Screen.Register.rout) {
                                RegistrationScreen(navController, userViewModel)
                            }
                            composable(Screen.PassCheckScreen.rout) {
                                PassCheckScreen(navController, userViewModel)
                            }
                            composable(Screen.Detials.rout) {
                                DetailScreen(navController, userViewModel)
                            }
                            composable(Screen.FruitList.rout) {
                                FruitLazyColumn(navController, fruitViewModel)
                            }
                            composable(Screen.TodoListScreen.rout) {
                                TodoListPage(navController, todoViewModel)
                            }
                            composable(Screen.ProductListScreen.rout) {
                                ProductListSceen(navController,productViewModel)
                            }
                            composable(Screen.UserDataListScreen.rout) {
                                SplitPayScreen(navController)
                            }


                            composable(Screen.SateRecompositon.rout) {
                                Counter()
                            }
                        }
                    }
                }
            }
        }
    }
}
