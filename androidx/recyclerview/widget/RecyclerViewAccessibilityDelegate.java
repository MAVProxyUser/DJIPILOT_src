package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

public class RecyclerViewAccessibilityDelegate extends AccessibilityDelegateCompat {
    public static class ItemDelegate extends AccessibilityDelegateCompat {
        final RecyclerViewAccessibilityDelegate aHG;

        public ItemDelegate(RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate0) {
            this.aHG = recyclerViewAccessibilityDelegate0;
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
            if(super.performAccessibilityAction(view0, v, bundle0)) {
                return true;
            }
            return (this.aHG.shouldIgnore()) || this.aHG.mRecyclerView.getLayoutManager() == null ? false : this.aHG.mRecyclerView.getLayoutManager().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, v, bundle0);
        }
    }

    final AccessibilityDelegateCompat aHF;
    final RecyclerView mRecyclerView;

    public RecyclerViewAccessibilityDelegate(RecyclerView recyclerView0) {
    }

    @Override  // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    @Override  // androidx.core.view.AccessibilityDelegateCompat
    public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
    }

    public AccessibilityDelegateCompat pf() {
    }

    boolean shouldIgnore() {
    }
}

