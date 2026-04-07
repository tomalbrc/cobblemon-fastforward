/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.state;

import net.minecraft.world.entity.Entity
import java.util.UUID

object RenderStateKeys {
    val IS_PASSENGER: RenderStateKey<Boolean> = RenderStateKey()

    // FIXME: remove entity refs but with what
    val VEHICLE: RenderStateKey<Entity> = RenderStateKey()
    val ENTITY: RenderStateKey<Entity> = RenderStateKey()

    val UUID: RenderStateKey<UUID> = RenderStateKey()

    val PARTIAL_TICKS: RenderStateKey<Float> = RenderStateKey()


    val X_OLD: RenderStateKey<Double> = RenderStateKey()
    val Y_OLD: RenderStateKey<Double> = RenderStateKey()
    val Z_OLD: RenderStateKey<Double> = RenderStateKey()

}