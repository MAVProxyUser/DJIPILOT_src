package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;

final class zai extends Drawable.ConstantState {
    int mChangingConfigurations;
    int zanw;

    zai(zai zai0) {
        if(zai0 != null) {
            this.mChangingConfigurations = zai0.mChangingConfigurations;
            this.zanw = zai0.zanw;
        }
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public final int getChangingConfigurations() {
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public final Drawable newDrawable() {
    }
}

