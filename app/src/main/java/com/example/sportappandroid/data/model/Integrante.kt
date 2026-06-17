package com.example.sportappandroid.data.model

data class Integrante(
    val ID: String,
    val SecretPass: String,
    val NombreCompleto: String,
    val Fotografia: String,
    val FechaNacimiento: String,
    val AuditoriaID: Int,
    val Activo: Boolean,
    val roles: List<String>?,
    val CreatedAt: String,
    val UpdatedAt: String,
    val DeletedAt: String?
)