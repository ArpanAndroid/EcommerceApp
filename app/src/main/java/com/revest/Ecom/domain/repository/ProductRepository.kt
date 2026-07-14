package com.revest.Ecom.domain.repository

import com.revest.Ecom.domain.model.Category
import com.revest.Ecom.domain.model.Product


interface ProductRepository {
    
    suspend fun getProducts(): Result<List<Product>>

    suspend fun getProductById(id: Int): Result<Product>

    suspend fun searchProducts(query: String): Result<List<Product>>

    suspend fun getProductsPaged(limit: Int, skip: Int, selectFields: List<String> = emptyList()): Result<List<Product>>

    suspend fun getProductsSorted(sortBy: String, order: String): Result<List<Product>>

    suspend fun getCategories(): Result<List<Category>>

    suspend fun getCategoryList(): Result<List<String>>

    suspend fun getProductsByCategory(category: String): Result<List<Product>>

    suspend fun addProduct(product: Product): Result<Product>

    suspend fun updateProduct(id: Int, product: Product): Result<Product>

    suspend fun deleteProduct(id: Int): Result<Product>
}
