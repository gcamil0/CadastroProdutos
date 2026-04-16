package com.gcamil0.cadastroprodutos

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val codigo: String,
    val preco: Double,
    val quantidade: Int,)