package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;

final class WrappedDrawableState extends Drawable.ConstantState {
    Drawable.ConstantState SU;
    int mChangingConfigurations;
    PorterDuff.Mode mTintMode;
    ColorStateList vn;

    WrappedDrawableState(WrappedDrawableState wrappedDrawableState0) {
    }

    boolean canConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources0) {
    }
}

