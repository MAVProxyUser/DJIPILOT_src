package androidx.core.view;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.DisplayCutout;
import java.util.List;

public final class DisplayCutoutCompat {
    private final Object WZ;

    public DisplayCutoutCompat(Rect rect0, List list0) {
    }

    private DisplayCutoutCompat(Object object0) {
        this.WZ = object0;
    }

    static DisplayCutoutCompat Wwwwwwwwwwww(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public List getBoundingRects() {
        return Build.VERSION.SDK_INT < 28 ? null : ((DisplayCutout)this.WZ).getBoundingRects();
    }

    public int getSafeInsetBottom() {
    }

    public int getSafeInsetLeft() {
        return Build.VERSION.SDK_INT < 28 ? 0 : ((DisplayCutout)this.WZ).getSafeInsetLeft();
    }

    public int getSafeInsetRight() {
    }

    public int getSafeInsetTop() {
    }

    @Override
    public int hashCode() {
    }

    DisplayCutout hi() {
    }

    @Override
    public String toString() {
    }
}

