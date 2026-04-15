package com.example.lab4mobile.data

import android.content.Context
import com.example.lab4mobile.R

object DataProvider {
    fun getPlaces(category: String, context: Context): List<Place> {
        val resources = context.resources
        val titles = resources.getStringArray(getTitlesArrayRes(category))
        val descriptions = resources.getStringArray(getDescriptionsArrayRes(category))
        val images = getImageResList(category)

        return titles.indices.map { index ->
            Place(
                id = index + 1,
                title = titles[index],
                description = descriptions[index],
                imageRes = images[index]
            )
        }
    }

    fun getPlace(category: String, placeId: Int, context: Context): Place? {
        return getPlaces(category, context).firstOrNull { it.id == placeId }
    }

    private fun getTitlesArrayRes(category: String): Int {
        return when (category) {
            "coffee" -> R.array.coffee_titles
            "parks" -> R.array.parks_titles
            "restaurants" -> R.array.restaurants_titles
            "malls" -> R.array.malls_titles
            "kids" -> R.array.kids_titles
            else -> R.array.attractions_titles
        }
    }

    private fun getDescriptionsArrayRes(category: String): Int {
        return when (category) {
            "coffee" -> R.array.coffee_descriptions
            "parks" -> R.array.parks_descriptions
            "restaurants" -> R.array.restaurants_descriptions
            "malls" -> R.array.malls_descriptions
            "kids" -> R.array.kids_descriptions
            else -> R.array.attractions_descriptions
        }
    }

    private fun getImageResList(category: String): List<Int> {
        return when (category) {
            "coffee" -> listOf(
                R.drawable.coffee_shop_1,
                R.drawable.coffee_shop_2,
                R.drawable.coffee_shop_1,
                R.drawable.coffee_roaster,
                R.drawable.coffee_shop_2
            )
            "parks" -> listOf(
                R.drawable.esplanadi_park,
                R.drawable.park_path_1,
                R.drawable.park_path_2,
                R.drawable.amusement_park_1,
                R.drawable.park_path_1
            )
            "restaurants" -> listOf(
                R.drawable.restaurant_1,
                R.drawable.restaurant_2,
                R.drawable.restaurant_2,
                R.drawable.restaurant_1,
                R.drawable.restaurant_2
            )
            "malls" -> listOf(
                R.drawable.mall_1,
                R.drawable.mall_2,
                R.drawable.mall_1,
                R.drawable.mall_2,
                R.drawable.mall_1
            )
            "kids" -> listOf(
                R.drawable.amusement_park_1,
                R.drawable.zoo_1,
                R.drawable.aquarium_1,
                R.drawable.science_museum_1,
                R.drawable.theatre_stage_1
            )
            else -> listOf(
                R.drawable.city_square_1,
                R.drawable.cathedral_1,
                R.drawable.sea_fortress_1,
                R.drawable.library_1,
                R.drawable.science_museum_1
            )
        }
    }
}
