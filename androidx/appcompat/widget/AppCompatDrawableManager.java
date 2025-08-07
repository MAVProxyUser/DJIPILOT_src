package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.appcompat.R.attr;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.collection.SparseArrayCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;

public final class AppCompatDrawableManager {
    static class AsldcInflateDelegate implements InflateDelegate {
        @Override  // androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate
        public Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
            try {
                return AnimatedStateListDrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, context0.getResources(), xmlPullParser0, attributeSet0, resources$Theme0);
            }
            catch(Exception exception0) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", exception0);
                return null;
            }
        }
    }

    static class AvdcInflateDelegate implements InflateDelegate {
        @Override  // androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate
        public Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        }
    }

    static class ColorFilterLruCache extends LruCache {
        public ColorFilterLruCache(int v) {
        }

        private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PorterDuff.Mode porterDuff$Mode0) {
        }

        PorterDuffColorFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PorterDuff.Mode porterDuff$Mode0) {
        }

        PorterDuffColorFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PorterDuff.Mode porterDuff$Mode0, PorterDuffColorFilter porterDuffColorFilter0) {
        }
    }

    interface InflateDelegate {
        Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context arg1, XmlPullParser arg2, AttributeSet arg3, Resources.Theme arg4);
    }

    static class VdcInflateDelegate implements InflateDelegate {
        @Override  // androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate
        public Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private static final PorterDuff.Mode mE;
    private static final String mF;
    private static final String mG;
    private static AppCompatDrawableManager mH;
    private static final ColorFilterLruCache mI;
    private static final int[] mJ;
    private static final int[] mK;
    private static final int[] mL;
    private static final int[] mM;
    private static final int[] mN;
    private static final int[] mO;
    private WeakHashMap mP;
    private ArrayMap mQ;
    private SparseArrayCompat mR;
    private final WeakHashMap mS;
    private TypedValue mT;
    private boolean mU;

    static {
    }

    public static AppCompatDrawableManager Cc() {
    }

    static PorterDuff.Mode Illlllllllllllllllllllll(int v) {
    }

    private ColorStateList Wwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    private ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
        WeakHashMap weakHashMap0 = this.mP;
        if(weakHashMap0 != null) {
            SparseArrayCompat sparseArrayCompat0 = (SparseArrayCompat)weakHashMap0.get(context0);
            return sparseArrayCompat0 == null ? null : ((ColorStateList)sparseArrayCompat0.get(v));
        }
        return null;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    private ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
        int[][] arr2_v = new int[3][];
        int[] arr_v = new int[3];
        ColorStateList colorStateList0 = ThemeUtils.Wwwwwwwwwwwwwwwwwwwww(context0, attr.colorSwitchThumbNormal);
        if(colorStateList0 != null && (colorStateList0.isStateful())) {
            arr2_v[0] = ThemeUtils.DISABLED_STATE_SET;
            arr_v[0] = colorStateList0.getColorForState(arr2_v[0], 0);
            arr2_v[1] = ThemeUtils.CHECKED_STATE_SET;
            arr_v[1] = ThemeUtils.Wwwwwwwwwwwwwwwwwwwwww(context0, attr.colorControlActivated);
            arr2_v[2] = ThemeUtils.EMPTY_STATE_SET;
            arr_v[2] = colorStateList0.getDefaultColor();
            return new ColorStateList(arr2_v, arr_v);
        }
        arr2_v[0] = ThemeUtils.DISABLED_STATE_SET;
        arr_v[0] = ThemeUtils.Wwwwwwwwwwwwwwwwwwww(context0, attr.colorSwitchThumbNormal);
        arr2_v[1] = ThemeUtils.CHECKED_STATE_SET;
        arr_v[1] = ThemeUtils.Wwwwwwwwwwwwwwwwwwwwww(context0, attr.colorControlActivated);
        arr2_v[2] = ThemeUtils.EMPTY_STATE_SET;
        arr_v[2] = ThemeUtils.Wwwwwwwwwwwwwwwwwwwwww(context0, attr.colorSwitchThumbNormal);
        return new ColorStateList(arr2_v, arr_v);
    }

    ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwww(context0, ThemeUtils.Wwwwwwwwwwwwwwwwwwwwww(context0, attr.colorAccent));
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    public Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, ColorStateList colorStateList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InflateDelegate appCompatDrawableManager$InflateDelegate0) {
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedValue typedValue0) {
    }

    public static PorterDuffColorFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PorterDuff.Mode porterDuff$Mode0) {
    }

    private static PorterDuffColorFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0, int[] arr_v) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, boolean z, Drawable drawable0) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v) {
        Drawable drawable0;
        LongSparseArray longSparseArray0;
        synchronized(this) {
            longSparseArray0 = (LongSparseArray)this.mS.get(context0);
            if(longSparseArray0 == null) {
                return null;
            }
            goto label_5;
        }
        return null;
        try {
        label_5:
            WeakReference weakReference0 = (WeakReference)longSparseArray0.get(v);
            if(weakReference0 != null) {
                Drawable.ConstantState drawable$ConstantState0 = (Drawable.ConstantState)weakReference0.get();
                if(drawable$ConstantState0 != null) {
                    drawable0 = drawable$ConstantState0.newDrawable(context0.getResources());
                    return drawable0;
                }
                goto label_12;
            }
            return null;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return drawable0;
        try {
        label_12:
            longSparseArray0.delete(v);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return null;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, PorterDuff.Mode porterDuff$Mode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, TintInfo tintInfo0, int[] arr_v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppCompatDrawableManager appCompatDrawableManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InflateDelegate appCompatDrawableManager$InflateDelegate0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Drawable drawable0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v, Drawable drawable0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return false;
    }

    Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, boolean z) {
    }

    Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, VectorEnabledTintResources vectorEnabledTintResources0, int v) {
    }
}

