package com.example.data.menu

import com.example.data.model.AppLanguage
import com.example.data.model.MenuAddon
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem

object BprMenuRepository {
    val allItems: List<MenuItem> = bprMenuPart1 + bprMenuPart2
    val allAddons: List<MenuAddon> = bprOfficialAddons

    fun findById(id: String): MenuItem? = allItems.find { it.id == id }

    fun filterItems(
        category: MenuCategory,
        query: String,
        language: AppLanguage,
        spicyOnly: Boolean = false
    ): List<MenuItem> {
        val cleanQuery = query.trim().lowercase()
        return allItems.filter { item ->
            val matchesCategory = category == MenuCategory.ALL || item.category == category
            val matchesSpice = !spicyOnly || item.spiceLevel >= 3
            val matchesQuery = cleanQuery.isEmpty() ||
                item.name.en.lowercase().contains(cleanQuery) ||
                item.name.ur.contains(cleanQuery) ||
                item.shortDescription.en.lowercase().contains(cleanQuery) ||
                item.shortDescription.ur.contains(cleanQuery) ||
                item.category.title.en.lowercase().contains(cleanQuery) ||
                item.category.title.ur.contains(cleanQuery) ||
                item.history.originRegion.en.lowercase().contains(cleanQuery) ||
                item.history.originRegion.ur.contains(cleanQuery)
            matchesCategory && matchesSpice && matchesQuery
        }
    }

    val popularItems: List<MenuItem> = allItems.filter { it.isPopular }
}
