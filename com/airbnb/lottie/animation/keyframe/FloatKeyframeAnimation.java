package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class FloatKeyframeAnimation extends KeyframeAnimation {
    public FloatKeyframeAnimation(List list0) {
    }

    float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
        if(keyframe0.bkA != null && keyframe0.bkB != null) {
            if(this.bfJ != null) {
                LottieValueCallback lottieValueCallback0 = this.bfJ;
                float f1 = (float)keyframe0.bkD;
                Object object0 = keyframe0.bkB;
                float f2 = this.uJ();
                float f3 = this.getProgress();
                Float float0 = (Float)lottieValueCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyframe0.bcJ, f1, keyframe0.bkA, object0, f, f2, f3);
                return float0 == null ? MiscUtils.lerp(keyframe0.wT(), keyframe0.wU(), f) : ((float)float0);
            }
            return MiscUtils.lerp(keyframe0.wT(), keyframe0.wU(), f);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
    }

    public float getFloatValue() {
    }
}

