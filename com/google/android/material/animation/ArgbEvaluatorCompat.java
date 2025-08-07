package com.google.android.material.animation;

import android.animation.TypeEvaluator;

public class ArgbEvaluatorCompat implements TypeEvaluator {
    private static final ArgbEvaluatorCompat instance;

    static {
        ArgbEvaluatorCompat.instance = new ArgbEvaluatorCompat();
    }

    public Integer evaluate(float f, Integer integer0, Integer integer1) {
    }

    @Override  // android.animation.TypeEvaluator
    public Object evaluate(float f, Object object0, Object object1) {
    }

    public static ArgbEvaluatorCompat getInstance() {
    }
}

