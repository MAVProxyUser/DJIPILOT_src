package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

public abstract class GlideDrawable extends Drawable implements Animatable {
    public static final int byQ;
    public static final int byR;

    public abstract void ec(int arg1);

    public abstract boolean isAnimated();
}

