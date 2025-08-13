package com.example.prepsutra.domain.model

/**
 * Represents a category or subject area in the app (e.g., History, Geography, etc.)
 */
data class Category(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String? = null,
    val questionCount: Int = 0,
    val isPremium: Boolean = false,
    val parentCategoryId: String? = null,
    val order: Int = 0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    // Helper property to get a display name with emoji if available
    val displayName: String
        get() = when (name.lowercase()) {
            "history" -> "\uD83D\uDCDA $name"
            "geography" -> "\uD83C\uDF0D $name"
            "polity" -> "\uD83D\uDDFD $name"
            "economy" -> "\uD83D\uDCB0 $name"
            "environment" -> "\uD83C\uDF0E $name"
            "science" -> "\uD83D\uDD2C $name"
            "technology" -> "\uD83D\uDDA5 $name"
            "current affairs" -> "\uD83D\uDCF0 $name"
            else -> name
        }
}
