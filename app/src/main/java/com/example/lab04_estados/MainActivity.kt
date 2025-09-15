package com.example.lab04_estados

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab04_estados.ui.theme.Lab04_EstadosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab04_EstadosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Navegación principal entre las dos actividades
                    MainNavigationScreen()
                }
            }
        }
    }
}

// Pantalla principal con navegación entre actividades
@Composable
fun MainNavigationScreen() {
    var pantallaActual by rememberSaveable { mutableStateOf("menu") }

    when (pantallaActual) {
        "menu" -> MenuPrincipal(
            onNavigateToRegistro = { pantallaActual = "registro" },
            onNavigateToContador = { pantallaActual = "contador" }
        )
        "registro" -> RegistroYPreferenciasScreen(
            onBackClick = { pantallaActual = "menu" }
        )
        "contador" -> ContadorScreen(
            onBackClick = { pantallaActual = "menu" }
        )
    }
}

// Menú principal para seleccionar actividad
@Composable
fun MenuPrincipal(
    onNavigateToRegistro: () -> Unit,
    onNavigateToContador: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Laboratorio 04",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Estados en Android",
            fontSize = 20.sp,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        Button(
            onClick = onNavigateToRegistro,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(bottom = 16.dp)
        ) {
            Text("Actividad 01: Registro & Preferencias", fontSize = 16.sp)
        }

        Button(
            onClick = onNavigateToContador,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        ) {
            Text("Actividad 02: Contadores", fontSize = 16.sp)
        }
    }
}

// ACTIVIDAD 01: Registro & Preferencias
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroYPreferenciasScreen(
    onBackClick: (() -> Unit)? = null // Parámetro opcional para navegación
) {
    // Estados con rememberSaveable para persistir tras rotación
    var nombre by rememberSaveable { mutableStateOf("") }
    var apellido by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var mostrarResultado by rememberSaveable { mutableStateOf(false) }
    var mensajeError by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Botón de regreso (si está disponible)
        onBackClick?.let {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = it,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("← Volver al Menú")
                }
            }
        }

        Text(
            text = "Actividad 01: Registro & Preferencias",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Componente reutilizable para campos de texto
        LabelAndField(
            label = "Nombre:",
            value = nombre,
            onValueChange = { nombre = it },
            placeholder = "Ingresa tu nombre"
        )

        LabelAndField(
            label = "Apellido:",
            value = apellido,
            onValueChange = { apellido = it },
            placeholder = "Ingresa tu apellido"
        )

        LabelAndField(
            label = "Email:",
            value = email,
            onValueChange = { email = it },
            placeholder = "ejemplo@correo.com",
            keyboardType = KeyboardType.Email
        )

        LabelAndField(
            label = "Password:",
            value = password,
            onValueChange = { password = it },
            placeholder = "Ingresa tu contraseña",
            isPassword = true
        )

        LabelAndField(
            label = "Confirmar Password:",
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            placeholder = "Confirma tu contraseña",
            isPassword = true
        )

        // Botón de registro
        Button(
            onClick = {
                val validacion = validarCampos(nombre, apellido, email, password, confirmPassword)
                if (validacion.isEmpty()) {
                    mostrarResultado = true
                    mensajeError = ""
                } else {
                    mostrarResultado = false
                    mensajeError = validacion
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Registrar")
        }

        // Mostrar error si existe
        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = Color.Red,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Panel de resultado - Orden correcto de modifiers: Layout → Dibujo → Interacción
        if (mostrarResultado) {
            Column(
                modifier = Modifier
                    .fillMaxWidth() // Layout
                    .background(Color(0xFFF0F8FF)) // Dibujo - background
                    .border(2.dp, Color(0xFF4CAF50)) // Dibujo - border
                    .padding(16.dp) // Padding al final para espacio interno
            ) {
                Text(
                    text = "RESULTADO",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text("Nombre: $nombre")
                Text("Apellido: $apellido")
                Text("Email: $email")
                Text("Registro exitoso ✅")
            }
        }
    }
}

// ACTIVIDAD 02: Contador con remember vs rememberSaveable + Botón de bloqueo
@Composable
fun ContadorScreen(
    onBackClick: (() -> Unit)? = null // Parámetro opcional para navegación
) {
    // Contador con remember - NO persiste tras rotación
    var contadorRemember by remember { mutableStateOf(0) }

    // Contador con rememberSaveable - SÍ persiste tras rotación
    var contadorSaveable by rememberSaveable { mutableStateOf(0) }

    // Estado de bloqueo con rememberSaveable
    var bloqueado by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Botón de regreso (si está disponible)
        onBackClick?.let {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = it,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    Text("← Volver al Menú")
                }
            }
        }

        Text(
            text = "Actividad 02: Contador remember vs rememberSaveable",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Contador con remember
        Text(
            text = "Contador remember: $contadorRemember",
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Button(
                onClick = { contadorRemember++ },
                enabled = !bloqueado
            ) {
                Text("+ Remember")
            }

            Button(
                onClick = { contadorRemember-- },
                enabled = !bloqueado
            ) {
                Text("- Remember")
            }
        }

        // Contador con rememberSaveable
        Text(
            text = "Contador rememberSaveable: $contadorSaveable",
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            Button(
                onClick = { contadorSaveable++ },
                enabled = !bloqueado
            ) {
                Text("+ Saveable")
            }

            Button(
                onClick = { contadorSaveable-- },
                enabled = !bloqueado
            ) {
                Text("- Saveable")
            }
        }

        // Botón de bloqueo
        Button(
            onClick = { bloqueado = !bloqueado },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (bloqueado) Color.Red else Color.Green
            ),
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(if (bloqueado) "🔒 Desbloquear" else "🔓 Bloquear")
        }

        // Mensaje cuando está bloqueado
        if (bloqueado) {
            Text(
                text = "⚠️ Contadores bloqueados",
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(Color(0xFFFFEBEE))
                    .padding(12.dp)
                    .fillMaxWidth(),
                fontSize = 16.sp
            )
        }

        // Instrucciones
        Text(
            text = "💡 Rota la pantalla para ver la diferencia entre remember y rememberSaveable",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 24.dp)
        )
    }
}

// Componente reutilizable para Label y Field
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabelAndField(
    label: String, // Parámetro obligatorio
    value: String, // Parámetro obligatorio
    onValueChange: (String) -> Unit, // Parámetro obligatorio
    placeholder: String = "", // Parámetro opcional
    keyboardType: KeyboardType = KeyboardType.Text, // Parámetro opcional
    isPassword: Boolean = false // Parámetro opcional
) {
    Column {
        Text(
            text = label,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            visualTransformation = if (isPassword) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None
        )
    }
}

// Función de validación
fun validarCampos(nombre: String, apellido: String, email: String, password: String, confirmPassword: String): String {
    return when {
        nombre.isBlank() -> "El nombre es obligatorio"
        apellido.isBlank() -> "El apellido es obligatorio"
        email.isBlank() -> "El email es obligatorio"
        !email.contains("@") -> "Email inválido"
        password.isBlank() -> "La contraseña es obligatoria"
        password.length < 6 -> "La contraseña debe tener al menos 6 caracteres"
        password != confirmPassword -> "Las contraseñas no coinciden"
        else -> ""
    }
}

@Preview(showBackground = true)
@Composable
fun MenuPreview() {
    Lab04_EstadosTheme {
        MenuPrincipal(
            onNavigateToRegistro = {},
            onNavigateToContador = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroPreview() {
    Lab04_EstadosTheme {
        RegistroYPreferenciasScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorPreview() {
    Lab04_EstadosTheme {
        ContadorScreen()
    }
}