package com.example.cofndr.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cofndr.data.model.RolUsuario
import com.example.cofndr.data.repository.CoFndrRepository
import com.example.cofndr.ui.components.CoFndrTopHeader
import com.example.cofndr.ui.theme.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    rolActual: RolUsuario,
    onToggleRol: () -> Unit
) {
    val habilidadesActivas = remember {
        mutableStateListOf("Kotlin", "Spring Boot", "React", "Node.js", "Docker", "PostgreSQL")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CoFndrBackground)
    ) {
        CoFndrTopHeader(
            titulo = "Mi Perfil Dual",
            subtitulo = "IES El Caminàs · Proyecto 2º DAM",
            rolActual = rolActual,
            onToggleRol = onToggleRol
        )

        // Tarjeta de identidad y cambio de rol
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, CoFndrBorder),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(CoFndrPurple, RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "DAM",
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Aarón García & Julio Peris",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = CoFndrDark
                        )
                        Text(
                            text = "2º DAM · IES El Caminàs (Castellón)",
                            fontSize = 12.sp,
                            color = CoFndrGrayText
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Modo de Perfil Dual",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = CoFndrDark
                    )

                    Button(
                        onClick = onToggleRol,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CoFndrDark)
                    ) {
                        Text(
                            text = if (rolActual == RolUsuario.TECNICO)
                                "Cambiar a Modo Proyecto"
                            else
                                "Cambiar a Modo Técnico",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tarjeta de Habilidades Técnicas (Tabla usuario_habilidad)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, CoFndrBorder),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Mis Habilidades Técnicas",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = CoFndrDark
                    )
                    Text(
                        text = "${habilidadesActivas.size} activas",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = CoFndrPurple
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "El Tablón en Vivo solo te notifica ofertas que coinciden con estas etiquetas:",
                    fontSize = 12.sp,
                    color = CoFndrGrayText
                )

                Spacer(modifier = Modifier.height(14.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CoFndrRepository.habilidadesDisponibles.forEach { skill ->
                        val activa = habilidadesActivas.contains(skill)
                        Surface(
                            onClick = {
                                if (activa) habilidadesActivas.remove(skill)
                                else habilidadesActivas.add(skill)
                            },
                            shape = RoundedCornerShape(10.dp),
                            color = if (activa) CoFndrPurple else CoFndrChipBg
                        ) {
                            Text(
                                text = skill,
                                color = if (activa) Color.White else CoFndrGrayText,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}