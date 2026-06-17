package com.example.sportappandroid.data.network

import com.example.sportappandroid.data.model.Integrante
import com.example.sportappandroid.data.model.IntegrantesResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("integrantes/paginated")
    suspend fun getIntegrantes(
        @Query("page") page: Int,
        @Query("page_size") pageSize: Int
    ): IntegrantesResponse

    @GET("integrantes/{id}")
    suspend fun getIntegrante(
        @Path("id") id: String
    ): Integrante

    @POST("integrantes")
    suspend fun createIntegrante(
        @Body integrante: CreateIntegranteRequest
    ): Integrante

    @PUT("integrantes/{id}")
    suspend fun updateIntegrante(
        @Path("id") id: String,
        @Body integrante: CreateIntegranteRequest
    ): Integrante

    @DELETE("integrantes/{id}")
    suspend fun deleteIntegrante(
        @Path("id") id: String
    )
}