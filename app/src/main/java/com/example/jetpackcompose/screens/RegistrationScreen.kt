package com.example.jetpackcompose.screens


import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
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
import androidx.compose.ui.window.Dialog
import androidx.core.app.NotificationCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.jetpackcompose.R
import com.example.jetpackcompose.ui.theme.DeepBlue
import com.example.jetpackcompose.ui.theme.SkyBlue
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(navController: NavController, viewModel: UserViewModel = viewModel()) {
    val name by viewModel.name
    val password by viewModel.password
    val nameError by viewModel.nameError
    val passwordError by viewModel.passwordError
    val context = LocalContext.current
    var passwordd by remember { mutableStateOf("") }
    var passwordvisble by remember { mutableStateOf(false) }

    val bottomSheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showSheet by rememberSaveable { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(DeepBlue, SkyBlue)
                    )
                )
        ) {


            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.Center
                ) {

                    Spacer(modifier = Modifier.height(100.dp))
                    Image(
                        painter = painterResource(id = R.drawable.logobpd),
                        contentDescription = "Jetpack",
                        modifier = Modifier
                            .size(100.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(100.dp))

                    OutlinedTextField(
                        value = name,
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = "Name",
                                tint = Color(0xFF625b71)
                            )
                        }, placeholder = {
                            Text("Name", color = Color.Black)
                        },
                        shape = RoundedCornerShape(10.dp),
                        onValueChange = { viewModel.name.value = it },
                        isError = nameError != null,
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            disabledContainerColor = Color.Gray,
                        )
                    )
                    if (nameError != null) {
                        Text(nameError!!, color = MaterialTheme.colorScheme.error)
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        value = password,
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "PassWord"
                            )
                        }, placeholder = {
                            Text("Password", color = Color.Black)
                        },
                        shape = RoundedCornerShape(10.dp),
                        onValueChange = { viewModel.password.value = it },
                        isError = passwordError != null,
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            disabledContainerColor = Color.Gray,
                        ),
                        visualTransformation = if (passwordvisble) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            val image = if (passwordvisble)
                                Icons.Filled.Lock
                            else
                                Icons.Filled.Info
                            val description =
                                if (passwordvisble) "Hide Password" else "Show password"
                            IconButton(onClick = { passwordvisble = !passwordvisble }) {
                                Icon(imageVector = image, contentDescription = description)
                            }
                        }
                    )
                    if (passwordError != null) {
                        Text(passwordError!!, color = MaterialTheme.colorScheme.error)
                        showSheet = true
                        scope.launch { bottomSheetState.show() }
                    }

                    Spacer(modifier = Modifier.height(50.dp))

                    Button(
                        onClick = {

                            viewModel.validateAndSave(context) { succes ->
                                if (succes) {
                                    navController.navigate("detail") {
                                        popUpTo("register") { inclusive = true }
                                    }
                                } else {
                                    showSheet = true
                                    scope.launch { bottomSheetState.show() }
                                }
                            }
                        },
                        shape = RoundedCornerShape(15),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFED8B00),
                            contentColor = Color.White
                        )
                    ) {
                        Text("Acceder")

                    }
                    Spacer(modifier = Modifier.height(25.dp))
                    Row(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            "¿Olvidaste tu usuario o contraseña?",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Box(modifier = Modifier.fillMaxSize()) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                        ) {

                            Image(
                                painter = painterResource(id = R.drawable.facelock_icon),
                                contentDescription = "Jetpack",
                                modifier = Modifier
                                    .size(50.dp)
                                    .align(Alignment.CenterHorizontally)
                            )
                            Spacer(modifier = Modifier.height(25.dp))

                            Row(
                                modifier = Modifier
                                    .align(Alignment.CenterHorizontally)
                            ) {
                                Text(
                                    "Accender con rostro o huella",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(25.dp))

                            }
                        }
                        if (showSheet) {
                            Dialog(onDismissRequest = { showSheet = false }) {
                                ErrorPopup(
                                    onRecoverAccess = {
                                        scope.launch {
                                            bottomSheetState.hide()
                                            showSheet = false
                                        }

                                    },
                                    onDoLater = {

                                        showSheet = false
                                    }
                                )
                            }
                        }
//                        if (showSheet) {
//                            ModalBottomSheet(
//                                onDismissRequest = {
//                                    showSheet = false
//                                },
//                                sheetState = bottomSheetState
//                            ) {
//                                Box(
//                                    modifier = Modifier
//                                        .fillMaxWidth()
//                                        .padding(24.dp),
//                                    contentAlignment = Alignment.Center
//                                ) {
//                                    Text(text = "Count:", style = MaterialTheme.typography.titleMedium)
//                                }
//                            }
//                        }
                    }

                }

            }
        }
    }

}

@Composable
fun ErrorPopup(
    onRecoverAccess: () -> Unit,
    onDoLater: () -> Unit,
    modifier: Modifier = Modifier
) {
    val orangeColor = Color(0xFFF28C00)
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
        ) {
            Surface(
                modifier = modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .widthIn(max = 400.dp),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AccountCircle,
                        contentDescription = "User Icon",
                        tint = orangeColor,
                        modifier = Modifier.size(36.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Has excedido el número máximo de intentos",
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Para continuar sin inconvenientes, restablece tus credenciales.",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = onRecoverAccess,
                        colors = ButtonDefaults.buttonColors(containerColor = orangeColor),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(text = "Recuperar accesos", color = Color.White)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = onDoLater,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(text = "Lo haré luego", color = MaterialTheme.colorScheme.primary)
                    }
                }

            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewRegistrationScreen() {
    val navController = rememberNavController()

    val fakeViewModel = object : UserViewModel() {
        init {
            name.value = "Rohit Rajguru"
            password.value = "Pass@123"
            nameError.value = null
            passwordError.value = null
        }

        fun validateAndSave(): Boolean {
            return true
        }
    }

    RegistrationScreen(navController = navController, viewModel = fakeViewModel)
}
