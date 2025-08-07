package com.autonavi.base.ae.gmap.glanimation;

import android.os.SystemClock;

public class AdglAnimation2V extends AbstractAdglAnimation {
    private double curValue1;
    private double curValue2;
    private AbstractAdglAnimationParam2V v2Param;

    public AdglAnimation2V(int v) {
        this.v2Param = null;
        this.reset();
        this.duration = v;
        this.curValue1 = 0.0;
        this.curValue2 = 0.0;
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimation
    public void doAnimation(Object object0) {
        if(this.isOver) {
            return;
        }
        this.offsetTime = SystemClock.uptimeMillis() - this.startTime;
        float f = ((float)this.offsetTime) / ((float)this.duration);
        if((f > 1.0f)) {
            this.isOver = true;
            f = 1.0f;
        }
        else if((f < 0.0f)) {
            this.isOver = true;
            return;
        }
        AbstractAdglAnimationParam2V abstractAdglAnimationParam2V0 = this.v2Param;
        if(abstractAdglAnimationParam2V0 != null) {
            abstractAdglAnimationParam2V0.setNormalizedTime(f);
            this.curValue1 = this.v2Param.getCurXValue();
            this.curValue2 = this.v2Param.getCurYValue();
        }
    }

    public double getCurValue(int v) {
    }

    public double getEndValue(int v) {
    }

    public double getStartValue(int v) {
    }

    public void reset() {
    }
}

