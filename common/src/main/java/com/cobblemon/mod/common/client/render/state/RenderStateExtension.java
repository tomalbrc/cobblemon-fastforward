/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.state;

import org.jetbrains.annotations.Nullable;

public interface RenderStateExtension {
    default <T> void setStateValue(RenderStateKey<T> key, T value) {
        throw new AssertionError("Oh no");
    }

    default <T> @Nullable T getStateValue(RenderStateKey<T> key) {
        throw new AssertionError("Oh no");
    }
}