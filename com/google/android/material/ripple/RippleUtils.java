package com.google.android.material.ripple;

import android.content.res.ColorStateList;
import android.os.Build.VERSION;

public class RippleUtils {
    private static final int[] FOCUSED_STATE_SET;
    private static final int[] HOVERED_FOCUSED_STATE_SET;
    private static final int[] HOVERED_STATE_SET;
    private static final int[] PRESSED_STATE_SET;
    private static final int[] SELECTED_FOCUSED_STATE_SET;
    private static final int[] SELECTED_HOVERED_FOCUSED_STATE_SET;
    private static final int[] SELECTED_HOVERED_STATE_SET;
    private static final int[] SELECTED_PRESSED_STATE_SET;
    private static final int[] SELECTED_STATE_SET;
    public static final boolean USE_FRAMEWORK_RIPPLE;

    static {
        RippleUtils.USE_FRAMEWORK_RIPPLE = Build.VERSION.SDK_INT >= 21;
        RippleUtils.PRESSED_STATE_SET = new int[]{0x10100A7};
        RippleUtils.HOVERED_FOCUSED_STATE_SET = new int[]{0x1010367, 0x101009C};
        RippleUtils.FOCUSED_STATE_SET = new int[]{0x101009C};
        RippleUtils.HOVERED_STATE_SET = new int[]{0x1010367};
        RippleUtils.SELECTED_PRESSED_STATE_SET = new int[]{0x10100A1, 0x10100A7};
        RippleUtils.SELECTED_HOVERED_FOCUSED_STATE_SET = new int[]{0x10100A1, 0x1010367, 0x101009C};
        RippleUtils.SELECTED_FOCUSED_STATE_SET = new int[]{0x10100A1, 0x101009C};
        RippleUtils.SELECTED_HOVERED_STATE_SET = new int[]{0x10100A1, 0x1010367};
        RippleUtils.SELECTED_STATE_SET = new int[]{0x10100A1};
    }

    public static ColorStateList convertToRippleDrawableColor(ColorStateList colorStateList0) {
    }

    private static int doubleAlpha(int v) {
    }

    private static int getColorForState(ColorStateList colorStateList0, int[] arr_v) {
    }
}

