package com.example.cofndr.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.cofndr.data.model.*
import com.example.cofndr.data.repository.CoFndrRepository
import com.example.cofndr.ui.components.CoFndrTopHeader
import com.example.cofndr.ui.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExploreScreen(
    rolActual: RolUsuario,
    onToggleRol: () -> Unit,
    onNuevoMatch: (PerfilSwipeUI) -> Unit,
    onIrAChat: () -> Unit
) {
    val tarjetas = remember(rolActual) { CoFndrRepository.obtenerTarjetasSwipe(rolActual) }
    var indiceActual by remember { mutableIntStateOf(0) }
    var matchEmergente by remember { mutableStateOf<PerfilSwipeUI?>(null) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(rolActual) {
        indiceActual = 0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CoFndrBackground)
    ) {
        CoFndrTopHeader(
            titulo = if (rolActual == RolUsuario.PROYECTO) "Explorar Talento" else "Explorar Proyectos",
            subtitulo = "Desliza en segundos · Cero spam",
            rolActual = rolActual,
            onToggleRol = onToggleRol
        )

        if (indiceActual < tarjetas.size) {
            val perfil = tarjetas[indiceActual]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CoFndrCardWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                border = BorderStroke(1.dp, CoFndrBorder)
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Cabecera degradada de la tarjeta
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                brush = Brush.horizontalGradient(
                                    listOf(CoFndrBlue, CoFndrPurple)
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color.White.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = perfil.etiquetaSuperior,
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color.White
                                ) {
                                    Text(
                                        text = "⚡ ${perfil.afinidad}% afín",
                                        color = CoFndrDark,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = perfil.nombre,
                                color = Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = perfil.subtitulo,
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = 14.sp
                            )
                        }
                    }

                    // Cuerpo de la tarjeta
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = perfil.bio,
                            fontSize = 15.sp,
                            color = CoFndrDark,
                            lineHeight = 22.sp
                        )

                        // Caja de disponibilidad y ubicación
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = CoFndrBackground,
                            border = BorderStroke(1.dp, CoFndrBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = CoFndrGreenBg,
                                        modifier = Modifier.size(34.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Default.Schedule,
                                                contentDescription = null,
                                                tint = CoFndrGreenText,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = "DISPONIBILIDAD",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = CoFndrGrayText
                                        )
                                        Text(
                                            text = perfil.disponibilidad,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = CoFndrDark
                                        )
                                    }
                                }

                                Text(
                                    text = "📍 ${perfil.ubicacion}",
                                    fontSize = 11.sp,
                                    color = CoFndrGrayText
                                )
                            }
                        }

                        // Stack principal compatible
                        Column {
                            Text(
                                text = "STACK PRINCIPAL COMPATIBLE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = CoFndrGrayText
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                perfil.stack.forEach { tech ->
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = Color(0xFFEEF2FF),
                                        border = BorderStroke(1.dp, Color(0xFFC7D2FE))
                                    ) {
                                        Text(
                                            text = "✓ $tech",
                                            color = CoFndrBlue,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Botonera inferior Pass / Info / Like
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = {
                        scope.launch {
                            CoFndrRepository.registrarSwipeEnSupabase(
                                Swipe(
                                    emisorId = CoFndrRepository.usuarioActualId,
                                    entidadDestinoId = perfil.id,
                                    tipoDestino = if (perfil.esProyecto) RolUsuario.PROYECTO else RolUsuario.TECNICO,
                                    accion = TipoAccionSwipe.PASS
                                )
                            )
                        }
                        indiceActual++
                    },
                    shape = CircleShape,
                    color = Color.White,
                    shadowElevation = 4.dp,
                    border = BorderStroke(1.dp, CoFndrBorder),
                    modifier = Modifier.size(60.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Descartar",
                            tint = CoFndrGrayText,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(24.dp))

                Surface(
                    onClick = {
                        scope.launch {
                            CoFndrRepository.registrarSwipeEnSupabase(
                                Swipe(
                                    emisorId = CoFndrRepository.usuarioActualId,
                                    entidadDestinoId = perfil.id,
                                    tipoDestino = if (perfil.esProyecto) RolUsuario.PROYECTO else RolUsuario.TECNICO,
                                    accion = TipoAccionSwipe.LIKE
                                )
                            )
                        }
                        onNuevoMatch(perfil)
                        matchEmergente = perfil
                        indiceActual++
                    },
                    shape = CircleShape,
                    color = CoFndrPurple,
                    shadowElevation = 6.dp,
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Conectar",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }
        } else {
            // Estado sin más perfiles
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "¡Has revisado todos los perfiles!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = CoFndrDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Cambia de modo arriba o vuelve a explorar el tablón.",
                        fontSize = 14.sp,
                        color = CoFndrGrayText,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { indiceActual = 0 },
                        colors = ButtonDefaults.buttonColors(containerColor = CoFndrBlue)
                    ) {
                        Text("Recargar tarjetas")
                    }
                }
            }
        }
    }

    // Pantalla emergente "¡Hay Match!" (Mockup diapositiva 12)
    matchEmergente?.let { matched ->
        Dialog(onDismissRequest = { matchEmergente = null }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(CoFndrPurple, RoundedCornerShape(18.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(34.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = CoFndrGreenBg
                    ) {
                        Text(
                            text = "${matched.afinidad}% de afinidad técnica",
                            color = CoFndrGreenText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "¡Hay Match!",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Black,
                        color = CoFndrDark
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Ambas partes tenéis interés mutuo con ${matched.nombre}. El chat privado sin spam ya está listo.",
                        fontSize = 14.sp,
                        color = CoFndrGrayText,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            matchEmergente = null
                            onIrAChat()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CoFndrPurple)
                    ) {
                        Text("Abrir Chat Privado", fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    TextButton(
                        onClick = { matchEmergente = null },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Seguir explorando", color = CoFndrGrayText)
                    }
                }
            }
        }
    }
}