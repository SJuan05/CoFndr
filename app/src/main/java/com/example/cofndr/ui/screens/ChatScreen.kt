package com.example.cofndr.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cofndr.data.model.Match
import com.example.cofndr.data.model.Mensaje
import com.example.cofndr.data.model.RolUsuario
import com.example.cofndr.data.repository.CoFndrRepository
import com.example.cofndr.ui.components.CoFndrTopHeader
import com.example.cofndr.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(
    rolActual: RolUsuario,
    onToggleRol: () -> Unit,
    matches: List<Match>
) {
    var matchSeleccionado by remember { mutableStateOf<Match?>(null) }

    if (matchSeleccionado == null) {
        // Lista de Matches y Filtro Anti-Spam (Mockup diapositiva 13)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CoFndrBackground)
        ) {
            CoFndrTopHeader(
                titulo = "Mensajes Directos",
                subtitulo = "Desbloqueados solo por interés mutuo",
                rolActual = rolActual,
                onToggleRol = onToggleRol
            )

            // Banner verde Filtro Anti-Spam
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = CoFndrGreenBg,
                border = BorderStroke(1.dp, Color(0xFF86EFAC)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.VerifiedUser,
                        contentDescription = null,
                        tint = CoFndrGreenText,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Filtro Anti-Spam: Solo pueden escribirte las personas con las que has hecho match mutuo.",
                        fontSize = 12.sp,
                        color = CoFndrGreenText,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(matches) { item ->
                    Card(
                        onClick = { matchSeleccionado = item },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, CoFndrBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .background(CoFndrPurple, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item.proyectoTitulo.take(2).uppercase(),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = item.nombreContraparte,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = CoFndrDark
                                    )
                                    Text(
                                        text = "${item.afinidad}%",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = CoFndrGreenText
                                    )
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = item.ultimoMensaje.ifEmpty { "Canal privado desbloqueado" },
                                    fontSize = 12.sp,
                                    color = CoFndrGrayText,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    } else {
        // Sala de Chat Privado (Mockup diapositiva 12 derecha)
        val chatActivo = matchSeleccionado!!
        val mensajes = remember(chatActivo.id) {
            mutableStateListOf<Mensaje>().apply {
                addAll(CoFndrRepository.obtenerMensajesIniciales(chatActivo.id))
            }
        }
        var textoInput by remember { mutableStateOf("") }
        val scope = rememberCoroutineScope()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CoFndrBackground)
        ) {
            // Cabecera del chat
            Surface(color = Color.White, shadowElevation = 2.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { matchSeleccionado = null }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = chatActivo.nombreContraparte,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = CoFndrDark
                        )
                        Text(
                            text = "Match mutuo confirmado (${chatActivo.afinidad}%)",
                            fontSize = 12.sp,
                            color = CoFndrGreenText
                        )
                    }
                }
            }

            // Lista de mensajes
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(mensajes) { msg ->
                    val esMio = msg.emisorId == CoFndrRepository.usuarioActualId
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (esMio) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (esMio) CoFndrPurple else Color.White,
                            border = if (esMio) null else BorderStroke(1.dp, CoFndrBorder),
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Text(
                                text = msg.contenido,
                                color = if (esMio) Color.White else CoFndrDark,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }

            // Barra de envío
            Surface(color = Color.White, shadowElevation = 4.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = textoInput,
                        onValueChange = { textoInput = it },
                        placeholder = { Text("Escribe un mensaje directo...", fontSize = 13.sp) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(50),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (textoInput.isNotBlank()) {
                                val textoAEnviar = textoInput
                                textoInput = ""
                                scope.launch {
                                    val enviado = CoFndrRepository.enviarMensajeSupabase(
                                        chatActivo.id,
                                        textoAEnviar
                                    )
                                    mensajes.add(enviado)
                                }
                            }
                        },
                        modifier = Modifier
                            .size(48.dp)
                            .background(CoFndrPurple, RoundedCornerShape(50))
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Enviar",
                            tint = Color.White
                        )
                    }
                }
            }
        }
    }
}