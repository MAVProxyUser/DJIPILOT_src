package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R.id;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.lang.ref.WeakReference;
import java.util.List;

public class AccessibilityDelegateCompat {
    static final class AccessibilityDelegateAdapter extends View.AccessibilityDelegate {
        final AccessibilityDelegateCompat WR;

        AccessibilityDelegateAdapter(AccessibilityDelegateCompat accessibilityDelegateCompat0) {
        }

        @Override  // android.view.View$AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        }

        @Override  // android.view.View$AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view0) {
        }

        @Override  // android.view.View$AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
            this.WR.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
        }

        @Override  // android.view.View$AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
        }

        @Override  // android.view.View$AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
            this.WR.onPopulateAccessibilityEvent(view0, accessibilityEvent0);
        }

        @Override  // android.view.View$AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
        }

        @Override  // android.view.View$AccessibilityDelegate
        public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        }

        @Override  // android.view.View$AccessibilityDelegate
        public void sendAccessibilityEvent(View view0, int v) {
        }

        @Override  // android.view.View$AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view0, AccessibilityEvent accessibilityEvent0) {
        }
    }

    private static final View.AccessibilityDelegate DEFAULT_DELEGATE;
    private final View.AccessibilityDelegate mBridge;
    private final View.AccessibilityDelegate mOriginalDelegate;

    static {
    }

    public AccessibilityDelegateCompat() {
    }

    public AccessibilityDelegateCompat(View.AccessibilityDelegate view$AccessibilityDelegate0) {
        this.mOriginalDelegate = view$AccessibilityDelegate0;
        this.mBridge = new AccessibilityDelegateAdapter(this);
    }

    public boolean dispatchPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
    }

    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view0) {
    }

    static List getActionList(View view0) {
    }

    View.AccessibilityDelegate getBridge() {
    }

    private boolean isSpanStillValid(ClickableSpan clickableSpan0, View view0) {
    }

    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
    }

    public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    public void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup0, view0, accessibilityEvent0);
    }

    public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
    }

    private boolean performClickableSpanAction(int v, View view0) {
        SparseArray sparseArray0 = (SparseArray)view0.getTag(id.tag_accessibility_clickable_spans);
        if(sparseArray0 != null) {
            WeakReference weakReference0 = (WeakReference)sparseArray0.get(v);
            if(weakReference0 != null) {
                ClickableSpan clickableSpan0 = (ClickableSpan)weakReference0.get();
                if(this.isSpanStillValid(clickableSpan0, view0)) {
                    clickableSpan0.onClick(view0);
                    return true;
                }
            }
        }
        return false;
    }

    public void sendAccessibilityEvent(View view0, int v) {
    }

    public void sendAccessibilityEventUnchecked(View view0, AccessibilityEvent accessibilityEvent0) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(view0, accessibilityEvent0);
    }
}

