package com.example.cofndr.ui.navigation


import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.cofndr.data.model.Match
import com.example.cofndr.data.model.RolUsuario
import com.example.cofndr.data.repository.CoFndrRepository
import com.example.cofndr.ui.screens.*
import com.example.cofndr.ui.theme.CoFndrDark

enum class TabDestino(val titulo: String, val icono: ImageVector) {
    EXPLORAR("Explorar", Icons.Default.LocalFireDepartment),
    EN_VIVO("En Vivo", Icons.Default.Bolt),
    CHATS("Chats", Icons.Default.ChatBubbleOutline),
    PERFIL("Perfil", Icons.Default.PersonOutline)
}

@Composable
fun CoFndrApp() {
    var autenticado by remember { mutableStateOf(false) }
    var rolActual by remember { mutableStateOf(RolUsuario.PROYECTO) }
    var tabActual by remember { mutableStateOf(TabDestino.EXPLORAR) }

    val listaMatches = remember {
        mutableStateListOf<Match>().apply {
            addAll(CoFndrRepository.obtenerMatchesIniciales())
        }
    }

    if (!autenticado) {
        LoginScreen(
            onLoginSuccess = { rolElegido ->
                rolActual = rolElegido
                autenticado = true
            }
        )
    } else {
        val toggleRol = {
            rolActual = if (rolActual == RolUsuario.PROYECTO) {
                RolUsuario.TECNICO
            } else {
                RolUsuario.PROYECTO
            }
        }

        Scaffold(
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    TabDestino.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = tabActual == tab,
                            onClick = { tabActual = tab },
                            icon = { Icon(tab.icono, contentDescription = tab.titulo) },
                            label = { Text(tab.titulo) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = CoFndrDark,
                                selectedTextColor = CoFndrDark,
                                indicatorColor = Color(0xFFEEF2FF)
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            Surface(modifier = Modifier.padding(innerPadding)) {
                when (tabActual) {
                    TabDestino.EXPLORAR -> ExploreScreen(
                        rolActual = rolActual,
                        onToggleRol = toggleRol,
                        onNuevoMatch = { perfil ->
                            if (listaMatches.none { it.nombreContraparte.contains(perfil.nombre) }) {
                                listaMatches.add(
                                    0,
                                    Match(
                                        id = "match-${perfil.id}",
                                        proyectoId = perfil.id,
                                        tecnicoId = CoFndrRepository.usuarioActualId,
                                        nombreContraparte = perfil.nombre,
                                        proyectoTitulo = perfil.nombre,
                                        afinidad = perfil.afinidad,
                                        ultimoMensaje = "¡Nuevo match! Saluda para empezar."
                                    )
                                )
                            }
                        },
                        onIrAChat = { tabActual = TabDestino.CHATS }
                    )

                    TabDestino.EN_VIVO -> LiveBoardScreen(
                        rolActual = rolActual,
                        onToggleRol = toggleRol,
                        onConectarOferta = { oferta ->
                            if (listaMatches.none { it.proyectoTitulo == oferta.empresa }) {
                                listaMatches.add(
                                    0,
                                    Match(
                                        id = "match-${oferta.id}",
                                        proyectoId = oferta.id,
                                        tecnicoId = CoFndrRepository.usuarioActualId,
                                        nombreContraparte = "${oferta.empresa} · ${oferta.puesto}",
                                        proyectoTitulo = oferta.empresa,
                                        afinidad = oferta.afinidad,
                                        ultimoMensaje = "Conexión directa desde el Tablón en Vivo."
                                    )
                                )
                            }
                            tabActual = TabDestino.CHATS
                        }
                    )

                    TabDestino.CHATS -> ChatScreen(
                        rolActual = rolActual,
                        onToggleRol = toggleRol,
                        matches = listaMatches
                    )

                    TabDestino.PERFIL -> ProfileScreen(
                        rolActual = rolActual,
                        onToggleRol = toggleRol
                    )
                }
            }
        }
    }
}