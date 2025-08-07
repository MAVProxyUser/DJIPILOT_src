package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R.styleable;

public final class ThemeEnforcement {
    private static final int[] APPCOMPAT_CHECK_ATTRS;
    private static final String APPCOMPAT_THEME_NAME;
    private static final int[] MATERIAL_CHECK_ATTRS;
    private static final String MATERIAL_THEME_NAME;

    static {
    }

    public static void checkAppCompatTheme(Context context0) {
        ThemeEnforcement.checkTheme(context0, ThemeEnforcement.APPCOMPAT_CHECK_ATTRS, "Theme.AppCompat");
    }

    private static void checkCompatibleTheme(Context context0, AttributeSet attributeSet0, int v, int v1) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.ThemeEnforcement, v, v1);
        boolean z = typedArray0.getBoolean(styleable.ThemeEnforcement_enforceMaterialTheme, false);
        typedArray0.recycle();
        if(z) {
            ThemeEnforcement.checkMaterialTheme(context0);
        }
        ThemeEnforcement.checkAppCompatTheme(context0);
    }

    public static void checkMaterialTheme(Context context0) {
    }

    private static void checkTextAppearance(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1, int[] arr_v1) {
    }

    private static void checkTheme(Context context0, int[] arr_v, String s) {
    }

    public static boolean isAppCompatTheme(Context context0) {
    }

    private static boolean isCustomTextAppearanceValid(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1, int[] arr_v1) {
    }

    public static boolean isMaterialTheme(Context context0) {
        return ThemeEnforcement.isTheme(context0, ThemeEnforcement.MATERIAL_CHECK_ATTRS);
    }

    private static boolean isTheme(Context context0, int[] arr_v) {
    }

    public static TypedArray obtainStyledAttributes(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1, int[] arr_v1) {
    }

    public static TintTypedArray obtainTintedStyledAttributes(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1, int[] arr_v1) {
    }
}

