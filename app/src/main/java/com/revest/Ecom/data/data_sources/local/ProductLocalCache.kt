package com.revest.Ecom.data.data_sources.local

import com.revest.Ecom.domain.model.Category
import com.revest.Ecom.domain.model.Product
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class ProductLocalCache @Inject constructor() {

     private val pageCache = mutableMapOf<Int, List<Product>>()

      private val productCache = mutableMapOf<Int, Product>()

     private var categoriesCache: List<Category>? = null
    private var categoryListCache: List<String>? = null
    private val categoryProductsCache = mutableMapOf<String, List<Product>>()


    fun getPage(skip: Int): List<Product>? = pageCache[skip]

    fun savePage(skip: Int, products: List<Product>) {
        pageCache[skip] = products
    }


    fun getProduct(id: Int): Product? = productCache[id]

    fun saveProduct(product: Product) {
        productCache[product.id] = product
    }


    fun getCategories(): List<Category>? = categoriesCache

    fun saveCategories(categories: List<Category>) {
        categoriesCache = categories
    }

    fun getCategoryList(): List<String>? = categoryListCache

    fun saveCategoryList(list: List<String>) {
        categoryListCache = list
    }


    fun getProductsByCategory(slug: String): List<Product>? = categoryProductsCache[slug]

    fun saveProductsByCategory(slug: String, products: List<Product>) {
        categoryProductsCache[slug] = products
    }


    fun clearPageCache() {
        pageCache.clear()
    }

    fun clearAll() {
        pageCache.clear()
        productCache.clear()
        categoriesCache = null
        categoryListCache = null
        categoryProductsCache.clear()
    }
}
