package com.example.jetpackcompose.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.jetpackcompose.R
import com.example.jetpackcompose.model.Screen

@Composable
fun PassCheckScreen(navController: NavController, viewModel: UserViewModel = viewModel()) {
    val passwordError by viewModel.passwordError
    val context = LocalContext.current
    var passwordvisble by remember { mutableStateOf(false) }
    Surface(
        modifier = Modifier
            .background(Color.White)
            .clickable{

            }
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth()
                    .padding(20.dp)
                    .background(Color.White),
                shape = RoundedCornerShape(8.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(20.dp)
                ) {


                    Image(
                        painter = painterResource(id = R.drawable.jetpack_icon),
                        contentDescription = "Jetpack",
                        modifier = Modifier
                            .size(200.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Text(
                        text = "Login in Now",
                        Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 10.dp),
                        style = TextStyle(
                            color = Color.Blue,
                            fontSize = 18.sp,
                            fontFamily = FontFamily.Default,
                            fontWeight = FontWeight.W800
                        )

                    )
                    Text(
                        text = "Please Enter Password",
                        Modifier
                            .align(Alignment.CenterHorizontally),
                        style = TextStyle(
                            color = Color.Black,
                            fontFamily = FontFamily.Default,
                        )

                    )


                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = viewModel.passwordcheck.value,
                        onValueChange = { viewModel.passwordcheck.value = it },
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Password"
                            )
                        },
                        label = { Text("Password") },
                        isError = passwordError != null,
                        modifier = Modifier.fillMaxWidth(),
                        visualTransformation = if (passwordvisble) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            val image = if (passwordvisble) Icons.Filled.Lock else Icons.Filled.Info
                            val description =
                                if (passwordvisble) "Hide Password" else "Show password"
                            IconButton(onClick = { passwordvisble = !passwordvisble }) {
                                Icon(imageVector = image, contentDescription = description)
                            }
                        }
                    )

                    if (passwordError != null) {
                        Text(
                            text = passwordError!!,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }


                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {

                            viewModel.passCheck(context) { succes ->
                                if (succes) {
                                    navController.navigate(Screen.Detials.rout) {
                                        popUpTo(Screen.PassCheckScreen.rout) { inclusive = true }
                                    }
                                }
                            }
                        },
                        shape = RoundedCornerShape(20),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Login")

                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    Row(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                    ) {
                        Text("Don't Have Account?")
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("Signup", color = Color.Blue, fontWeight = FontWeight.Bold)
                    }

                }
            }
        }
    }

}


@Preview(showBackground = true)
@Composable
fun PreviewPassCheck() {
    val navController = rememberNavController()

    val fakeViewModel = object : UserViewModel() {
        init {
            passwordcheck.value = "Pass@123"
            nameError.value = null
            passwordError.value = null
        }

        fun validateAndSave(): Boolean {
            return true
        }
    }

    PassCheckScreen(navController = navController, viewModel = fakeViewModel)
}
