package com.airbnb.lottie.utils;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class BaseLottieAnimator extends ValueAnimator {
    private final Set bkj;
    private final Set bkk;

    public BaseLottieAnimator() {
        this.bkj = new CopyOnWriteArraySet();
        this.bkk = new CopyOnWriteArraySet();
    }

    void Xxxxxxxxxx(boolean z) {
    }

    void Xxxxxxxxxxx(boolean z) {
    }

    @Override  // android.animation.Animator
    public void addListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.bkk.add(animator$AnimatorListener0);
    }

    @Override  // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    @Override  // android.animation.ValueAnimator
    public long getStartDelay() {
    }

    @Override  // android.animation.Animator
    public void removeAllListeners() {
    }

    @Override  // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
    }

    @Override  // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    @Override  // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    @Override  // android.animation.ValueAnimator
    public Animator setDuration(long v) {
    }

    @Override  // android.animation.ValueAnimator
    public ValueAnimator setDuration(long v) {
    }

    @Override  // android.animation.ValueAnimator
    public void setInterpolator(TimeInterpolator timeInterpolator0) {
    }

    @Override  // android.animation.ValueAnimator
    public void setStartDelay(long v) {
    }

    void wJ() {
    }

    void wK() {
        for(Object object0: this.bkk) {
            ((Animator.AnimatorListener)object0).onAnimationCancel(this);
        }
    }

    void wL() {
    }
}

