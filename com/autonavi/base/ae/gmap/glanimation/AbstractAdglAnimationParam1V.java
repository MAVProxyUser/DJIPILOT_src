package com.autonavi.base.ae.gmap.glanimation;

public class AbstractAdglAnimationParam1V extends AbstractAdglAnimationParam {
    private float fromValue;
    private float toValue;

    public AbstractAdglAnimationParam1V() {
        this.reset();
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimationParam
    public void checkParam() {
        this.needToCaculate = false;
        if((this.hasFromValue) && (this.hasToValue) && ((((double)Math.abs(this.toValue - this.fromValue)) > 0.0001))) {
            this.needToCaculate = true;
        }
        this.hasCheckedParam = true;
    }

    public float getCurValue() {
    }

    public float getFromValue() {
        return this.fromValue;
    }

    public float getToValue() {
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimationParam
    public void reset() {
    }

    public void setFromValue(float f) {
    }

    public void setToValue(float f) {
    }
}

