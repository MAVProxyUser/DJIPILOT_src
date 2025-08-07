package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;

abstract class LookupTableInterpolator implements Interpolator {
    private final float[] apX;
    private final float apY;

    protected LookupTableInterpolator(float[] arr_f) {
    }

    @Override  // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
    }
}

