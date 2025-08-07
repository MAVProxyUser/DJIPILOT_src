package com.mapbox.mapboxsdk.location;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;

abstract class MapboxAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    interface AnimationsValueChangeListener {
        void el(Object arg1);
    }

    class AnimatorListener extends AnimatorListenerAdapter {
        final MapboxAnimator ifx;

        private AnimatorListener(MapboxAnimator mapboxAnimator0) {
        }

        AnimatorListener(MapboxAnimator mapboxAnimator0, com.mapbox.mapboxsdk.location.MapboxAnimator.1 mapboxAnimator$10) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }

    static final int ifj;
    static final int ifk;
    static final int ifl;
    static final int ifm;
    static final int ifn;
    static final int ifo;
    static final int ifp;
    static final int ifq;
    static final int ifr;
    static final int ifs;
    private final AnimationsValueChangeListener ift;
    private Object ifu;
    private final double ifv;
    private boolean ifw;
    private final Object target;
    private long timeElapsed;

    public MapboxAnimator(AnimationsValueChangeListener mapboxAnimator$AnimationsValueChangeListener0, Object object0, Object object1, double f, long v) {
    }

    MapboxAnimator(Object[] arr_object, AnimationsValueChangeListener mapboxAnimator$AnimationsValueChangeListener0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxAnimator mapboxAnimator0) {
    }

    private void csV() {
    }

    abstract TypeEvaluator csW();

    public void csX() {
    }

    Object getTarget() {
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
    }

    class com.mapbox.mapboxsdk.location.MapboxAnimator.1 {
    }

}

