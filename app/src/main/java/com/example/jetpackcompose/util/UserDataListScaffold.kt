//package com.example.jetpackcompose.util
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.material.Icon
//import androidx.compose.material.IconButton
//import androidx.compose.material.Scaffold
//import androidx.compose.material.Text
//import androidx.compose.material.TopAppBar
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.KeyboardArrowLeft
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.res.colorResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import com.example.jetpackcompose.R
//
//@Composable
//fun UserDataListScaffold(
//    title: String,
//    navController: NavController,
//    content: @Composable (PaddingValues) -> Unit
//) {
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                backgroundColor = colorResource(android.R.color.white),
//                contentColor = colorResource(R.color.saffron),
//                elevation = 4.dp
//            ) {
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 16.dp),
//                    verticalAlignment = Alignment.CenterVertically,
//                    horizontalArrangement = Arrangement.SpaceBetween
//                ) {
//                    IconButton(onClick = { navController.popBackStack() }) {
//                        Icon(
//                            Icons.Filled.KeyboardArrowLeft,
//                            contentDescription = "Back",
//                            modifier = Modifier.size(38.dp)
//                        )
//                    }
//                    Box(
//                        modifier = Modifier.weight(1f),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Text(text = title, color = Color.Blue, fontWeight =  FontWeight.Bold)
//                    }
//                    Spacer(modifier = Modifier.width(48.dp))
//                }
//            }
//
//        },
//        content = content
//    )
//}