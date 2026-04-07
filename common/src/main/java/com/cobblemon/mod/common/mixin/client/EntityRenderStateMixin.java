/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.mixin.client;

import com.cobblemon.mod.common.client.render.state.RenderStateKey;
import com.cobblemon.mod.common.client.render.state.RenderStateExtension;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.IdentityHashMap;
import java.util.Map;

@Mixin(EntityRenderState.class)
public class EntityRenderStateMixin implements RenderStateExtension {

    @Unique
    private final Map<RenderStateKey<?>, Object> cobblemon$data = new IdentityHashMap<>();

    @Override
    public <T> void setStateValue(RenderStateKey<T> key, T value) {
        if (value == null)
            return;

        cobblemon$data.put(key, value);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getStateValue(RenderStateKey<T> key) {
        var v = cobblemon$data.get(key);
        if (v == null)
            return null;

        return (T) v;
    }
}