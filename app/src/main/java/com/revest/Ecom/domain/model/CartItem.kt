package com.revest.Ecom.domain.model

/**
 * Domain model representing an item in the shopping cart.
 */
data class CartItem(
    val product: Product,
    val quantity: Int
)
