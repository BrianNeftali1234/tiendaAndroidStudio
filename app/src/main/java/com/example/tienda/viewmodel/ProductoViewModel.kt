package com.example.tienda.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tienda.model.Producto
import com.example.tienda.network.ApiService
import com.example.tienda.network.RetrofitClient
import kotlinx.coroutines.launch

class ProductoViewModel : ViewModel() {

    private val apiService: ApiService = RetrofitClient.instance.create(ApiService::class.java)

    private val _productos = MutableLiveData<List<Producto>>()
    val productos: LiveData<List<Producto>> get() = _productos

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> get() = _error

    fun obtenerProductos() {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val response = apiService.getProductos()
                if (response.isSuccessful) {
                    _productos.value = response.body()
                    _error.value = ""
                } else {
                    _error.value = "Error: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = "Error de conexión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}