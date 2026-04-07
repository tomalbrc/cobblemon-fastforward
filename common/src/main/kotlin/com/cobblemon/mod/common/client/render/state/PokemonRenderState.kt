/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.state

import com.cobblemon.mod.common.api.entity.PokemonSideDelegate
import com.cobblemon.mod.common.entity.PlatformType
import com.cobblemon.mod.common.entity.pokemon.PokemonEntity
import com.cobblemon.mod.common.pokemon.Pokemon
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState

class PokemonRenderState() : LivingEntityRenderState(), PosableEntityRenderState {
    lateinit var pokemon: Pokemon
    lateinit var platform: PlatformType

    lateinit var entity: PokemonEntity
    lateinit var delegate: PokemonSideDelegate
    var partialTicks = 0f

    override fun entity(): PokemonEntity = entity
    override fun delegate(): PokemonSideDelegate = delegate
    override fun partialTicks(): Float = partialTicks
}