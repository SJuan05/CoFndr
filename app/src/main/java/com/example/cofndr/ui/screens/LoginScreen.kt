package com.example.cofndr.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cofndr.data.model.RolUsuario
import com.example.cofndr.ui.theme.*

@Composable
fun LoginScreen(onLoginSuccess: (RolUsuario) -> Unit) {
    var email by remember { mutableStateOf("aaron.julio@iescaminas.es") }
    var password by remember { mutableStateOf("12345678") }
    var rolSeleccionado by remember { mutableStateOf(RolUsuario.PROYECTO) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CoFndrBackground)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(68.dp)
                .background(
                    brush = Brush.linearGradient(listOf(CoFndrBlue, CoFndrPurple)),
                    shape = RoundedCornerShape(18.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Bolt,
                contentDescription = "Logo CoFndr",
                tint = Color.White,
                modifier = Modifier.size(38.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "CoFndr",
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            color = CoFndrDark
        )
        Text(
            text = "El matchmaking ágil para el ecosistema tech",
            fontSize = 14.sp,
            color = CoFndrGrayText
        )

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "¿Cómo quieres entrar hoy?",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = CoFndrGrayText,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilterChip(
                selected = rolSeleccionado == RolUsuario.PROYECTO,
                onClick = { rolSeleccionado = RolUsuario.PROYECTO },
                label = { Text("Busco Socio (Proyecto)") },
                modifier = Modifier.weight(1f)
            )
            FilterChip(
                selected = rolSeleccionado == RolUsuario.TECNICO,
                onClick = { rolSeleccionado = RolUsuario.TECNICO },
                label = { Text("Soy Técnico") },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { onLoginSuccess(rolSeleccionado) },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CoFndrBlue)
        ) {
            Text(
                text = "Entrar a CoFndr",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
