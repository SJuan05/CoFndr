package com.example.cofndr.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cofndr.data.model.RolUsuario
import com.example.cofndr.ui.theme.*

@Composable
fun CoFndrTopHeader(
    titulo: String,
    subtitulo: String,
    rolActual: RolUsuario,
    onToggleRol: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = titulo,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = CoFndrDark
            )
            Text(
                text = subtitulo,
                fontSize = 13.sp,
                color = CoFndrGrayText
            )
        }

        Surface(
            onClick = onToggleRol,
            shape = RoundedCornerShape(50),
            color = if (rolActual == RolUsuario.PROYECTO) CoFndrGreenBg else Color(0xFFEEF2FF),
            border = BorderStroke(
                1.dp,
                if (rolActual == RolUsuario.PROYECTO) Color(0xFF86EFAC) else Color(0xFFC7D2FE)
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = if (rolActual == RolUsuario.PROYECTO) Icons.Default.RocketLaunch else Icons.Default.Code,
                    contentDescription = null,
                    tint = if (rolActual == RolUsuario.PROYECTO) CoFndrGreenText else CoFndrBlue,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = if (rolActual == RolUsuario.PROYECTO) "Busco Socio" else "Soy Técnico",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (rolActual == RolUsuario.PROYECTO) CoFndrGreenText else CoFndrBlue
                )
            }
        }
    }
}

@Composable
fun StackTagChip(texto: String, destacado: Boolean = false) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (destacado) CoFndrBlue else CoFndrChipBg
    ) {
        Text(
            text = texto,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (destacado) Color.White else CoFndrDark,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}
