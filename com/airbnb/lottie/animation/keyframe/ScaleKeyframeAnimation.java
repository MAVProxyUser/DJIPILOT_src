package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

public class ScaleKeyframeAnimation extends KeyframeAnimation {
    private final ScaleXY bgb;

    public ScaleKeyframeAnimation(List list0) {
        super(list0);
        this.bgb = new ScaleXY();
    }

    public ScaleXY Wwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
        if(keyframe0.bkA != null && keyframe0.bkB != null) {
            ScaleXY scaleXY0 = (ScaleXY)keyframe0.bkA;
            ScaleXY scaleXY1 = (ScaleXY)keyframe0.bkB;
            if(this.bfJ != null) {
                LottieValueCallback lottieValueCallback0 = this.bfJ;
                float f1 = (float)keyframe0.bkD;
                float f2 = this.uJ();
                float f3 = this.getProgress();
                ScaleXY scaleXY2 = (ScaleXY)lottieValueCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyframe0.bcJ, f1, scaleXY0, scaleXY1, f, f2, f3);
                if(scaleXY2 == null) {
                    this.bgb.set(MiscUtils.lerp(scaleXY0.getScaleX(), scaleXY1.getScaleX(), f), MiscUtils.lerp(scaleXY0.getScaleY(), scaleXY1.getScaleY(), f));
                    return this.bgb;
                }
                return scaleXY2;
            }
            this.bgb.set(MiscUtils.lerp(scaleXY0.getScaleX(), scaleXY1.getScaleX(), f), MiscUtils.lerp(scaleXY0.getScaleY(), scaleXY1.getScaleY(), f));
            return this.bgb;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override  // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(keyframe0, f);
    }
}

