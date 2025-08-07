package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class ColorKeyframeAnimation extends KeyframeAnimation {
    public ColorKeyframeAnimation(List list0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
        if(keyframe0.bkA != null && keyframe0.bkB != null) {
            int v = (int)(((Integer)keyframe0.bkA));
            int v1 = (int)(((Integer)keyframe0.bkB));
            if(this.bfJ != null) {
                LottieValueCallback lottieValueCallback0 = this.bfJ;
                float f1 = (float)keyframe0.bkD;
                float f2 = this.uJ();
                float f3 = this.getProgress();
                Integer integer0 = (Integer)lottieValueCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyframe0.bcJ, f1, Integer.valueOf(v), Integer.valueOf(v1), f, f2, f3);
                return integer0 == null ? GammaEvaluator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MiscUtils.clamp(f, 0.0f, 1.0f), v, v1) : ((int)integer0);
            }
            return GammaEvaluator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MiscUtils.clamp(f, 0.0f, 1.0f), v, v1);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyframe0, f);
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
    }

    public int getIntValue() {
    }
}

