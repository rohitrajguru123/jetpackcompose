package com.example.jetpackcompose.Navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.jetpackcompose.R
import com.example.jetpackcompose.model.NavigationItem
import com.example.jetpackcompose.model.Screen

@Composable
fun BottomNavigationBar(
    navController: NavController
) {
    val selectedIndex = rememberSaveable { mutableStateOf(0) }

    val navigationItems = listOf(
        NavigationItem(
            title = "Transferir",
            icon = painterResource(R.drawable.outline_compare_arrows_24),
            route = Screen.Detials.rout
        ),
        NavigationItem(
            title = "Pagar",
            icon = painterResource(R.drawable.outline_universal_currency_alt_24),
            route = Screen.FruitList.rout
        ),
        NavigationItem(
            title = "Código cash",
            icon = painterResource(R.drawable.outline_arrow_circle_right_24),
            route = Screen.SateRecompositon.rout
        ),
        NavigationItem(
            title = "Solicitar\nproductos",
            icon = painterResource(R.drawable.outline_hand_package_24),
            route = Screen.TodoListScreen.rout
        )
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        navigationItems.forEachIndexed { index, item ->
            val isSelected = selectedIndex.value == index
            val saffron = colorResource(id = R.color.saffron)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        selectedIndex.value = index
                        navController.navigate(item.route)
                    }
                    .padding(vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top saffron indicator
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .height(3.dp)
                            .fillMaxWidth()
                            .background(
                                color = saffron,
                                shape = RoundedCornerShape(topStart = 2.dp, topEnd = 2.dp)
                            )
                    )
                } else {
                    Spacer(modifier = Modifier.height(3.dp))
                }

                Spacer(modifier = Modifier.height(4.dp))

                Icon(
                    painter = item.icon,
                    contentDescription = item.title,
                    tint = if (isSelected) saffron else Color.Gray,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = item.title,
                    fontSize = 12.sp,
                    color = if (isSelected) saffron else Color.Gray
                )
            }
        }
    }
}
