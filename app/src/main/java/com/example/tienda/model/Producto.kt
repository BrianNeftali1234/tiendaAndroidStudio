package com.example.tienda.model

import com.google.gson.annotations.SerializedName

data class Producto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("price")
    val price: Double,

    @SerializedName("image")
    val image: String,

    @SerializedName("category")
    val category: String
)