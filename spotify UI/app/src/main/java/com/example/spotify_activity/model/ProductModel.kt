package com.example.spotify_activity.model

data class ProductModel(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val price: Int = 0,
    val image: String = ""
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "name" to name,
            "description" to description,
            "price" to price,
            "image" to image
        )
    }
}
