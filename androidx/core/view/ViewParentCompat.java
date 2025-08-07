package androidx.core.view;

import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;

public final class ViewParentCompat {
    private static final String TAG;
    private static int[] YK;

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, View view1, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, View view1, int v) {
        ViewParentCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewParent0, view0, view1, v, 0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, View view1, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0) {
        ViewParentCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewParent0, view0, 0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, int v, int v1, int v2, int v3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, int v, int v1, int v2, int v3, int v4) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, int v, int v1, int[] arr_v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, int v, int v1, int[] arr_v, int v2) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, float f, float f1) {
        if(Build.VERSION.SDK_INT >= 21) {
            try {
                return viewParent0.onNestedPreFling(view0, f, f1);
            }
            catch(AbstractMethodError abstractMethodError0) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent0 + " does not implement interface method onNestedPreFling", abstractMethodError0);
                return false;
            }
        }
        return (viewParent0 instanceof NestedScrollingParent) ? ((NestedScrollingParent)viewParent0).onNestedPreFling(view0, f, f1) : false;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, float f, float f1, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, View view1, int v) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, View view1, int v, int v1) {
        if((viewParent0 instanceof NestedScrollingParent2)) {
            return ((NestedScrollingParent2)viewParent0).onStartNestedScroll(view0, view1, v, v1);
        }
        if(v1 == 0) {
            if(Build.VERSION.SDK_INT >= 21) {
                try {
                    return viewParent0.onStartNestedScroll(view0, view1, v);
                }
                catch(AbstractMethodError abstractMethodError0) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParent0 + " does not implement interface method onStartNestedScroll", abstractMethodError0);
                    return false;
                }
            }
            return (viewParent0 instanceof NestedScrollingParent) ? ((NestedScrollingParent)viewParent0).onStartNestedScroll(view0, view1, v) : false;
        }
        return false;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0, View view0, AccessibilityEvent accessibilityEvent0) {
    }

    private static int[] hn() {
    }
}

