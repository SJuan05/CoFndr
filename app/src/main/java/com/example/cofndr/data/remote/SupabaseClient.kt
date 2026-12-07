package com.example.cofndr.data.remote

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime

object SupabaseConfig {
    // Sustituir por las credenciales reales de vuestro panel de Supabase (Project Settings -> API)
    private const val SUPABASE_URL = "https://TU-PROYECTO.supabase.co"
    private const val SUPABASE_ANON_KEY = "TU-ANON-KEY-PUBLICA"

    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_ANON_KEY
    ) {
        install(Auth)
        install(Postgrest)
        install(Realtime)
    }
}
