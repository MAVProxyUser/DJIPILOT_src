package com.google.android.material.circularreveal;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class CircularRevealCompat {
    public static Animator createCircularReveal(CircularRevealWidget circularRevealWidget0, float f, float f1, float f2) {
    }

    public static Animator createCircularReveal(CircularRevealWidget circularRevealWidget0, float f, float f1, float f2, float f3) {
    }

    public static Animator.AnimatorListener createCircularRevealListener(CircularRevealWidget circularRevealWidget0) {
        return new AnimatorListenerAdapter(circularRevealWidget0) {
            final CircularRevealWidget val$view;

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        };
    }
}

