package org.ies.magurevents

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ies.magurevents.ui.theme.MAguReventsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MAguReventsTheme {
                LoginScreen()
            }
        }
    }
}

@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPading ->
        Column(
            modifier = Modifier
                .padding(innerPading)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "Logo AGU",
                modifier = Modifier.size(150.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = " Correo electrónico",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp, 20.dp, 20.dp, 2.dp)
            )

            TextField(
                value = email,
                onValueChange = { newEmail -> email = newEmail },
                placeholder = { Text("ejemplo.tierno@gmail.com") },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Correo") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 2.dp, 20.dp, 20.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = " Contraseña",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp, 15.dp, 20.dp, 2.dp)
            )

            TextField(
                value = password,
                onValueChange = { newPassword -> password = newPassword },
                placeholder = { Text("••••••••") },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 2.dp, 20.dp, 20.dp)
            )

            Spacer(modifier = Modifier.height(7.dp))
            Row() {


                Button(
                    onClick = {

                    }
                ) { Text("Entrar") }

                Spacer(modifier = Modifier.width(15.dp))

                Button(
                    onClick = {
                        email = "";
                        password = "";
                    }
                ) { Text("Borrar") }

            }

            TextButton(
                onClick = {

                }
            ) { Text("¿No tienes cuenta? ¡Regístrate!") }

        }
    }

}

@Composable
fun RegisterScreen(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var surname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repitPassword by remember { mutableStateOf("") }


    Scaffold(modifier = Modifier.fillMaxSize()) { innerPading ->
        Column(
            modifier = Modifier
                .padding(innerPading)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "Logo AGU",
                modifier = Modifier.size(150.dp)
            )


            Text(
                text = "Nombre",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp, 2.dp, 20.dp, 1.dp)
            )

            TextField(
                value = name,
                onValueChange = { newName -> name = newName },
                placeholder = { Text("Agustín") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Nombre") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 2.dp, 20.dp, 18.dp)
            )


            Text(
                text = "Apellidos",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp, 2.dp, 20.dp, 1.dp)
            )

            TextField(
                value = surname,
                onValueChange = { newSurname -> surname = newSurname },
                placeholder = { Text("García Sánchez") },
                leadingIcon = { Icon(Icons.Default.Badge, contentDescription = "Apellidos") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 2.dp, 20.dp, 18.dp)
            )

            Text(
                text = "Correo",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp, 2.dp, 20.dp, 1.dp)
            )

            TextField(
                value = email,
                onValueChange = { newEmail -> email = newEmail },
                placeholder = { Text("ejemplo.tierno@gmail.com") },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 2.dp, 20.dp, 18.dp)
            )

            Text(
                text = "Contraseña",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp, 2.dp, 20.dp, 1.dp)
            )

            TextField(
                value = password,
                onValueChange = { newPassword -> password = newPassword },
                placeholder = { Text("••••••••") },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 2.dp, 20.dp, 18.dp)
            )

            Text(
                text = "Repite la contraseña",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp, 2.dp, 20.dp, 1.dp)
            )

            TextField(
                value = repitPassword,
                onValueChange = { newRepitPassword -> repitPassword = newRepitPassword },
                placeholder = { Text("••••••••") },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Contraseña2") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 2.dp, 20.dp, 18.dp)
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row() {

                    Button(
                        onClick = {

                        }
                    ) { Text("Registrarse") }

                    Spacer(modifier = Modifier.width(15.dp))

                    Button(
                        onClick = {
                            name = "";
                            surname = "";
                            email = "";
                            password = "";
                            repitPassword = "";
                        }
                    ) { Text("Borrar") }

                }

                TextButton(
                    onClick = {

                    }
                ) { Text("¿Ya tienes cuenta? Inicia sesión") }

            }

        }
    }

}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    MAguReventsTheme {
        LoginScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    MAguReventsTheme() {
        RegisterScreen()
    }
}