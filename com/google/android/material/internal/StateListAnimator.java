package com.google.android.material.internal;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

public final class StateListAnimator {
    static class Tuple {
        final ValueAnimator animator;
        final int[] specs;

        Tuple(int[] arr_v, ValueAnimator valueAnimator0) {
        }
    }

    private final Animator.AnimatorListener animationListener;
    private Tuple lastMatch;
    ValueAnimator runningAnimator;
    private final ArrayList tuples;

    public void addState(int[] arr_v, ValueAnimator valueAnimator0) {
    }

    private void cancel() {
        ValueAnimator valueAnimator0 = this.runningAnimator;
        if(valueAnimator0 != null) {
            valueAnimator0.cancel();
            this.runningAnimator = null;
        }
    }

    public void jumpToCurrentState() {
        ValueAnimator valueAnimator0 = this.runningAnimator;
        if(valueAnimator0 != null) {
            valueAnimator0.end();
            this.runningAnimator = null;
        }
    }

    public void setState(int[] arr_v) {
        Tuple stateListAnimator$Tuple0;
        int v = this.tuples.size();
        int v1 = 0;
        while(v1 < v) {
            stateListAnimator$Tuple0 = (Tuple)this.tuples.get(v1);
            if(StateSet.stateSetMatches(stateListAnimator$Tuple0.specs, arr_v)) {
                goto label_8;
            }
            ++v1;
        }
        stateListAnimator$Tuple0 = null;
    label_8:
        Tuple stateListAnimator$Tuple1 = this.lastMatch;
        if(stateListAnimator$Tuple0 == stateListAnimator$Tuple1) {
            return;
        }
        if(stateListAnimator$Tuple1 != null) {
            this.cancel();
        }
        this.lastMatch = stateListAnimator$Tuple0;
        if(stateListAnimator$Tuple0 != null) {
            this.start(stateListAnimator$Tuple0);
        }
    }

    private void start(Tuple stateListAnimator$Tuple0) {
    }

    class com.google.android.material.internal.StateListAnimator.1 extends AnimatorListenerAdapter {
        com.google.android.material.internal.StateListAnimator.1(StateListAnimator stateListAnimator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }

}

