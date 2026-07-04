package com.example.model

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    val shopId: String,
    val shopName: String,
    val rating: Double,
    val isVerified: Boolean,
    val imageUrl: String,
    val category: String
)

data class Worker(
    val id: String,
    val businessName: String,
    val category: String,
    val rating: Double,
    val experienceYears: Int,
    val startingPrice: Double,
    val isVerified: Boolean,
    val imageUrl: String,
    val about: String,
    val services: List<String>,
    val gallery: List<String>,
    val phone: String,
    val whatsapp: String
)

data class Place(
    val id: String,
    val name: String,
    val category: String,
    val rating: Double,
    val location: String,
    val description: String,
    val address: String,
    val openingHours: String,
    val imageUrl: String,
    val gallery: List<String>,
    val phone: String,
    val whatsapp: String,
    val mapCoordinates: String // e.g. "9.0820,11.1667"
)

data class Shop(
    val id: String,
    val name: String,
    val logoUrl: String,
    val coverUrl: String,
    val isVerified: Boolean,
    val productCount: Int,
    val location: String,
    val description: String,
    val phone: String,
    val whatsapp: String
)

data class Category(
    val id: String,
    val name: String,
    val type: String // "product", "worker", "place"
)
