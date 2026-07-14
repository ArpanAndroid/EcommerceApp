package com.revest.Ecom.domain.repository

import com.revest.Ecom.domain.model.Category
import com.revest.Ecom.domain.model.Product


interface ProductRepository {
    
    // 1. Get all products
    suspend fun getProducts(): Result<List<Product>>

    // 2. Get single product by id
    suspend fun getProductById(id: Int): Result<Product>

    // 3. Search products
    suspend fun searchProducts(query: String): Result<List<Product>>

    // 4. Limit/Skip/Select fields
    suspend fun getProductsPaged(limit: Int, skip: Int, selectFields: List<String> = emptyList()): Result<List<Product>>

    // 5. Sort products
    suspend fun getProductsSorted(sortBy: String, order: String): Result<List<Product>>

    // 6. Get categories with details (slug, name, url)
    suspend fun getCategories(): Result<List<Category>>

    // 7. Get category list (flat list of strings)
    suspend fun getCategoryList(): Result<List<String>>

    // 8. Get products belonging to a category
    suspend fun getProductsByCategory(category: String): Result<List<Product>>

    // 9. Add a product (POST)
    suspend fun addProduct(product: Product): Result<Product>

    // 10. Update a product (PUT)
    suspend fun updateProduct(id: Int, product: Product): Result<Product>

    // 11. Delete a product (DELETE)
    suspend fun deleteProduct(id: Int): Result<Product>
}
