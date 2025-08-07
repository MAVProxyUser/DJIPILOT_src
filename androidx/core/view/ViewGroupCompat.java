package androidx.core.view;

import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

public final class ViewGroupCompat {
    public static final int LAYOUT_MODE_CLIP_BOUNDS;
    public static final int LAYOUT_MODE_OPTICAL_BOUNDS;

    public static int Wwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
        return Build.VERSION.SDK_INT < 18 ? 0 : viewGroup0.getLayoutMode();
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, boolean z) {
    }

    public static boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
    }
}

