package com.airbnb.lottie.value;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;

public class LottieValueCallback {
    private final LottieFrameInfo bgt;
    private BaseKeyframeAnimation bkP;
    protected Object value;

    public LottieValueCallback() {
    }

    public LottieValueCallback(Object object0) {
        this.bgt = new LottieFrameInfo();
        this.value = null;
        this.value = object0;
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseKeyframeAnimation baseKeyframeAnimation0) {
    }

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, Object object0, Object object1, float f2, float f3, float f4) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieFrameInfo lottieFrameInfo0) {
    }

    public final void setValue(Object object0) {
        this.value = object0;
        BaseKeyframeAnimation baseKeyframeAnimation0 = this.bkP;
        if(baseKeyframeAnimation0 != null) {
            baseKeyframeAnimation0.up();
        }
    }
}

