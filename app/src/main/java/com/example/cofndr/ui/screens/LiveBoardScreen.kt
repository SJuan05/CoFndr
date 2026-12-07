package com.example.cofndr.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cofndr.data.model.OfertaEnVivoUI
import com.example.cofndr.data.model.RolUsuario
import com.example.cofndr.data.repository.CoFndrRepository
import com.example.cofndr.ui.components.CoFndrTopHeader
import com.example.cofndr.ui.components.StackTagChip
import com.example.cofndr.ui.theme.*

@Composable
fun LiveBoardScreen(
    rolActual: RolUsuario,
    onToggleRol: () -> Unit,
    onConectarOferta: (OfertaEnVivoUI) -> Unit
) {
    val ofertas = remember {
        mutableStateListOf<OfertaEnVivoUI>().apply {
            addAll(CoFndrRepository.obtenerOfertasEnVivoIniciales())
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CoFndrBackground)
    ) {
        CoFndrTopHeader(
            titulo = "Tablón en Vivo",
            subtitulo = "Ofertas instantáneas para tu stack",
            rolActual = rolActual,
            onToggleRol = onToggleRol
        )

        Button(
            onClick = {
                ofertas.add(
                    0,
                    OfertaEnVivoUI(
                        id = "live-${ofertas.size + 1}",
                        empresa = "HealthPulse AI",
                        haceCuanto = "Ahora mismo",
                        puesto = "Android & Supabase Lead",
                        afinidad = 99,
                        stack = listOf("Kotlin", "Compose", "PostgreSQL"),
                        compensacion = "14% Equity + 2.3k€"
                    )
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(46.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CoFndrPurple)
        ) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Simular nueva oferta en vivo", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(ofertas) { oferta ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, CoFndrBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = oferta.empresa,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CoFndrDark
                                )
                                Text(
                                    text = " · ${oferta.haceCuanto}",
                                    fontSize = 12.sp,
                                    color = CoFndrGrayText
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(50),
                                color = CoFndrGreenBg
                            ) {
                                Text(
                                    text = "${oferta.afinidad}% afín",
                                    color = CoFndrGreenText,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = oferta.puesto,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = CoFndrPurple
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            oferta.stack.forEach { tech ->
                                StackTagChip(texto = tech)
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = oferta.compensacion,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = CoFndrDark
                            )

                            Button(
                                onClick = { onConectarOferta(oferta) },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(containerColor = CoFndrDark),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = "Conectar ya",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}