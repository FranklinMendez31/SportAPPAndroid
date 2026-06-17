package com.example.sportappandroid.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sportappandroid.data.model.Integrante
import com.example.sportappandroid.data.repository.IntegranteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.sportappandroid.data.network.CreateIntegranteRequest

class IntegranteViewModel : ViewModel() {

    private val repository = IntegranteRepository()

    private val _integrantes =
        MutableStateFlow<List<Integrante>>(emptyList())

    val integrantes: StateFlow<List<Integrante>>
        get() = _integrantes

    private val _loading =
        MutableStateFlow(false)

    val loading: StateFlow<Boolean>
        get() = _loading

    var currentPage = 1
    var totalPages = 1

    fun loadIntegrantes() {

        viewModelScope.launch {

            _loading.value = true

            try {

                val response =
                    repository.getIntegrantes(
                        currentPage,
                        5
                    )

                _integrantes.value =
                    response.data

                totalPages =
                    response.total_pages

            } catch (e: Exception) {

                e.printStackTrace()

            } finally {

                _loading.value = false
            }
        }
    }

    fun nextPage() {

        if (currentPage < totalPages) {

            currentPage++

            loadIntegrantes()
        }
    }

    fun previousPage() {

        if (currentPage > 1) {

            currentPage--

            loadIntegrantes()
        }
    }
    fun createIntegrante(
        idLiga: String,
        secretPass: String,
        nombre: String,
        fechaNacimiento: String,
        activo: Boolean,
        roles: List<String>
    ) {

        viewModelScope.launch {

            try {

                repository.createIntegrante(
                    CreateIntegranteRequest(
                        id_integrante_liga = idLiga,
                        secret_pass = secretPass,
                        nombre_completo = nombre,
                        fotografia = "",
                        fecha_nacimiento = fechaNacimiento,
                        auditoria_id = 1,
                        activo = activo,
                        roles = roles
                    )
                )

                loadIntegrantes()

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
}