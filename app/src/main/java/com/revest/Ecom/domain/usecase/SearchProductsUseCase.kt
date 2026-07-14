package com.revest.Ecom.domain.usecase

import com.revest.Ecom.domain.model.Product
import com.revest.Ecom.domain.repository.ProductRepository
import javax.inject.Inject


class SearchProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    
    suspend operator fun invoke(query: String): Result<List<Product>> {
        return repository.searchProducts(query)
    }
}
