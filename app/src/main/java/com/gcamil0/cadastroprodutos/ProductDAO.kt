package com.gcamil0.cadastroprodutos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ProductDao {
    @Insert
    fun insert(product: Product)

    @Query("SELECT * FROM products")
    fun getAll(): List<Product>
}
