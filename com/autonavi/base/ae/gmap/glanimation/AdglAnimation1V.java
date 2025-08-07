package com.autonavi.base.ae.gmap.glanimation;

public class AdglAnimation1V extends AbstractAdglAnimation {
    private float curValue;
    private AbstractAdglAnimationParam1V v1Param;

    public AdglAnimation1V(int v) {
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimation
    public void doAnimation(Object object0) {
    }

    public float getCurValue() {
        return this.curValue;
    }

    public float getEndValue() {
        return this.v1Param == null ? 0.0f : this.v1Param.getToValue();
    }

    public float getStartValue() {
    }

    public void reset() {
    }

    public void setAnimationValue(float f, float f1, int v) {
    }
}

