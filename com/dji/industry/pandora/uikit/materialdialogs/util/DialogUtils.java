package com.dji.industry.pandora.uikit.materialdialogs.util;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;

public class DialogUtils {
    public static int[] Kkkkkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    public static ColorStateList Kkkkkkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    public static Drawable Kkkkkkkkkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    public static String Kkkkkkkkkkkkkkkkkkkkkkkkkk(Context context0, int v) {
    }

    public static int O00(Context context0) {
    }

    public static ColorStateList Www(Context context0, int v) {
    }

    public static int Wwww(Context context0, int v) {
    }

    public static int Wwwwwwwwwww(int v, float f) {
    }

    public static int Wwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        int v = com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils.2.ciJ[gravityEnum0.ordinal()];
        if(v != 1) {
            return v == 2 ? 2 : 0;
        }
        return 1;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, ColorStateList colorStateList0) {
        ColorStateList colorStateList2;
        ColorStateList colorStateList1;
        TypedValue typedValue0;
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(new int[]{v});
        try {
            typedValue0 = typedArray0.peekValue(0);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        if(typedValue0 == null) {
            typedArray0.recycle();
            return colorStateList0;
        }
        try {
            if(typedValue0.type >= 28 && typedValue0.type <= 0x1F) {
                colorStateList1 = DialogUtils.Kkkkkkkkkkkkkkkkkkkkkk(context0, typedValue0.data);
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
    label_7:
        typedArray0.recycle();
        return colorStateList1;
        try {
        label_9:
            colorStateList2 = typedArray0.getColorStateList(0);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        if(colorStateList2 != null) {
            typedArray0.recycle();
            return colorStateList2;
        }
        typedArray0.recycle();
        return colorStateList0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
        if(((MaterialDialog)dialogInterface0).RQ() == null) {
            return;
        }
        ((MaterialDialog)dialogInterface0).RQ().post(new Runnable(((MaterialDialog)dialogInterface0)) {
            final MaterialDialog cmv;

            @Override
            public void run() {
                this.cmv.RQ().requestFocus();
                InputMethodManager inputMethodManager0 = (InputMethodManager)this.cmv.getContext().getSystemService("input_method");
                if(inputMethodManager0 != null) {
                    inputMethodManager0.showSoftInput(this.cmv.RQ(), 1);
                }
            }
        });
    }

    private static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Drawable drawable0) {
        Drawable drawable1;
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(new int[]{v});
        try {
            drawable1 = typedArray0.getDrawable(0);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        if(drawable1 == null && drawable0 != null) {
            drawable1 = drawable0;
        }
        typedArray0.recycle();
        return drawable1;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Drawable drawable0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, boolean z) {
        boolean z1;
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(new int[]{v});
        try {
            z1 = typedArray0.getBoolean(0, z);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
        return z1;
    }

    public static GravityEnum Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, GravityEnum gravityEnum0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object[] arr_object) {
    }

    public static Object checkNotNull(Object object0, String s) {
        if(object0 != null) {
            return object0;
        }
        throw new IllegalStateException(s + " == null");
    }

    public static boolean iG(int v) {
    }

    class com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils.2 {
        static final int[] ciJ;

        static {
        }
    }

}

