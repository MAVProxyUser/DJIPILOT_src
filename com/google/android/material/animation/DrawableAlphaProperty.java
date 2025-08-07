package com.google.android.material.animation;

import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.Property;
import java.util.WeakHashMap;

public class DrawableAlphaProperty extends Property {
    public static final Property DRAWABLE_ALPHA_COMPAT;
    private final WeakHashMap alphaCache;

    static {
    }

    public Integer get(Drawable drawable0) {
        if(Build.VERSION.SDK_INT >= 19) {
            return drawable0.getAlpha();
        }
        return this.alphaCache.containsKey(drawable0) ? ((Integer)this.alphaCache.get(drawable0)) : ((int)0xFF);
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
    }

    public void set(Drawable drawable0, Integer integer0) {
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((Drawable)object0), ((Integer)object1));
    }
}

