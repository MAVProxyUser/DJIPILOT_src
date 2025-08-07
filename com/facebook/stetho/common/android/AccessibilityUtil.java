package com.facebook.stetho.common.android;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.List;

public final class AccessibilityUtil {
    public static boolean hasFocusableAncestor(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, View view0) {
    }

    public static boolean hasNonActionableSpeakingDescendants(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, View view0) {
        if(accessibilityNodeInfoCompat0 != null && view0 != null && ((view0 instanceof ViewGroup))) {
            int v = ((ViewGroup)view0).getChildCount();
            int v1 = 0;
            while(v1 < v) {
                View view1 = ((ViewGroup)view0).getChildAt(v1);
                if(view1 != null) {
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompat1 = AccessibilityNodeInfoCompat.hO();
                    try {
                        ViewCompat.onInitializeAccessibilityNodeInfo(view1, accessibilityNodeInfoCompat1);
                        boolean z = AccessibilityUtil.isAccessibilityFocusable(accessibilityNodeInfoCompat1, view1);
                        if(!z) {
                            boolean z1 = AccessibilityUtil.isSpeakingNode(accessibilityNodeInfoCompat1, view1);
                            goto label_16;
                        }
                        goto label_19;
                    }
                    catch(Throwable throwable0) {
                        accessibilityNodeInfoCompat1.recycle();
                        throw throwable0;
                    }
                label_16:
                    if(z1) {
                        accessibilityNodeInfoCompat1.recycle();
                        return true;
                    }
                label_19:
                    accessibilityNodeInfoCompat1.recycle();
                }
                ++v1;
            }
        }
        return false;
    }

    public static boolean hasText(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    public static boolean isAccessibilityFocusable(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, View view0) {
    }

    public static boolean isActionableForAccessibility(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        if(accessibilityNodeInfoCompat0 == null) {
            return false;
        }
        if(!accessibilityNodeInfoCompat0.isClickable() && !accessibilityNodeInfoCompat0.isLongClickable() && !accessibilityNodeInfoCompat0.isFocusable()) {
            List list0 = accessibilityNodeInfoCompat0.getActionList();
            return (list0.contains(Integer.valueOf(16))) || (list0.contains(Integer.valueOf(0x20))) || (list0.contains(Integer.valueOf(1)));
        }
        return true;
    }

    public static boolean isSpeakingNode(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, View view0) {
    }

    public static boolean isTopLevelScrollItem(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, View view0) {
    }
}

