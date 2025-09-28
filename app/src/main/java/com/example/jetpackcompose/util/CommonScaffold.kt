//package com.example.jetpackcompose.util
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material.Icon
//import androidx.compose.material.IconButton
//import androidx.compose.material.Scaffold
//import androidx.compose.material.Text
//import androidx.compose.material.TopAppBar
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowBack
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.res.colorResource
//import androidx.navigation.NavController
//import com.example.jetpackcompose.R
//
//
//@Composable
//fun CommonScaffold(
//    title: String,
//    navController: NavController,
//    showBackButton: Boolean = true,
//    content: @Composable (PaddingValues) -> Unit
//) {
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = {
//                    Text(text = title, color = Color.White)
//                },
//                navigationIcon = if (showBackButton) {
//                    {
//                        IconButton(onClick = {
//                            navController.popBackStack()
//                        }) {
//                            Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
//                        }
//                    }
//                } else null,
//                backgroundColor = colorResource(R.color.purple_200),
//                contentColor = Color.White
//            )
//        },
//        content = { paddingValues ->
//            Column(
//                modifier = Modifier
//                    .padding(paddingValues)
//                    .fillMaxSize()
//                    .background(Color(0xff8d6e63)),
//                verticalArrangement = Arrangement.Center,
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                content(paddingValues)
//            }
//        }
//    )
//}
