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

object PonigiriItemColorProvider : ItemTintSource {
    val CODEC: MapCodec<PonigiriItemColorProvider> = MapCodec.unit(PonigiriItemColorProvider)
    val layer = 0

    private const val PONIGIRI_INDEX = 0

    override fun calculate(stack: ItemStack, clientLevel: ClientLevel?, livingEntity: LivingEntity?): Int {
        if (layer == 1 || layer == 2) return -1

        val colorComponent = stack.get(CobblemonItemComponents.FOOD_COLOUR) ?: return -1

        if (layer == PONIGIRI_INDEX) {
            val colorMix = getColourMixFromColors(colorComponent.getColoursAsARGB())
            if (colorMix != null) return colorMix
        }

        return -1
    }

    override fun type(): MapCodec<out ItemTintSource> {
        return CODEC;
    }
}