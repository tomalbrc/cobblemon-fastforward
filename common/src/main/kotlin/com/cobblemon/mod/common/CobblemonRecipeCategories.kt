/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common

import com.cobblemon.mod.common.util.cobblemonResource
import net.minecraft.client.gui.screens.recipebook.SearchRecipeBookCategory
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.inventory.RecipeBookType
import net.minecraft.world.item.crafting.RecipeBookCategory

class CobblemonRecipeCategories {
    companion object {
        @JvmField
        val COOKING_POT_FOODS = register("cooking_pot_foods")
        @JvmField
        val COOKING_POT_MEDICINES = register("cooking_pot_medicines")
        @JvmField
        val COOKING_POT_COMPLEX_DISHES = register("cooking_pot_complex_dishes")
        @JvmField
        val COOKING_POT_MISC = register("cooking_pot_misc")

        private fun register(string: String): RecipeBookCategory {
            return Registry.register(
                BuiltInRegistries.RECIPE_BOOK_CATEGORY,
                cobblemonResource(string),
                RecipeBookCategory()
            )
        }

        fun register() = Unit
    }
}

// TODO: cleanup & neoforge Search enum
object CobblemonRecipeBookTypes {
    const val COOKING_POT_NAME = "COBBLEMON_COOKING_POT"
    val COOKING_POT: RecipeBookType = RecipeBookType.valueOf(COOKING_POT_NAME)

    val COOKING_POT_SEARCH = SearchRecipeBookCategory.valueOf("COBBLEMON_COOKING_POT_SEARCH");
}