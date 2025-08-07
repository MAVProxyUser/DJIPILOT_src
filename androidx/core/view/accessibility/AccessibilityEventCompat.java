package androidx.core.view.accessibility;

import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityRecord;

public final class AccessibilityEventCompat {
    public static final int CONTENT_CHANGE_TYPE_CONTENT_DESCRIPTION;
    public static final int CONTENT_CHANGE_TYPE_PANE_APPEARED;
    public static final int CONTENT_CHANGE_TYPE_PANE_DISAPPEARED;
    public static final int CONTENT_CHANGE_TYPE_PANE_TITLE;
    public static final int CONTENT_CHANGE_TYPE_SUBTREE;
    public static final int CONTENT_CHANGE_TYPE_TEXT;
    public static final int CONTENT_CHANGE_TYPE_UNDEFINED;
    public static final int TYPES_ALL_MASK;
    public static final int TYPE_ANNOUNCEMENT;
    public static final int TYPE_ASSIST_READING_CONTEXT;
    public static final int TYPE_GESTURE_DETECTION_END;
    public static final int TYPE_GESTURE_DETECTION_START;
    public static final int TYPE_TOUCH_EXPLORATION_GESTURE_END;
    public static final int TYPE_TOUCH_EXPLORATION_GESTURE_START;
    public static final int TYPE_TOUCH_INTERACTION_END;
    public static final int TYPE_TOUCH_INTERACTION_START;
    public static final int TYPE_VIEW_ACCESSIBILITY_FOCUSED;
    public static final int TYPE_VIEW_ACCESSIBILITY_FOCUS_CLEARED;
    public static final int TYPE_VIEW_CONTEXT_CLICKED;
    public static final int TYPE_VIEW_HOVER_ENTER;
    public static final int TYPE_VIEW_HOVER_EXIT;
    public static final int TYPE_VIEW_SCROLLED;
    public static final int TYPE_VIEW_TEXT_SELECTION_CHANGED;
    public static final int TYPE_VIEW_TEXT_TRAVERSED_AT_MOVEMENT_GRANULARITY;
    public static final int TYPE_WINDOWS_CHANGED;
    public static final int TYPE_WINDOW_CONTENT_CHANGED;

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0, int v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0, int v) {
        if(Build.VERSION.SDK_INT >= 16) {
            accessibilityEvent0.setMovementGranularity(v);
        }
    }

    public static AccessibilityRecordCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0, int v) {
        if(Build.VERSION.SDK_INT >= 19) {
            accessibilityEvent0.setContentChangeTypes(v);
        }
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0) {
    }

    public static AccessibilityRecordCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0, int v) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityEvent accessibilityEvent0, AccessibilityRecordCompat accessibilityRecordCompat0) {
        accessibilityEvent0.appendRecord(((AccessibilityRecord)accessibilityRecordCompat0.ie()));
    }
}

