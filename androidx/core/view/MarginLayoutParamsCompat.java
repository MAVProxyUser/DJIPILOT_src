package androidx.core.view;

import android.os.Build.VERSION;
import android.view.ViewGroup.MarginLayoutParams;

public final class MarginLayoutParamsCompat {
    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v) {
        if(Build.VERSION.SDK_INT >= 17) {
            viewGroup$MarginLayoutParams0.resolveLayoutDirection(v);
        }
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        return Build.VERSION.SDK_INT < 17 ? viewGroup$MarginLayoutParams0.rightMargin : viewGroup$MarginLayoutParams0.getMarginEnd();
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v) {
    }
}

