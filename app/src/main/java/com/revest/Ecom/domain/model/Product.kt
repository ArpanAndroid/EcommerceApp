package com.revest.Ecom.domain.model

/**
 * Full domain model for a Product — mirrors all fields returned by the DummyJSON API.
 */
data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    val stock: Int,
    val brand: String,
    val category: String,
    val thumbnail: String,
    val images: List<String>,
    val tags: List<String>,
    val sku: String,
    val weight: Int,
    val warrantyInformation: String,
    val shippingInformation: String,
    val availabilityStatus: String,
    val returnPolicy: String,
    val minimumOrderQuantity: Int,
    val reviews: List<Review>
) {
    /** Computed discounted price */
    val discountedPrice: Double
        get() = price * (1.0 - discountPercentage / 100.0)
}

data class Review(
    val rating: Int,
    val comment: String,
    val date: String,
    val reviewerName: String,
    val reviewerEmail: String
)
