package com.revest.Ecom.data.model

import com.revest.Ecom.domain.model.Category
import com.revest.Ecom.domain.model.Product
import com.revest.Ecom.domain.model.Review


fun ProductDto.toDomain(): Product = Product(
    id = id ?: 0,
    title = title ?: "",
    description = description ?: "",
    price = price ?: 0.0,
    discountPercentage = discountPercentage ?: 0.0,
    rating = rating ?: 0.0,
    stock = stock ?: 0,
    brand = brand ?: "",
    category = category ?: "",
    thumbnail = thumbnail ?: "",
    images = images ?: emptyList(),
    tags = tags ?: emptyList(),
    sku = sku ?: "",
    weight = weight ?: 0,
    warrantyInformation = warrantyInformation ?: "",
    shippingInformation = shippingInformation ?: "",
    availabilityStatus = availabilityStatus ?: "",
    returnPolicy = returnPolicy ?: "",
    minimumOrderQuantity = minimumOrderQuantity ?: 1,
    reviews = reviews?.map { it.toDomain() } ?: emptyList()
)


fun ReviewDto.toDomain(): Review = Review(
    rating = rating ?: 0,
    comment = comment ?: "",
    date = date ?: "",
    reviewerName = reviewerName ?: "",
    reviewerEmail = reviewerEmail ?: ""
)


fun CategoryDto.toDomain(): Category = Category(
    slug = slug ?: "",
    name = name ?: "",
    url = url ?: ""
)

fun Product.toDto(): ProductDto = ProductDto(
    id = if (id == 0) null else id,
    title = title,
    description = description,
    price = price,
    discountPercentage = discountPercentage,
    rating = rating,
    stock = stock,
    brand = brand,
    category = category,
    thumbnail = thumbnail,
    images = images,
    tags = tags,
    sku = sku,
    weight = weight,
    warrantyInformation = warrantyInformation,
    shippingInformation = shippingInformation,
    availabilityStatus = availabilityStatus,
    returnPolicy = returnPolicy,
    minimumOrderQuantity = minimumOrderQuantity
)
