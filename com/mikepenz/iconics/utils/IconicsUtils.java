package com.mikepenz.iconics.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.View;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

public final class IconicsUtils {
    public static final IconicsUtils iwm;

    static {
    }

    @JvmStatic
    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Number number0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(number0, "dp");
        float f = number0.floatValue();
        Resources resources0 = context0.getResources();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(resources0, "context.resources");
        return (int)TypedValue.applyDimension(1, f, resources0.getDisplayMetrics());
    }

    public static final StateListDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Drawable drawable0, Drawable drawable1) {
    }

    @JvmStatic
    public static final StateListDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Drawable drawable0, Drawable drawable1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "ctx");
        StateListDrawable stateListDrawable0 = new StateListDrawable();
        stateListDrawable0.addState(new int[]{0x10100A0}, drawable1);
        stateListDrawable0.addState(new int[]{0xFEFEFF60}, drawable0);
        if(z) {
            int v = context0.getResources().getInteger(0x10E0000);
            stateListDrawable0.setEnterFadeDuration(v);
            stateListDrawable0.setExitFadeDuration(v);
        }
        return stateListDrawable0;
    }

    public static StateListDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Drawable drawable0, Drawable drawable1, boolean z, int v, Object object0) {
    }

    public static final void bW(View view0) {
    }
}

