package androidx.core.view;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.Gravity;

public final class GravityCompat {
    public static final int END;
    public static final int RELATIVE_HORIZONTAL_GRAVITY_MASK;
    public static final int RELATIVE_LAYOUT_DIRECTION;
    public static final int START;

    public static void apply(int v, int v1, int v2, Rect rect0, int v3, int v4, Rect rect1, int v5) {
        if(Build.VERSION.SDK_INT >= 17) {
            Gravity.apply(v, v1, v2, rect0, v3, v4, rect1, v5);
            return;
        }
        Gravity.apply(v, v1, v2, rect0, v3, v4, rect1);
    }

    public static void apply(int v, int v1, int v2, Rect rect0, Rect rect1, int v3) {
    }

    public static void applyDisplay(int v, Rect rect0, Rect rect1, int v1) {
        if(Build.VERSION.SDK_INT >= 17) {
            Gravity.applyDisplay(v, rect0, rect1, v1);
            return;
        }
        Gravity.applyDisplay(v, rect0, rect1);
    }

    public static int getAbsoluteGravity(int v, int v1) {
    }
}

