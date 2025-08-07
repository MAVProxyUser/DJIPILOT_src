package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

public class AccessibilityNodeProviderCompat {
    static class AccessibilityNodeProviderApi16 extends AccessibilityNodeProvider {
        final AccessibilityNodeProviderCompat aaC;

        AccessibilityNodeProviderApi16(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat0) {
        }

        @Override  // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int v) {
        }

        @Override  // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String s, int v) {
            return null;
        }

        @Override  // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int v, int v1, Bundle bundle0) {
        }
    }

    static class AccessibilityNodeProviderApi19 extends AccessibilityNodeProviderApi16 {
        AccessibilityNodeProviderApi19(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat0) {
        }

        @Override  // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int v) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0 = this.aaC.Ccccc(v);
            return accessibilityNodeInfoCompat0 == null ? null : accessibilityNodeInfoCompat0.hM();
        }
    }

    public static final int HOST_VIEW_ID;
    private final Object aaB;

    public AccessibilityNodeProviderCompat() {
    }

    public AccessibilityNodeProviderCompat(Object object0) {
        this.aaB = object0;
    }

    public AccessibilityNodeInfoCompat Ccccc(int v) {
    }

    public AccessibilityNodeInfoCompat Mmmmmmmmmm(int v) {
        return null;
    }

    public List findAccessibilityNodeInfosByText(String s, int v) {
    }

    public Object ic() {
    }

    public boolean performAction(int v, int v1, Bundle bundle0) {
    }
}

