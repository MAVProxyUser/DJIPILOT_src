package me.zhanghai.android.materialprogressbar;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Path;

class Animators {
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT1_SCALE_X;
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT1_TRANSLATE_X;
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X;
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X;

    static {
    }

    public static Animator createIndeterminate(Object object0) {
    }

    public static Animator createIndeterminateHorizontalRect1(Object object0) {
    }

    public static Animator createIndeterminateHorizontalRect2(Object object0) {
    }

    public static Animator createIndeterminateRotation(Object object0) {
        Animator animator0 = ObjectAnimator.ofFloat(object0, "rotation", new float[]{0.0f, 720.0f});
        ((ObjectAnimator)animator0).setDuration(0x1A09L);
        ((ObjectAnimator)animator0).setInterpolator(LINEAR.INSTANCE);
        ((ObjectAnimator)animator0).setRepeatCount(-1);
        return animator0;
    }
}

