package com.facebook.stetho.inspector.elements.android;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.stetho.common.android.AccessibilityUtil;

public final class AccessibilityNodeInfoWrapper {
    public static AccessibilityNodeInfoCompat createNodeInfoFromView(View view0) {
    }

    public static String getActions(View view0) {
    }

    public static CharSequence getDescription(View view0) {
    }

    public static String getFocusableReasons(View view0) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0 = AccessibilityNodeInfoWrapper.createNodeInfoFromView(view0);
        try {
            boolean z = AccessibilityUtil.hasText(accessibilityNodeInfoCompat0);
            boolean z1 = accessibilityNodeInfoCompat0.isCheckable();
            boolean z2 = AccessibilityUtil.hasNonActionableSpeakingDescendants(accessibilityNodeInfoCompat0, view0);
            if(AccessibilityUtil.isActionableForAccessibility(accessibilityNodeInfoCompat0)) {
                if(accessibilityNodeInfoCompat0.getChildCount() <= 0) {
                    goto label_6;
                }
                goto label_8;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            accessibilityNodeInfoCompat0.recycle();
            throw throwable0;
        }
    label_6:
        accessibilityNodeInfoCompat0.recycle();
        return "View is actionable and has no children.";
    label_8:
        if(z) {
            accessibilityNodeInfoCompat0.recycle();
            return "View is actionable and has a description.";
        }
        if(z1) {
            accessibilityNodeInfoCompat0.recycle();
            return "View is actionable and checkable.";
        }
        if(z2) {
            accessibilityNodeInfoCompat0.recycle();
            return "View is actionable and has non-actionable descendants with descriptions.";
        }
        try {
        label_17:
            if(AccessibilityUtil.isTopLevelScrollItem(accessibilityNodeInfoCompat0, view0)) {
                if(z) {
                    goto label_19;
                }
                goto label_26;
            }
            goto label_32;
        }
        catch(Throwable throwable0) {
            accessibilityNodeInfoCompat0.recycle();
            throw throwable0;
        }
    label_19:
        accessibilityNodeInfoCompat0.recycle();
        return "View is a direct child of a scrollable container and has a description.";
    label_26:
        if(z1) {
            accessibilityNodeInfoCompat0.recycle();
            return "View is a direct child of a scrollable container and is checkable.";
        }
        if(z2) {
            accessibilityNodeInfoCompat0.recycle();
            return "View is a direct child of a scrollable container and has non-actionable descendants with descriptions.";
        }
    label_32:
        if(z) {
            accessibilityNodeInfoCompat0.recycle();
            return "View has a description and is not actionable, but has no actionable ancestor.";
        }
        accessibilityNodeInfoCompat0.recycle();
        return null;
    }

    public static boolean getIgnored(View view0) {
    }

    public static String getIgnoredReasons(View view0) {
    }

    public static boolean getIsAccessibilityFocused(View view0) {
    }
}

