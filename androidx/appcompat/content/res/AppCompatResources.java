package androidx.appcompat.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.content.res.ColorStateListInflaterCompat;
import java.util.WeakHashMap;

public final class AppCompatResources {
    static class ColorStateListCacheEntry {
        final ColorStateList dO;
        final Configuration dR;

        ColorStateListCacheEntry(ColorStateList colorStateList0, Configuration configuration0) {
        }
    }

    private static final String LOG_TAG;
    private static final ThreadLocal dL;
    private static final WeakHashMap dM;
    private static final Object dN;

    static {
        AppCompatResources.dL = new ThreadLocal();
        AppCompatResources.dM = new WeakHashMap(0);
        AppCompatResources.dN = new Object();
    }

    private static TypedValue Illlll() {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
        Resources resources0 = context0.getResources();
        TypedValue typedValue0 = AppCompatResources.Illlll();
        resources0.getValue(v, typedValue0, true);
        return typedValue0.type >= 28 && typedValue0.type <= 0x1F;
    }

    private static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
        if(AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, v)) {
            return null;
        }
        Resources resources0 = context0.getResources();
        XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
        try {
            return ColorStateListInflaterCompat.createFromXml(resources0, xmlResourceParser0, context0.getTheme());
        }
        catch(Exception exception0) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", exception0);
            return null;
        }
    }

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, ColorStateList colorStateList0) {
    }
}

