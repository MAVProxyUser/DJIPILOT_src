package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewParentCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.ArrayList;
import java.util.List;

public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {
    class MyNodeProvider extends AccessibilityNodeProviderCompat {
        final ExploreByTouchHelper ads;

        MyNodeProvider(ExploreByTouchHelper exploreByTouchHelper0) {
        }

        @Override  // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public AccessibilityNodeInfoCompat Ccccc(int v) {
        }

        @Override  // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public AccessibilityNodeInfoCompat Mmmmmmmmmm(int v) {
        }

        @Override  // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public boolean performAction(int v, int v1, Bundle bundle0) {
            return this.ads.performAction(v, v1, bundle0);
        }
    }

    private static final String DEFAULT_CLASS_NAME;
    public static final int HOST_ID;
    public static final int INVALID_ID;
    private static final Rect INVALID_PARENT_BOUNDS;
    private static final BoundsAdapter NODE_ADAPTER;
    private static final CollectionAdapter SPARSE_VALUES_ADAPTER;
    int mAccessibilityFocusedVirtualViewId;
    private final View mHost;
    public int mHoveredVirtualViewId;
    int mKeyboardFocusedVirtualViewId;
    private final AccessibilityManager mManager;
    private MyNodeProvider mNodeProvider;
    private final int[] mTempGlobalRect;
    private final Rect mTempParentRect;
    private final Rect mTempScreenRect;
    private final Rect mTempVisibleRect;

    static {
    }

    public ExploreByTouchHelper(View view0) {
    }

    private boolean clearAccessibilityFocus(int v) {
    }

    public final boolean clearKeyboardFocusForVirtualView(int v) {
    }

    private boolean clickKeyboardFocusedVirtualView() {
    }

    private AccessibilityEvent createEvent(int v, int v1) {
    }

    private AccessibilityEvent createEventForChild(int v, int v1) {
    }

    private AccessibilityEvent createEventForHost(int v) {
    }

    private AccessibilityNodeInfoCompat createNodeForChild(int v) {
    }

    private AccessibilityNodeInfoCompat createNodeForHost() {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0 = AccessibilityNodeInfoCompat.QQOO(this.mHost);
        ViewCompat.onInitializeAccessibilityNodeInfo(this.mHost, accessibilityNodeInfoCompat0);
        ArrayList arrayList0 = new ArrayList();
        this.getVisibleVirtualViews(arrayList0);
        if(accessibilityNodeInfoCompat0.getChildCount() > 0 && arrayList0.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int v1 = arrayList0.size();
        for(int v = 0; v < v1; ++v) {
            int v2 = (int)(((Integer)arrayList0.get(v)));
            accessibilityNodeInfoCompat0.addChild(this.mHost, v2);
        }
        return accessibilityNodeInfoCompat0;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent0) {
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent0) {
    }

    public final int getAccessibilityFocusedVirtualViewId() {
    }

    @Override  // androidx.core.view.AccessibilityDelegateCompat
    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view0) {
        if(this.mNodeProvider == null) {
            this.mNodeProvider = new MyNodeProvider(this);
        }
        return this.mNodeProvider;
    }

    private SparseArrayCompat getAllNodes() {
    }

    private void getBoundsInParent(int v, Rect rect0) {
    }

    public int getFocusedVirtualView() {
    }

    public final int getKeyboardFocusedVirtualViewId() {
    }

    protected abstract int getVirtualViewAt(float arg1, float arg2);

    protected abstract void getVisibleVirtualViews(List arg1);

    private static Rect guessPreviouslyFocusedRect(View view0, int v, Rect rect0) {
    }

    public final void invalidateRoot() {
    }

    public final void invalidateVirtualView(int v) {
    }

    public final void invalidateVirtualView(int v, int v1) {
    }

    private boolean isVisibleToUser(Rect rect0) {
    }

    private static int keyToDirection(int v) {
    }

    private boolean moveFocus(int v, Rect rect0) {
    }

    AccessibilityNodeInfoCompat obtainAccessibilityNodeInfo(int v) {
    }

    public final void onFocusChanged(boolean z, int v, Rect rect0) {
    }

    @Override  // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    protected abstract boolean onPerformActionForVirtualView(int arg1, int arg2, Bundle arg3);

    protected void onPopulateEventForHost(AccessibilityEvent accessibilityEvent0) {
    }

    protected void onPopulateEventForVirtualView(int v, AccessibilityEvent accessibilityEvent0) {
    }

    protected void onPopulateNodeForHost(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    protected abstract void onPopulateNodeForVirtualView(int arg1, AccessibilityNodeInfoCompat arg2);

    protected void onVirtualViewKeyboardFocusChanged(int v, boolean z) {
    }

    boolean performAction(int v, int v1, Bundle bundle0) {
    }

    private boolean performActionForChild(int v, int v1, Bundle bundle0) {
        switch(v1) {
            case 1: {
                return this.requestKeyboardFocusForVirtualView(v);
            }
            case 2: {
                return this.clearKeyboardFocusForVirtualView(v);
            }
            case 0x40: {
                return this.requestAccessibilityFocus(v);
            }
            case 0x80: {
                return this.clearAccessibilityFocus(v);
            }
            default: {
                return this.onPerformActionForVirtualView(v, v1, bundle0);
            }
        }
    }

    private boolean performActionForHost(int v, Bundle bundle0) {
    }

    private boolean requestAccessibilityFocus(int v) {
    }

    public final boolean requestKeyboardFocusForVirtualView(int v) {
    }

    public final boolean sendEventForVirtualView(int v, int v1) {
        if(v != 0x80000000 && (this.mManager.isEnabled())) {
            ViewParent viewParent0 = this.mHost.getParent();
            if(viewParent0 == null) {
                return false;
            }
            AccessibilityEvent accessibilityEvent0 = this.createEvent(v, v1);
            return ViewParentCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewParent0, this.mHost, accessibilityEvent0);
        }
        return false;
    }

    public void updateHoveredVirtualView(int v) {
        int v1 = this.mHoveredVirtualViewId;
        if(v1 == v) {
            return;
        }
        this.mHoveredVirtualViewId = v;
        this.sendEventForVirtualView(v, 0x80);
        this.sendEventForVirtualView(v1, 0x100);
    }

    final class androidx.customview.widget.ExploreByTouchHelper.1 implements BoundsAdapter {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, Rect rect0) {
        }

        @Override  // androidx.customview.widget.FocusStrategy$BoundsAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Rect rect0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AccessibilityNodeInfoCompat)object0), rect0);
        }
    }


    final class androidx.customview.widget.ExploreByTouchHelper.2 implements CollectionAdapter {
        @Override  // androidx.customview.widget.FocusStrategy$CollectionAdapter
        public int Wwww(Object object0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArrayCompat sparseArrayCompat0) {
        }

        public AccessibilityNodeInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArrayCompat sparseArrayCompat0, int v) {
        }

        @Override  // androidx.customview.widget.FocusStrategy$CollectionAdapter
        public Object get(Object object0, int v) {
        }
    }

}

