/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.color

import com.cobblemon.mod.common.CobblemonItemComponents
import com.cobblemon.mod.common.api.cooking.getColourMixFromColors
import com.mojang.serialization.MapCodec
import net.minecraft.client.color.item.ItemTintSource
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.item.ItemStack

object PokeSnackItemColorProvider : ItemTintSource {
    val CODEC: MapCodec<PokeSnackItemColorProvider> = MapCodec.unit(PokeSnackItemColorProvider)
    val layer = 0

    private const val BASE_LAYER_INDEX = 0

    override fun calculate(stack: ItemStack, clientLevel: ClientLevel?, livingEntity: LivingEntity?): Int {
        val colorComponent = stack.get(CobblemonItemComponents.FOOD_COLOUR) ?: return -1

        if (layer == BASE_LAYER_INDEX) {
            val colorMix = getColourMixFromColors(colorComponent.getColoursAsARGB())
            if (colorMix != null) return colorMix
        }

        return -1
    }

    override fun type(): MapCodec<out ItemTintSource> {
        return CODEC;
    }
}
