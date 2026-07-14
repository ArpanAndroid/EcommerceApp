package com.revest.Ecom.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ProductResponseDto(
    @SerialName("products") val products: List<ProductDto>? = emptyList(),
    @SerialName("total") val total: Int? = 0,
    @SerialName("skip") val skip: Int? = 0,
    @SerialName("limit") val limit: Int? = 0
)


@Serializable
data class ProductDto(
    @SerialName("id") val id: Int? = null,
    @SerialName("title") val title: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("category") val category: String? = null,
    @SerialName("price") val price: Double? = null,
    @SerialName("discountPercentage") val discountPercentage: Double? = null,
    @SerialName("rating") val rating: Double? = null,
    @SerialName("stock") val stock: Int? = null,
    @SerialName("tags") val tags: List<String>? = emptyList(),
    @SerialName("brand") val brand: String? = null,
    @SerialName("sku") val sku: String? = null,
    @SerialName("weight") val weight: Int? = null,
    @SerialName("dimensions") val dimensions: DimensionsDto? = null,
    @SerialName("warrantyInformation") val warrantyInformation: String? = null,
    @SerialName("shippingInformation") val shippingInformation: String? = null,
    @SerialName("availabilityStatus") val availabilityStatus: String? = null,
    @SerialName("reviews") val reviews: List<ReviewDto>? = emptyList(),
    @SerialName("returnPolicy") val returnPolicy: String? = null,
    @SerialName("minimumOrderQuantity") val minimumOrderQuantity: Int? = null,
    @SerialName("meta") val meta: MetaDto? = null,
    @SerialName("thumbnail") val thumbnail: String? = null,
    @SerialName("images") val images: List<String>? = emptyList()
)

@Serializable
data class DimensionsDto(
    @SerialName("width") val width: Double? = null,
    @SerialName("height") val height: Double? = null,
    @SerialName("depth") val depth: Double? = null
)

@Serializable
data class ReviewDto(
    @SerialName("rating") val rating: Int? = null,
    @SerialName("comment") val comment: String? = null,
    @SerialName("date") val date: String? = null,
    @SerialName("reviewerName") val reviewerName: String? = null,
    @SerialName("reviewerEmail") val reviewerEmail: String? = null
)

@Serializable
data class MetaDto(
    @SerialName("createdAt") val createdAt: String? = null,
    @SerialName("updatedAt") val updatedAt: String? = null,
    @SerialName("barcode") val barcode: String? = null,
    @SerialName("qrCode") val qrCode: String? = null
)


@Serializable
data class CategoryDto(
    @SerialName("slug") val slug: String? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("url") val url: String? = null
)
