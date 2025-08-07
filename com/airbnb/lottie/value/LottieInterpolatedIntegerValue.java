package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.MiscUtils;

public class LottieInterpolatedIntegerValue extends LottieInterpolatedValue {
    public LottieInterpolatedIntegerValue(Integer integer0, Integer integer1) {
    }

    public LottieInterpolatedIntegerValue(Integer integer0, Integer integer1, Interpolator interpolator0) {
    }

    Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1, float f) {
        return MiscUtils.lerp(integer0.intValue(), integer1.intValue(), f);
    }

    @Override  // com.airbnb.lottie.value.LottieInterpolatedValue
    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, float f) {
    }
}

