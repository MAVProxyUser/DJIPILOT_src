package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

public class TypedArrayUtils {
    private static final String NAMESPACE;

    public static CharSequence[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1) {
    }

    public static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, String s, int v, int v1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
        TypedValue typedValue0 = new TypedValue();
        context0.getTheme().resolveAttribute(v, typedValue0, true);
        return typedValue0.resourceId == 0 ? v1 : v;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1, int v2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, String s, int v, int v1) {
    }

    private static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedValue typedValue0) {
        return ColorStateList.valueOf(typedValue0.data);
    }

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1) {
    }

    public static TypedValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, String s, int v) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, String s, int v, float f) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1, int v2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, String s, int v, int v1) {
        return TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0, s) ? typedArray0.getInt(v, v1) : v1;
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, Resources.Theme resources$Theme0, String s, int v) {
        if(TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0, s)) {
            TypedValue typedValue0 = new TypedValue();
            typedArray0.getValue(v, typedValue0);
            if(typedValue0.type != 2) {
                return typedValue0.type < 28 || typedValue0.type > 0x1F ? ColorStateListInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0.getResources(), typedArray0.getResourceId(v, 0), resources$Theme0) : TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedValue0);
            }
            throw new UnsupportedOperationException("Failed to resolve attribute at index " + v + ": " + typedValue0);
        }
        return null;
    }

    public static TypedArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, int[] arr_v) {
    }

    public static ComplexColorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, Resources.Theme resources$Theme0, String s, int v, int v1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, String s, int v) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0, String s, int v, boolean z) {
        return TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0, s) ? typedArray0.getBoolean(v, z) : z;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, String s) {
    }
}

