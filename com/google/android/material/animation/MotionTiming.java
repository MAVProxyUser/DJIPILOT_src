package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

public class MotionTiming {
    private long delay;
    private long duration;
    private TimeInterpolator interpolator;
    private int repeatCount;
    private int repeatMode;

    public MotionTiming(long v, long v1) {
        this.delay = 0L;
        this.duration = 300L;
        this.interpolator = null;
        this.repeatCount = 0;
        this.repeatMode = 1;
        this.delay = v;
        this.duration = v1;
    }

    public MotionTiming(long v, long v1, TimeInterpolator timeInterpolator0) {
        this.delay = 0L;
        this.duration = 300L;
        this.interpolator = null;
        this.repeatCount = 0;
        this.repeatMode = 1;
        this.delay = v;
        this.duration = v1;
        this.interpolator = timeInterpolator0;
    }

    public void apply(Animator animator0) {
    }

    static MotionTiming createFromAnimator(ValueAnimator valueAnimator0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public long getDelay() {
    }

    public long getDuration() {
    }

    public TimeInterpolator getInterpolator() {
    }

    private static TimeInterpolator getInterpolatorCompat(ValueAnimator valueAnimator0) {
    }

    public int getRepeatCount() {
    }

    public int getRepeatMode() {
        return this.repeatMode;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return '\n' + this.getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.getDelay() + " duration: " + this.getDuration() + " interpolator: " + this.getInterpolator().getClass() + " repeatCount: " + this.getRepeatCount() + " repeatMode: " + this.getRepeatMode() + "}\n";
    }
}

