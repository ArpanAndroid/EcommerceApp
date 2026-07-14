package com.revest.Ecom.domain.usecase

import com.revest.Ecom.domain.model.Product
import com.revest.Ecom.domain.repository.ProductRepository
import javax.inject.Inject


class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    
    suspend operator fun invoke(): Result<List<Product>> {
        return repository.getProducts()
    }
}
