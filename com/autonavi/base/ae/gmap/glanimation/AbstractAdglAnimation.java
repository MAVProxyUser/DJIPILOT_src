package com.autonavi.base.ae.gmap.glanimation;

public abstract class AbstractAdglAnimation {
    public static final int DEFAULT_DURATION;
    public static final int INTERPOLATOR_ACCELERATE;
    public static final int INTERPOLATOR_ACCELERATE_DECELERATE;
    public static final int INTERPOLATOR_BOUNCE;
    public static final int INTERPOLATOR_DECELERATE;
    public static final int INTERPOLATOR_DOUBLE_RAISE;
    public static final int INTERPOLATOR_LINEAR;
    public static final int INTERPOLATOR_OVERSHOOT;
    public static final int INVALIDE_VALUE;
    protected int duration;
    protected boolean isOver;
    protected long offsetTime;
    protected long startTime;

    public abstract void doAnimation(Object arg1);

    public boolean isOver() {
        return this.isOver;
    }

    public boolean isValid() {
    }
}

