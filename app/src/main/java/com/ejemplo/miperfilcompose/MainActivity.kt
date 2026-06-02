package com.ejemplo.miperfilcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                PantallaPerfilApp()
            }
        }
    }
}

@Composable
fun PantallaPerfilApp() {
    // Surface: contenedor principal de toda la UI
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(32.dp))

            // --- TARJETA PRINCIPAL ---
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                shadowElevation = 4.dp
            ) {
                // Column: organiza verticalmente el título y subtítulo
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Título
                    Text(
                        text = "Mi Perfil",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A2E)
                    )

                    Text(
                        text = "Jetpack Compose Básico",
                        fontSize = 14.sp,
                        color = Color(0xFF9E9E9E)
                    )

                    // Spacer: espacio vertical
                    Spacer(modifier = Modifier.height(20.dp))

                    // Box: contenedor que centra el avatar
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE8EAF6)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = "Avatar",
                            tint = Color(0xFF5C6BC0),
                            modifier = Modifier.size(60.dp)
                        )
                    }

                    // Spacer: espacio vertical
                    Spacer(modifier = Modifier.height(20.dp))

                    // Column: organiza la información verticalmente
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                Color(0xFFE0E0E0),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CampoInfo(etiqueta = "Nombre:", valor = "ANDRES PORTILLO")
                        Divider(color = Color(0xFFEEEEEE))
                        CampoInfo(etiqueta = "Correo:", valor = "PR196@GMAIL.COM")
                        Divider(color = Color(0xFFEEEEEE))
                        CampoInfo(etiqueta = "Curso:", valor = "Desarrollo Android")
                        Divider(color = Color(0xFFEEEEEE))
                        CampoInfo(etiqueta = "Estado:", valor = "Activo")
                    }

                    // Spacer: espacio vertical
                    Spacer(modifier = Modifier.height(20.dp))

                    // Row: organiza los botones horizontalmente
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Botón Editar
                        Button(
                            onClick = { },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF7B68EE)
                            )
                        ) {
                            Text(text = "Editar", fontWeight = FontWeight.SemiBold)
                        }

                        // Spacer: espacio horizontal entre botones
                        // (manejado por spacedBy en el Row)

                        // Botón Guardar
                        Button(
                            onClick = { },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF4CAF50)
                            )
                        ) {
                            Text(text = "Guardar", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            // Spacer: espacio vertical
            Spacer(modifier = Modifier.height(16.dp))

            // Box: caja inferior con texto centrado
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE8EAF6), RoundedCornerShape(12.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = Color(0xFF5C6BC0),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Práctica de layouts en Compose",
                        color = Color(0xFF5C6BC0),
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun CampoInfo(etiqueta: String, valor: String) {
    Column {
        Text(
            text = etiqueta,
            fontSize = 12.sp,
            color = Color(0xFF9E9E9E)
        )
        Text(
            text = valor,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1A1A2E)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantallaPerfil() {
    MaterialTheme {
        PantallaPerfilApp()
    }
}
