/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common

import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.inventory.RecipeBookType
import net.minecraft.world.item.crafting.RecipeBookCategory

// TODO: 1.21.4
class CobblemonRecipeCategories {
    companion object {
        val COOKING_POT_SEARCH = register("cooking_pot_search")
        val COOKING_POT_FOODS = register("cooking_pot_foods")
        val COOKING_POT_MEDICINES = register("cooking_pot_medicines")
        val COOKING_POT_COMPLEX_DISHES = register("cooking_pot_complex_dishes")
        val COOKING_POT_MISC = register("cooking_pot_misc")

        private fun register(string: String): RecipeBookCategory {
            return Registry.register(
                BuiltInRegistries.RECIPE_BOOK_CATEGORY,
                ResourceLocation.fromNamespaceAndPath("cobblemon", string),
                RecipeBookCategory()
            )
        }

        val customAggregateCategories: Map<RecipeBookCategory, List<RecipeBookCategory>> = mapOf(
            COOKING_POT_SEARCH to listOf(
                COOKING_POT_FOODS, COOKING_POT_MISC, COOKING_POT_MEDICINES, COOKING_POT_COMPLEX_DISHES
            )
        )
    }

    var id: ResourceLocation

    constructor(id: ResourceLocation) {
        this.id = id
    }

    fun toVanillaCategory(): RecipeBookCategory {
        return BuiltInRegistries.RECIPE_BOOK_CATEGORY.getValue(this.id)!!
    }
}

// TODO: 1.21.4
object CobblemonRecipeBookTypes {
    const val COOKING_POT_NAME = "COBBLEMON_COOKING_POT"
    val COOKING_POT: RecipeBookType = RecipeBookType.valueOf(COOKING_POT_NAME)
}