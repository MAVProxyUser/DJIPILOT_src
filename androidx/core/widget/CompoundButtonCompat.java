package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

public final class CompoundButtonCompat {
    private static final String TAG;
    private static Field abR;
    private static boolean abS;

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0) {
    }

    public static PorterDuff.Mode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0) {
        if(Build.VERSION.SDK_INT >= 21) {
            return compoundButton0.getButtonTintMode();
        }
        return (compoundButton0 instanceof TintableCompoundButton) ? ((TintableCompoundButton)compoundButton0).getSupportButtonTintMode() : null;
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, ColorStateList colorStateList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, PorterDuff.Mode porterDuff$Mode0) {
    }
}

