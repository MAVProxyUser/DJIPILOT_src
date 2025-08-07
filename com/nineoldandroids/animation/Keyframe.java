package com.nineoldandroids.animation;

import android.view.animation.Interpolator;

public abstract class Keyframe implements Cloneable {
    static class FloatKeyframe extends Keyframe {
        float afV;

        FloatKeyframe(float f) {
            this.aEq = f;
            this.ixt = Float.TYPE;
        }

        FloatKeyframe(float f, float f1) {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Keyframe cEK() {
            return this.cEL();
        }

        public FloatKeyframe cEL() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Object clone() throws CloneNotSupportedException {
            return this.cEL();
        }

        public float getFloatValue() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Object getValue() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public void setValue(Object object0) {
        }
    }

    static class IntKeyframe extends Keyframe {
        int mValue;

        IntKeyframe(float f) {
        }

        IntKeyframe(float f, int v) {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Keyframe cEK() {
        }

        public IntKeyframe cEM() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Object clone() throws CloneNotSupportedException {
            return this.cEM();
        }

        public int getIntValue() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Object getValue() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public void setValue(Object object0) {
        }
    }

    static class ObjectKeyframe extends Keyframe {
        Object mValue;

        ObjectKeyframe(float f, Object object0) {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Keyframe cEK() {
        }

        public ObjectKeyframe cEN() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public Object getValue() {
        }

        @Override  // com.nineoldandroids.animation.Keyframe
        public void setValue(Object object0) {
        }
    }

    float aEq;
    Class ixt;
    boolean ixu;
    private Interpolator mInterpolator;

    public static Keyframe Illlllllllllll(float f, float f1) {
    }

    public static Keyframe Wwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    public static Keyframe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Object object0) {
    }

    public static Keyframe bG(float f) {
    }

    public static Keyframe bH(float f) {
    }

    public static Keyframe bI(float f) {
    }

    public abstract Keyframe cEK();

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public float getFraction() {
    }

    public Interpolator getInterpolator() {
    }

    public Class getType() {
    }

    public abstract Object getValue();

    public boolean hasValue() {
    }

    public void setFraction(float f) {
        this.aEq = f;
    }

    public void setInterpolator(Interpolator interpolator0) {
    }

    public abstract void setValue(Object arg1);
}

