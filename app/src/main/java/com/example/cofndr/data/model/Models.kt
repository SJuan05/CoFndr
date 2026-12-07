package com.example.cofndr.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class RolUsuario {
    TECNICO, PROYECTO
}

enum class TipoAccionSwipe {
    LIKE, PASS
}

// 1. Tabla: usuarios
@Serializable
data class Usuario(
    val id: String,
    val nombre: String,
    val email: String,
    @SerialName("rol_actual") val rolActual: RolUsuario = RolUsuario.TECNICO,
    val ubicacion: String = "Castellón de la Plana",
    val disponible: Boolean = true,
    @SerialName("foto_perfil_url") val fotoPerfilUrl: String? = null,
    val bio: String = "",
    @SerialName("github_portfolio_url") val githubPortfolioUrl: String? = null
)

// 2. Tabla: proyectos
@Serializable
data class Proyecto(
    val id: String,
    @SerialName("creador_id") val creadorId: String,
    val titulo: String,
    val descripcion: String,
    @SerialName("equity_ofrecido") val equityOfrecido: String,
    val activo: Boolean = true,
    @SerialName("logo_url") val logoUrl: String? = null,
    @SerialName("fase_actual") val faseActual: String = "MVP",
    @SerialName("remuneracion_extra") val remuneracionExtra: Boolean = false
)

// 3. Tabla: habilidades
@Serializable
data class Habilidad(
    val id: String,
    val nombre: String
)

// 4. Tabla Intermedia N:M: usuario_habilidad
@Serializable
data class UsuarioHabilidad(
    @SerialName("usuario_id") val usuarioId: String,
    @SerialName("habilidad_id") val habilidadId: String,
    @SerialName("nivel_experiencia") val nivelExperiencia: String
)

// 5. Tabla Intermedia N:M: proyecto_habilidad
@Serializable
data class ProyectoHabilidad(
    @SerialName("proyecto_id") val proyectoId: String,
    @SerialName("habilidad_id") val habilidadId: String,
    @SerialName("es_obligatorio") val esObligatorio: Boolean = true
)

// 6. Tabla: swipes
@Serializable
data class Swipe(
    val id: String = "",
    @SerialName("emisor_id") val emisorId: String,
    @SerialName("entidad_destino_id") val entidadDestinoId: String,
    @SerialName("tipo_destino") val tipoDestino: RolUsuario,
    val accion: TipoAccionSwipe
)

// 7. Tabla: matches
@Serializable
data class Match(
    val id: String,
    @SerialName("proyecto_id") val proyectoId: String,
    @SerialName("tecnico_id") val tecnicoId: String,
    val nombreContraparte: String = "",
    val proyectoTitulo: String = "",
    val afinidad: Int = 98,
    val ultimoMensaje: String = ""
)

// 8. Tabla: mensajes
@Serializable
data class Mensaje(
    val id: String,
    @SerialName("match_id") val matchId: String,
    @SerialName("emisor_id") val emisorId: String,
    val contenido: String,
    val leido: Boolean = false
)

// Modelos enriquecidos para la interfaz (Tarjetas Swipe y Tablón en Vivo)
data class PerfilSwipeUI(
    val id: String,
    val nombre: String,
    val subtitulo: String,
    val etiquetaSuperior: String,
    val afinidad: Int,
    val bio: String,
    val disponibilidad: String,
    val ubicacion: String,
    val stack: List<String>,
    val esProyecto: Boolean
)

data class OfertaEnVivoUI(
    val id: String,
    val empresa: String,
    val haceCuanto: String,
    val puesto: String,
    val afinidad: Int,
    val stack: List<String>,
    val compensacion: String
)
