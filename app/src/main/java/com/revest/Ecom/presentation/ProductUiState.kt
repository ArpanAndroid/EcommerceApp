package com.revest.Ecom.presentation

import com.revest.Ecom.domain.model.Category
import com.revest.Ecom.domain.model.Product


data class ProductListState(
    val isLoading: Boolean = false,
    val isLoadMoreLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val limit: Int = 20,
    val skip: Int = 0,
    val hasMore: Boolean = true,
    val errorMessage: String? = null,
    
    // Category list and selected filter
    val categories: List<Category> = emptyList(),
    val selectedCategory: String? = null,
    
    // Sorting configs
    val sortBy: String? = null,
    val order: String = "asc" // "asc" or "desc"
)


data class ProductDetailState(
    val isLoading: Boolean = false,
    val product: Product? = null,
    val errorMessage: String? = null
)

sealed class Screen {
    object ProductList : Screen()
    data class ProductDetail(val productId: Int) : Screen()
    object Cart : Screen()
}
