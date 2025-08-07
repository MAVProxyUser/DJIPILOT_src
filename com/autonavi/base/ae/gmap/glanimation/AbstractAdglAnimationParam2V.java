package com.autonavi.base.ae.gmap.glanimation;

public class AbstractAdglAnimationParam2V extends AbstractAdglAnimationParam {
    public double fromXValue;
    public double fromYValue;
    public double toXValue;
    public double toYValue;

    public AbstractAdglAnimationParam2V() {
        this.reset();
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimationParam
    public void checkParam() {
        this.needToCaculate = false;
        if((this.hasFromValue) && (this.hasToValue) && (((Math.abs(this.toXValue - this.fromXValue) > 0.0001)) || ((Math.abs(this.toYValue - this.fromYValue) > 0.0001)))) {
            this.needToCaculate = true;
        }
        this.hasCheckedParam = true;
    }

    public double getCurXValue() {
    }

    public double getCurYValue() {
    }

    public double getFromXValue() {
    }

    public double getFromYValue() {
    }

    public double getToXValue() {
    }

    public double getToYValue() {
    }

    @Override  // com.autonavi.base.ae.gmap.glanimation.AbstractAdglAnimationParam
    public void reset() {
    }

    public void setFromValue(double f, double f1) {
    }

    public void setToValue(double f, double f1) {
    }
}

