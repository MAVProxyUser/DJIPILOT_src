package com.google.android.material.animation;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import androidx.collection.SimpleArrayMap;
import java.util.List;

public class MotionSpec {
    private static final String TAG;
    private final SimpleArrayMap timings;

    private static void addTimingFromAnimator(MotionSpec motionSpec0, Animator animator0) {
    }

    public static MotionSpec createFromAttribute(Context context0, TypedArray typedArray0, int v) {
        if(typedArray0.hasValue(v)) {
            int v1 = typedArray0.getResourceId(v, 0);
            return v1 == 0 ? null : MotionSpec.createFromResource(context0, v1);
        }
        return null;
    }

    public static MotionSpec createFromResource(Context context0, int v) {
    }

    private static MotionSpec createSpecFromAnimators(List list0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public MotionTiming getTiming(String s) {
    }

    public long getTotalDuration() {
    }

    public boolean hasTiming(String s) {
    }

    @Override
    public int hashCode() {
    }

    public void setTiming(String s, MotionTiming motionTiming0) {
    }

    @Override
    public String toString() {
    }
}

