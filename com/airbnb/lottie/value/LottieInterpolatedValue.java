package com.airbnb.lottie.value;

import android.view.animation.Interpolator;

abstract class LottieInterpolatedValue extends LottieValueCallback {
    private final Object bkA;
    private final Object bkB;
    private final Interpolator bkC;

    LottieInterpolatedValue(Object object0, Object object1) {
    }

    LottieInterpolatedValue(Object object0, Object object1, Interpolator interpolator0) {
    }

    @Override  // com.airbnb.lottie.value.LottieValueCallback
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieFrameInfo lottieFrameInfo0) {
    }

    abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2, float arg3);
}

