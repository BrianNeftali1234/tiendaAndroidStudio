package com.example.tienda.network

import com.example.tienda.model.Producto
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProductos(): Response<List<Producto>>
}