package com.example.cofndr.data.repository

import com.example.cofndr.data.model.*
import com.example.cofndr.data.remote.SupabaseConfig
import io.github.jan.supabase.postgrest.from
import java.util.UUID

object CoFndrRepository {

    val usuarioActualId = "user-aaron-julio-01"

    val habilidadesDisponibles = listOf(
        "Kotlin", "Spring Boot", "React", "Node.js",
        "Docker", "PostgreSQL", "Flutter", "TypeScript", "Python"
    )

    // Tarjetas para el tablón de Swipe (basadas en vuestros mockups)
    fun obtenerTarjetasSwipe(rolActual: RolUsuario): List<PerfilSwipeUI> {
        return if (rolActual == RolUsuario.PROYECTO) {
            listOf(
                PerfilSwipeUI(
                    id = "tech-01",
                    nombre = "Aarón García Juan",
                    subtitulo = "Full-Stack & Android Dev",
                    etiquetaSuperior = "2º DAM · IES El Caminàs",
                    afinidad = 99,
                    bio = "“Arquitecturas limpias en Kotlin y microservicios listos para escalar.”",
                    disponibilidad = "Disponible · 25h/sem o Full",
                    ubicacion = "Castellón de la Plana",
                    stack = listOf("Kotlin", "Spring Boot", "React"),
                    esProyecto = false
                ),
                PerfilSwipeUI(
                    id = "tech-02",
                    nombre = "Elena Vallés",
                    subtitulo = "AI & Backend Architect",
                    etiquetaSuperior = "Senior · Ex-Startup",
                    afinidad = 98,
                    bio = "“Especialista en modelos de recomendación en tiempo real y bases de datos PostgreSQL.”",
                    disponibilidad = "Disponible · Socio Técnico",
                    ubicacion = "València (Remoto)",
                    stack = listOf("Python", "PostgreSQL", "Docker"),
                    esProyecto = false
                ),
                PerfilSwipeUI(
                    id = "tech-03",
                    nombre = "Marc Orts",
                    subtitulo = "Cloud & IoT Engineer",
                    etiquetaSuperior = "Full-Stack Dev",
                    afinidad = 94,
                    bio = "“Desarrollo de plataformas escalables con Node.js y despliegue automatizado.”",
                    disponibilidad = "Disponible · 20h/sem",
                    ubicacion = "Castellón de la Plana",
                    stack = listOf("Node.js", "React", "Docker"),
                    esProyecto = false
                )
            )
        } else {
            listOf(
                PerfilSwipeUI(
                    id = "proj-01",
                    nombre = "FinFlow AI",
                    subtitulo = "Lead Android & Backend Co-Founder",
                    etiquetaSuperior = "Fase MVP · Ronda Pre-Seed",
                    afinidad = 98,
                    bio = "“Automatización financiera para pymes mediante IA. Buscamos socio técnico para liderar la app.”",
                    disponibilidad = "12% Equity + 2.1k€/mes",
                    ubicacion = "València / Híbrido",
                    stack = listOf("Kotlin", "Spring Boot", "PostgreSQL"),
                    esProyecto = true
                ),
                PerfilSwipeUI(
                    id = "proj-02",
                    nombre = "GreenGrid IoT",
                    subtitulo = "Full-Stack & Cloud Co-Founder",
                    etiquetaSuperior = "En Mercado · Tracción inicial",
                    afinidad = 94,
                    bio = "“Monitorización energética inteligente para comunidades solares.”",
                    disponibilidad = "8% Equity + 2.4k€/mes",
                    ubicacion = "Castellón de la Plana",
                    stack = listOf("React", "Node.js", "Docker"),
                    esProyecto = true
                )
            )
        }
    }

    // Ofertas iniciales del Tablón en Vivo
    fun obtenerOfertasEnVivoIniciales(): List<OfertaEnVivoUI> = listOf(
        OfertaEnVivoUI(
            id = "live-01",
            empresa = "FinFlow AI",
            haceCuanto = "Hace 1 min",
            puesto = "Lead Android & Backend",
            afinidad = 98,
            stack = listOf("Kotlin", "Spring Boot", "PostgreSQL"),
            compensacion = "12% Equity + 2.1k€"
        ),
        OfertaEnVivoUI(
            id = "live-02",
            empresa = "GreenGrid IoT",
            haceCuanto = "Hace 6 min",
            puesto = "Full-Stack & Cloud Dev",
            afinidad = 94,
            stack = listOf("React", "Node.js", "Docker"),
            compensacion = "8% Equity + 2.4k€"
        ),
        OfertaEnVivoUI(
            id = "live-03",
            empresa = "PaySplit DeFi",
            haceCuanto = "Hace 18 min",
            puesto = "Mobile Kotlin Engineer",
            afinidad = 91,
            stack = listOf("Kotlin", "REST", "Docker"),
            compensacion = "15% Equity + 1.8k€"
        )
    )

    // Matches activos iniciales
    fun obtenerMatchesIniciales(): List<Match> = listOf(
        Match(
            id = "match-01",
            proyectoId = "proj-01",
            tecnicoId = usuarioActualId,
            nombreContraparte = "Elena Vallés · FinFlow AI",
            proyectoTitulo = "FinFlow AI",
            afinidad = 98,
            ultimoMensaje = "¡Genial! Te acabo de pasar el acceso al repositorio..."
        ),
        Match(
            id = "match-02",
            proyectoId = "proj-02",
            tecnicoId = usuarioActualId,
            nombreContraparte = "Marc Orts · GreenGrid IoT",
            proyectoTitulo = "GreenGrid IoT",
            afinidad = 94,
            ultimoMensaje = "¡Buenas Marc! Nos encanta el proyecto..."
        )
    )

    // Mensajes iniciales para el chat de Elena Vallés
    fun obtenerMensajesIniciales(matchId: String): List<Mensaje> = listOf(
        Mensaje(
            id = "msg-1",
            matchId = matchId,
            emisorId = "elena-01",
            contenido = "¡Hola! Qué alegría hacer match. Vuestro dominio de Kotlin es justo lo que necesitamos en FinFlow AI."
        ),
        Mensaje(
            id = "msg-2",
            matchId = matchId,
            emisorId = usuarioActualId,
            contenido = "¡Hola Elena! El proyecto tiene muy buena pinta, encaja perfecto con nuestro stack."
        ),
        Mensaje(
            id = "msg-3",
            matchId = matchId,
            emisorId = "elena-01",
            contenido = "¡Genial! Te acabo de pasar el acceso al repositorio y calendario por aquí. ¡Así da gusto, directo al grano!"
        )
    )

    // Método preparado para persistir el Swipe en la tabla 'swipes' de Supabase
    suspend fun registrarSwipeEnSupabase(swipe: Swipe) {
        try {
            SupabaseConfig.client.from("swipes").insert(swipe)
        } catch (_: Exception) {
            // En modo offline / demo local continúa sin bloquear la UI
        }
    }

    // Método preparado para enviar mensaje a la tabla 'mensajes' de Supabase
    suspend fun enviarMensajeSupabase(matchId: String, contenido: String): Mensaje {
        val nuevoMensaje = Mensaje(
            id = UUID.randomUUID().toString(),
            matchId = matchId,
            emisorId = usuarioActualId,
            contenido = contenido
        )
        try {
            SupabaseConfig.client.from("mensajes").insert(nuevoMensaje)
        } catch (_: Exception) {
            // Fallback local si aún no se han puesto las API Keys
        }
        return nuevoMensaje
    }
}
