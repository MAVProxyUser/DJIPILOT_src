package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityWindowInfo;

public class AccessibilityWindowInfoCompat {
    public static final int TYPE_ACCESSIBILITY_OVERLAY;
    public static final int TYPE_APPLICATION;
    public static final int TYPE_INPUT_METHOD;
    public static final int TYPE_SPLIT_SCREEN_DIVIDER;
    public static final int TYPE_SYSTEM;
    private static final int UNDEFINED;
    private Object aaz;

    private AccessibilityWindowInfoCompat(Object object0) {
        this.aaz = object0;
    }

    public AccessibilityWindowInfoCompat Mmmmmmmmm(int v) {
    }

    static AccessibilityWindowInfoCompat Wwwwwww(Object object0) {
    }

    public static AccessibilityWindowInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityWindowInfoCompat accessibilityWindowInfoCompat0) {
    }

    private static String Zz(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void getBoundsInScreen(Rect rect0) {
    }

    public int getChildCount() {
    }

    public int getId() {
    }

    public int getLayer() {
    }

    public CharSequence getTitle() {
    }

    public int getType() {
    }

    @Override
    public int hashCode() {
    }

    public AccessibilityNodeInfoCompat ik() {
    }

    public AccessibilityWindowInfoCompat il() {
    }

    public AccessibilityNodeInfoCompat im() {
    }

    public static AccessibilityWindowInfoCompat in() {
    }

    public boolean isAccessibilityFocused() {
    }

    public boolean isActive() {
    }

    public boolean isFocused() {
        return Build.VERSION.SDK_INT < 21 ? true : ((AccessibilityWindowInfo)this.aaz).isFocused();
    }

    public void recycle() {
        if(Build.VERSION.SDK_INT >= 21) {
            ((AccessibilityWindowInfo)this.aaz).recycle();
        }
    }

    @Override
    public String toString() {
    }
}

