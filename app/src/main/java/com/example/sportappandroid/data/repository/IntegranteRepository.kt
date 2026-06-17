
package com.example.sportappandroid.data.repository

import com.example.sportappandroid.data.network.CreateIntegranteRequest
import com.example.sportappandroid.data.network.RetrofitInstance

class IntegranteRepository {

    suspend fun getIntegrantes(
        page: Int,
        pageSize: Int
    ) =
        RetrofitInstance.api.getIntegrantes(
            page,
            pageSize
        )

    suspend fun getIntegrante(
        id: String
    ) =
        RetrofitInstance.api.getIntegrante(id)

    suspend fun createIntegrante(
        request: CreateIntegranteRequest
    ) =
        RetrofitInstance.api.createIntegrante(request)

    suspend fun updateIntegrante(
        id: String,
        request: CreateIntegranteRequest
    ) =
        RetrofitInstance.api.updateIntegrante(
            id,
            request
        )

    suspend fun deleteIntegrante(
        id: String
    ) =
        RetrofitInstance.api.deleteIntegrante(id)
}