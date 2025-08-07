package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;

public interface CircularRevealWidget extends Delegate {
    public static class CircularRevealEvaluator implements TypeEvaluator {
        public static final TypeEvaluator CIRCULAR_REVEAL;
        private final RevealInfo revealInfo;

        static {
        }

        public CircularRevealEvaluator() {
            this.revealInfo = new RevealInfo(null);
        }

        public RevealInfo evaluate(float f, RevealInfo circularRevealWidget$RevealInfo0, RevealInfo circularRevealWidget$RevealInfo1) {
        }

        @Override  // android.animation.TypeEvaluator
        public Object evaluate(float f, Object object0, Object object1) {
        }
    }

    public static class CircularRevealProperty extends Property {
        public static final Property CIRCULAR_REVEAL;

        static {
        }

        private CircularRevealProperty(String s) {
        }

        public RevealInfo get(CircularRevealWidget circularRevealWidget0) {
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
        }

        public void set(CircularRevealWidget circularRevealWidget0, RevealInfo circularRevealWidget$RevealInfo0) {
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
            this.set(((CircularRevealWidget)object0), ((RevealInfo)object1));
        }
    }

    public static class CircularRevealScrimColorProperty extends Property {
        public static final Property CIRCULAR_REVEAL_SCRIM_COLOR;

        static {
        }

        private CircularRevealScrimColorProperty(String s) {
        }

        public Integer get(CircularRevealWidget circularRevealWidget0) {
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
        }

        public void set(CircularRevealWidget circularRevealWidget0, Integer integer0) {
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
            this.set(((CircularRevealWidget)object0), ((Integer)object1));
        }
    }

    public static class RevealInfo {
        public static final float INVALID_RADIUS;
        public float centerX;
        public float centerY;
        public float radius;

        private RevealInfo() {
        }

        public RevealInfo(float f, float f1, float f2) {
        }

        RevealInfo(com.google.android.material.circularreveal.CircularRevealWidget.1 circularRevealWidget$10) {
        }

        public RevealInfo(RevealInfo circularRevealWidget$RevealInfo0) {
        }

        public boolean isInvalid() {
            return this.radius == 3.402823E+38f;
        }

        public void set(float f, float f1, float f2) {
        }

        public void set(RevealInfo circularRevealWidget$RevealInfo0) {
            this.set(circularRevealWidget$RevealInfo0.centerX, circularRevealWidget$RevealInfo0.centerY, circularRevealWidget$RevealInfo0.radius);
        }
    }

    void buildCircularRevealCache();

    void destroyCircularRevealCache();

    void draw(Canvas arg1);

    Drawable getCircularRevealOverlayDrawable();

    int getCircularRevealScrimColor();

    RevealInfo getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(Drawable arg1);

    void setCircularRevealScrimColor(int arg1);

    void setRevealInfo(RevealInfo arg1);

    class com.google.android.material.circularreveal.CircularRevealWidget.1 {
    }

}

