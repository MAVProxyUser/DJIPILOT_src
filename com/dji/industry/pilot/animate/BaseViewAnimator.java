package com.dji.industry.pilot.animate;

import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.Interpolator;

public abstract class BaseViewAnimator {
    private AnimatorSet aSv;
    public static final long ctr;
    private long mDuration;
    private int mRepeatMode;
    private int mRepeatTimes;

    public BaseViewAnimator Illlllllllllllll(long v) {
    }

    public BaseViewAnimator Illllllllllllllll(long v) {
        this.mDuration = v;
        return this;
    }

    protected abstract void M(View arg1);

    public BaseViewAnimator N(View view0) {
    }

    public void O(View view0) {
    }

    public void UF() {
    }

    public AnimatorSet UG() {
        return this.aSv;
    }

    public BaseViewAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public BaseViewAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
        this.aSv.setInterpolator(interpolator0);
        return this;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public void cancel() {
        this.aSv.cancel();
    }

    public long getDuration() {
    }

    public long getStartDelay() {
    }

    public boolean isRunning() {
    }

    public boolean isStarted() {
    }

    public BaseViewAnimator jn(int v) {
    }

    public BaseViewAnimator jo(int v) {
    }

    public void removeAllListener() {
        this.aSv.removeAllListeners();
    }

    public void restart() {
    }

    public void start() {
    }
}

