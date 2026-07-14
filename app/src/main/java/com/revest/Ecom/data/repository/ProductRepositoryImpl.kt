package com.revest.Ecom.data.repository

import com.revest.Ecom.data.data_sources.local.ProductLocalCache
import com.revest.Ecom.data.data_sources.remote.ApiClient
import com.revest.Ecom.data.model.CategoryDto
import com.revest.Ecom.data.model.ProductDto
import com.revest.Ecom.data.model.ProductResponseDto
import com.revest.Ecom.data.model.toDomain
import com.revest.Ecom.data.model.toDto
import com.revest.Ecom.domain.model.Category
import com.revest.Ecom.domain.model.Product
import com.revest.Ecom.domain.repository.ProductRepository
import javax.inject.Inject


class ProductRepositoryImpl @Inject constructor(
    private val apiClient: ApiClient,
    private val cache: ProductLocalCache
) : ProductRepository {

    private val baseUrl = "https://dummyjson.com/products"

    override suspend fun getProducts(): Result<List<Product>> {
        return try {
            val response: ProductResponseDto = apiClient.get(baseUrl)
            val products = response.products?.map { it.toDomain() } ?: emptyList()
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductById(id: Int): Result<Product> {
        // Return from cache if available
        cache.getProduct(id)?.let { return Result.success(it) }

        return try {
            val dto: ProductDto = apiClient.get("$baseUrl/$id")
            val product = dto.toDomain()
            cache.saveProduct(product)
            Result.success(product)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun searchProducts(query: String): Result<List<Product>> {
        return try {
            val url = if (query.isBlank()) baseUrl else "$baseUrl/search?q=$query"
            val response: ProductResponseDto = apiClient.get(url)
            val products = response.products?.map { it.toDomain() } ?: emptyList()
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductsPaged(
        limit: Int,
        skip: Int,
        selectFields: List<String>
    ): Result<List<Product>> {
        // Return cached page if no special select filters are applied
        if (selectFields.isEmpty()) {
            cache.getPage(skip)?.let { return Result.success(it) }
        }

        return try {
            var url = "$baseUrl?limit=$limit&skip=$skip"
            if (selectFields.isNotEmpty()) {
                url += "&select=${selectFields.joinToString(",")}"
            }
            val response: ProductResponseDto = apiClient.get(url)
            val products = response.products?.map { it.toDomain() } ?: emptyList()

            // Cache the page for later (only non-selective queries)
            if (selectFields.isEmpty()) {
                cache.savePage(skip, products)
                // Also cache individual product details
                products.forEach { cache.saveProduct(it) }
            }

            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductsSorted(sortBy: String, order: String): Result<List<Product>> {
        return try {
            val response: ProductResponseDto =
                apiClient.get("$baseUrl?sortBy=$sortBy&order=$order&limit=0")
            val products = response.products?.map { it.toDomain() } ?: emptyList()
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCategories(): Result<List<Category>> {
        cache.getCategories()?.let { return Result.success(it) }

        return try {
            val response: List<CategoryDto> = apiClient.get("$baseUrl/categories")
            val categories = response.map { it.toDomain() }
            cache.saveCategories(categories)
            Result.success(categories)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCategoryList(): Result<List<String>> {
        cache.getCategoryList()?.let { return Result.success(it) }

        return try {
            val response: List<String> = apiClient.get("$baseUrl/category-list")
            cache.saveCategoryList(response)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductsByCategory(category: String): Result<List<Product>> {
        cache.getProductsByCategory(category)?.let { return Result.success(it) }

        return try {
            val response: ProductResponseDto = apiClient.get("$baseUrl/category/$category")
            val products = response.products?.map { it.toDomain() } ?: emptyList()
            cache.saveProductsByCategory(category, products)
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addProduct(product: Product): Result<Product> {
        return try {
            val dto = product.toDto()
            val response: ProductDto = apiClient.post("$baseUrl/add", dto)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateProduct(id: Int, product: Product): Result<Product> {
        return try {
            val dto = product.toDto()
            val response: ProductDto = apiClient.put("$baseUrl/$id", dto)
            val updated = response.toDomain()
            cache.saveProduct(updated)   // Update cache with new data
            Result.success(updated)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteProduct(id: Int): Result<Product> {
        return try {
            val response: ProductDto = apiClient.delete("$baseUrl/$id")
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
