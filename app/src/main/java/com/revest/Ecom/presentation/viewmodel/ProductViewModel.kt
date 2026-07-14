package com.revest.Ecom.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.revest.Ecom.domain.model.CartItem
import com.revest.Ecom.domain.model.Product
import com.revest.Ecom.domain.repository.ProductRepository
import com.revest.Ecom.domain.usecase.SearchProductsUseCase
import com.revest.Ecom.presentation.ProductDetailState
import com.revest.Ecom.presentation.ProductListState
import com.revest.Ecom.presentation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductRepository,
    private val searchProductsUseCase: SearchProductsUseCase
) : ViewModel() {

    private val _listState = MutableStateFlow(ProductListState())
    val listState: StateFlow<ProductListState> = _listState.asStateFlow()

    private val _detailState = MutableStateFlow(ProductDetailState())
    val detailState: StateFlow<ProductDetailState> = _detailState.asStateFlow()

    private val _currentScreen = MutableStateFlow<Screen>(Screen.ProductList)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _orderPlaced = MutableStateFlow(false)
    val orderPlaced: StateFlow<Boolean> = _orderPlaced.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadProducts()
        loadCategories()
    }

    fun loadProducts() {
        val limit = _listState.value.limit
        _listState.value = ProductListState(isLoading = true, limit = limit)
        viewModelScope.launch {
            val result = repository.getProductsPaged(limit = limit, skip = 0)
            result.onSuccess { products ->
                _listState.value = _listState.value.copy(
                    isLoading = false,
                    products = products,
                    skip = products.size,
                    hasMore = products.size >= limit
                )
            }
            result.onFailure { e ->
                _listState.value = _listState.value.copy(
                    isLoading = false,
                    errorMessage = e.localizedMessage ?: "Failed to load products"
                )
            }
        }
    }

    fun loadNextPage() {
        val s = _listState.value
        if (s.isLoading || s.isLoadMoreLoading || !s.hasMore) return

        _listState.value = s.copy(isLoadMoreLoading = true)
        viewModelScope.launch {
            val result = repository.getProductsPaged(limit = s.limit, skip = s.skip)
            result.onSuccess { newProducts ->
                _listState.value = s.copy(
                    isLoadMoreLoading = false,
                    products = s.products + newProducts,
                    skip = s.skip + newProducts.size,
                    hasMore = newProducts.size >= s.limit
                )
            }
            result.onFailure { e ->
                _listState.value = s.copy(
                    isLoadMoreLoading = false,
                    errorMessage = e.localizedMessage ?: "Failed to load more"
                )
            }
        }
    }


    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(500)
            if (query.isBlank()) {
                // Empty query — reset to paginated list
                _listState.value = _listState.value.copy(
                    selectedCategory = null,
                    sortBy = null
                )
                loadProducts()
            } else {
                performSearch(query)
            }
        }
    }

    private suspend fun performSearch(query: String) {
        _listState.value = _listState.value.copy(isLoading = true, errorMessage = null)
        val result = searchProductsUseCase(query)
        result.onSuccess { products ->
            _listState.value = _listState.value.copy(
                isLoading = false,
                products = products,
                hasMore = false  // search results are not paginated
            )
        }
        result.onFailure { e ->
            _listState.value = _listState.value.copy(
                isLoading = false,
                errorMessage = e.localizedMessage ?: "Search failed"
            )
        }
    }


    private fun loadCategories() {
        viewModelScope.launch {
            val result = repository.getCategories()
            result.onSuccess { cats ->
                _listState.value = _listState.value.copy(categories = cats)
            }
        }
    }

    fun filterByCategory(categorySlug: String?) {
        _listState.value = _listState.value.copy(
            selectedCategory = categorySlug,
            isLoading = true,
            errorMessage = null
        )
        viewModelScope.launch {
            if (categorySlug.isNullOrBlank()) {
                // No filter — reset to paginated default
                loadProducts()
            } else {
                val result = repository.getProductsByCategory(categorySlug)
                result.onSuccess { products ->
                    _listState.value = _listState.value.copy(
                        isLoading = false,
                        products = products,
                        hasMore = false  // category results are not paginated
                    )
                }
                result.onFailure { e ->
                    _listState.value = _listState.value.copy(
                        isLoading = false,
                        errorMessage = e.localizedMessage ?: "Failed to filter by category"
                    )
                }
            }
        }
    }


    fun sortProducts(sortBy: String, order: String) {
        _listState.value = _listState.value.copy(
            sortBy = sortBy,
            order = order,
            isLoading = true,
            errorMessage = null
        )
        viewModelScope.launch {
            val result = repository.getProductsSorted(sortBy, order)
            result.onSuccess { products ->
                _listState.value = _listState.value.copy(
                    isLoading = false,
                    products = products,
                    hasMore = false  // sorted results come as one flat list
                )
            }
            result.onFailure { e ->
                _listState.value = _listState.value.copy(
                    isLoading = false,
                    errorMessage = e.localizedMessage ?: "Sort failed"
                )
            }
        }
    }

    fun clearFilters() {
        _listState.value = _listState.value.copy(
            selectedCategory = null,
            sortBy = null,
            order = "asc"
        )
        _searchQuery.value = ""
        loadProducts()
    }

    fun loadProductDetail(productId: Int) {
        _detailState.value = ProductDetailState(isLoading = true)
        viewModelScope.launch {
            val result = repository.getProductById(productId)
            result.onSuccess { product ->
                _detailState.value = ProductDetailState(product = product)
            }
            result.onFailure { e ->
                _detailState.value = ProductDetailState(
                    errorMessage = e.localizedMessage ?: "Failed to load product details"
                )
            }
        }
    }


    fun addToCart(product: Product) {
        val current = _cartItems.value.toMutableList()
        val existing = current.indexOfFirst { it.product.id == product.id }
        if (existing >= 0) {
            current[existing] = current[existing].copy(quantity = current[existing].quantity + 1)
        } else {
            current.add(CartItem(product = product, quantity = 1))
        }
        _cartItems.value = current
    }

    fun updateCartQuantity(productId: Int, quantity: Int) {
        val current = _cartItems.value.toMutableList()
        val idx = current.indexOfFirst { it.product.id == productId }
        if (idx >= 0) {
            if (quantity <= 0) {
                current.removeAt(idx)
            } else {
                current[idx] = current[idx].copy(quantity = quantity)
            }
        }
        _cartItems.value = current
    }

    fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != productId }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }

    fun placeOrder() {
        clearCart()
        _orderPlaced.value = true
    }

    fun resetOrderState() {
        _orderPlaced.value = false
    }



    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
        if (screen is Screen.ProductDetail) {
            loadProductDetail(screen.productId)
        }
    }

    fun goBack() {
        _currentScreen.value = Screen.ProductList
        _detailState.value = ProductDetailState()
    }

    fun goToCart() {
        _currentScreen.value = Screen.Cart
    }

    fun goBackFromCart() {
        _currentScreen.value = Screen.ProductList
    }
}
