package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class DrawableCompat {
    private static Method RZ;
    private static boolean Sa;
    private static Method Sb;
    private static boolean Sc;
    private static final String TAG;

    public static int Wwwwwww(Drawable drawable0) {
    }

    public static Drawable Wwwwwwww(Drawable drawable0) {
    }

    public static Drawable Wwwwwwwww(Drawable drawable0) {
    }

    public static void Wwwwwwwwww(Drawable drawable0) {
    }

    public static ColorFilter Wwwwwwwwwww(Drawable drawable0) {
    }

    public static boolean Wwwwwwwwwwww(Drawable drawable0) {
        return Build.VERSION.SDK_INT < 21 ? false : drawable0.canApplyTheme();
    }

    public static int Wwwwwwwwwwwww(Drawable drawable0) {
    }

    public static boolean Wwwwwwwwwwwwww(Drawable drawable0) {
    }

    public static void Wwwwwwwwwwwwwww(Drawable drawable0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, float f, float f1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, int v1, int v2, int v3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, ColorStateList colorStateList0) {
        if(Build.VERSION.SDK_INT >= 21) {
            drawable0.setTintList(colorStateList0);
            return;
        }
        if((drawable0 instanceof TintAwareDrawable)) {
            ((TintAwareDrawable)drawable0).setTintList(colorStateList0);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, Resources.Theme resources$Theme0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, PorterDuff.Mode porterDuff$Mode0) {
    }
}

