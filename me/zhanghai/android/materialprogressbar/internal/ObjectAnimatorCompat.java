package me.zhanghai.android.materialprogressbar.internal;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.os.Build.VERSION;
import android.util.Property;

public class ObjectAnimatorCompat {
    public static ObjectAnimator ofArgb(Object object0, Property property0, int[] arr_v) {
        return Build.VERSION.SDK_INT < 21 ? ObjectAnimatorCompatBase.ofArgb(object0, property0, arr_v) : ObjectAnimatorCompatLollipop.ofArgb(object0, property0, arr_v);
    }

    public static ObjectAnimator ofArgb(Object object0, String s, int[] arr_v) {
        return Build.VERSION.SDK_INT < 21 ? ObjectAnimatorCompatBase.ofArgb(object0, s, arr_v) : ObjectAnimatorCompatLollipop.ofArgb(object0, s, arr_v);
    }

    public static ObjectAnimator ofFloat(Object object0, Property property0, Property property1, Path path0) {
    }

    public static ObjectAnimator ofFloat(Object object0, String s, String s1, Path path0) {
    }

    public static ObjectAnimator ofInt(Object object0, Property property0, Property property1, Path path0) {
        return Build.VERSION.SDK_INT < 21 ? ObjectAnimatorCompatBase.ofInt(object0, property0, property1, path0) : ObjectAnimatorCompatLollipop.ofInt(object0, property0, property1, path0);
    }

    public static ObjectAnimator ofInt(Object object0, String s, String s1, Path path0) {
    }
}

