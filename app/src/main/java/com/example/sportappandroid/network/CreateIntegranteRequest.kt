package com.example.sportappandroid.data.network

data class CreateIntegranteRequest(
    val id_integrante_liga: String,
    val secret_pass: String,
    val nombre_completo: String,
    val fotografia: String,
    val fecha_nacimiento: String,
    val auditoria_id: Int,
    val activo: Boolean,
    val roles: List<String>
)