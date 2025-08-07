package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.BaseSavedState;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;

public class NestedScrollView extends FrameLayout implements NestedScrollingChild3, NestedScrollingParent3, ScrollingView {
    static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
            super.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
            accessibilityEvent0.setClassName(ScrollView.class.getName());
            accessibilityEvent0.setScrollable(((NestedScrollView)view0).getScrollRange() > 0);
            accessibilityEvent0.setScrollX(((NestedScrollView)view0).getScrollX());
            accessibilityEvent0.setScrollY(((NestedScrollView)view0).getScrollY());
            AccessibilityRecordCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(accessibilityEvent0, ((NestedScrollView)view0).getScrollX());
            AccessibilityRecordCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(accessibilityEvent0, ((NestedScrollView)view0).getScrollRange());
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
            if(super.performAccessibilityAction(view0, v, bundle0)) {
                return true;
            }
            if(!((NestedScrollView)view0).isEnabled()) {
                return false;
            }
            switch(v) {
                case 0x2000: 
                case 0x1020038: {
                    break;
                }
                case 0x1000: 
                case 0x102003A: {
                    int v1 = ((NestedScrollView)view0).getHeight() - ((NestedScrollView)view0).getPaddingBottom() - ((NestedScrollView)view0).getPaddingTop();
                    int v2 = Math.min(((NestedScrollView)view0).getScrollY() + v1, ((NestedScrollView)view0).getScrollRange());
                    if(v2 != ((NestedScrollView)view0).getScrollY()) {
                        ((NestedScrollView)view0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, v2, true);
                        return true;
                    }
                    return false;
                }
                default: {
                    return false;
                }
            }
            int v3 = ((NestedScrollView)view0).getHeight() - ((NestedScrollView)view0).getPaddingBottom() - ((NestedScrollView)view0).getPaddingTop();
            int v4 = Math.max(((NestedScrollView)view0).getScrollY() - v3, 0);
            if(v4 != ((NestedScrollView)view0).getScrollY()) {
                ((NestedScrollView)view0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, v4, true);
                return true;
            }
            return false;
        }
    }

    public interface OnScrollChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NestedScrollView arg1, int arg2, int arg3, int arg4, int arg5);
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        public int acB;

        static {
        }

        SavedState(Parcel parcel0) {
        }

        SavedState(Parcelable parcelable0) {
        }

        @Override
        public String toString() {
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        class androidx.core.widget.NestedScrollView.SavedState.1 implements Parcelable.Creator {
            public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwww(parcel0);
            }

            public SavedState[] k(int v) {
                return new SavedState[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final int INVALID_POINTER;
    private static final String TAG;
    private OnScrollChangeListener acA;
    static final int acc;
    static final float acd;
    private static final int ace;
    private long acf;
    private OverScroller acg;
    private EdgeEffect ach;
    private EdgeEffect aci;
    private int acj;
    private boolean ack;
    private boolean acm;
    private View acn;
    private boolean aco;
    private boolean acp;
    private boolean acq;
    private int acr;
    private int acs;
    private int act;
    private int acu;
    private SavedState acv;
    private static final AccessibilityDelegate acw;
    private static final int[] acx;
    private final NestedScrollingChildHelper acy;
    private float acz;
    private final NestedScrollingParentHelper ky;
    private final int[] mScrollConsumed;
    private final int[] mScrollOffset;
    private final Rect mTempRect;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private int pb;

    static {
    }

    public NestedScrollView(Context context0) {
    }

    public NestedScrollView(Context context0, AttributeSet attributeSet0) {
    }

    public NestedScrollView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void IIllllllll(boolean z) {
    }

    private boolean Kk(int v, int v1) {
    }

    private void Ssssssss(View view0) {
    }

    private boolean Sssssssss(View view0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionIndex();
        if(motionEvent0.getPointerId(v) == this.pb) {
            int v1 = v == 0 ? 1 : 0;
            this.acj = (int)motionEvent0.getY(v1);
            this.pb = motionEvent0.getPointerId(v1);
            VelocityTracker velocityTracker0 = this.mVelocityTracker;
            if(velocityTracker0 != null) {
                velocityTracker0.clear();
            }
        }
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int[] arr_v) {
        int v2 = this.getScrollY();
        this.scrollBy(0, v);
        int v3 = this.getScrollY() - v2;
        if(arr_v != null) {
            arr_v[1] += v3;
        }
        this.acy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, v3, 0, v - v3, null, v1, arr_v);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, boolean z) {
    }

    @Override  // androidx.core.view.NestedScrollingChild3
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int[] arr_v, int v4, int[] arr_v1) {
    }

    @Override  // androidx.core.view.NestedScrollingParent3
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, boolean z) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public boolean arrowScroll(int v) {
    }

    private static int clamp(int v, int v1, int v2) {
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override  // android.view.View
    public void computeScroll() {
    }

    protected int computeScrollDeltaToGetChildRectOnScreen(Rect rect0) {
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeVerticalScrollOffset() {
    }

    @Override  // androidx.core.view.ScrollingView, android.view.View
    public int computeVerticalScrollRange() {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        return (super.dispatchKeyEvent(keyEvent0)) || (this.executeKeyEvent(keyEvent0));
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f1, boolean z) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f1) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1, int v2) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v, int v4) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    public boolean executeKeyEvent(KeyEvent keyEvent0) {
    }

    public void fling(int v) {
        if(this.getChildCount() > 0) {
            this.acg.fling(this.getScrollX(), this.getScrollY(), 0, v, 0, 0, 0x80000000, 0x7FFFFFFF, 0, 0);
            this.IIllllllll(true);
        }
    }

    public boolean fullScroll(int v) {
    }

    @Override  // android.view.View
    protected float getBottomFadingEdgeStrength() {
    }

    public int getMaxScrollAmount() {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.ky.getNestedScrollAxes();
    }

    int getScrollRange() {
    }

    @Override  // android.view.View
    protected float getTopFadingEdgeStrength() {
    }

    private float getVerticalScrollFactorCompat() {
        if(this.acz == 0.0f) {
            TypedValue typedValue0 = new TypedValue();
            Context context0 = this.getContext();
            if(context0.getTheme().resolveAttribute(0x101004D, typedValue0, true)) {
                this.acz = typedValue0.getDimension(context0.getResources().getDisplayMetrics());
                return this.acz;
            }
            throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
        }
        return this.acz;
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int v) {
    }

    private void iA() {
    }

    private boolean iB() {
    }

    private void iC() {
        VelocityTracker velocityTracker0 = this.mVelocityTracker;
        if(velocityTracker0 == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
            return;
        }
        velocityTracker0.clear();
    }

    private void iD() {
    }

    private void iE() {
    }

    private void iF() {
        this.acg.abortAnimation();
        this.stopNestedScroll(1);
    }

    private void iG() {
    }

    private void iH() {
    }

    public boolean isFillViewport() {
        return this.acp;
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
    }

    public boolean isSmoothScrollingEnabled() {
    }

    @Override  // android.view.ViewGroup
    protected void measureChild(View view0, int v, int v1) {
    }

    @Override  // android.view.ViewGroup
    protected void measureChildWithMargins(View view0, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
    }

    @Override  // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view0, float f, float f1) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v, int v2) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v3, v4, null);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view0, View view1, int v) {
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view0, View view1, int v, int v1) {
    }

    @Override  // android.view.View
    protected void onOverScrolled(int v, int v1, boolean z, boolean z1) {
        super.scrollTo(v, v1);
    }

    @Override  // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int v, Rect rect0) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.acv = (SavedState)parcelable0;
        this.requestLayout();
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    protected void onScrollChanged(int v, int v1, int v2, int v3) {
        super.onScrollChanged(v, v1, v2, v3);
        OnScrollChangeListener nestedScrollView$OnScrollChangeListener0 = this.acA;
        if(nestedScrollView$OnScrollChangeListener0 != null) {
            nestedScrollView$OnScrollChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v, v1, v2, v3);
        }
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        View view0 = this.findFocus();
        if(view0 != null && this != view0 && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 0, v3))) {
            view0.getDrawingRect(this.mTempRect);
            this.offsetDescendantRectToMyCoords(view0, this.mTempRect);
            this.sometimesNaive(this.computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view0, View view1, int v) {
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view0, View view1, int v, int v1) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view0) {
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view0, int v) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public boolean pageScroll(int v) {
        int v1 = this.getHeight();
        if(v == 130) {
            this.mTempRect.top = this.getScrollY() + v1;
            int v2 = this.getChildCount();
            if(v2 > 0) {
                View view0 = this.getChildAt(v2 - 1);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
                int v3 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin + this.getPaddingBottom();
                if(this.mTempRect.top + v1 > v3) {
                    this.mTempRect.top = v3 - v1;
                }
            }
        }
        else {
            this.mTempRect.top = this.getScrollY() - v1;
            if(this.mTempRect.top < 0) {
                this.mTempRect.top = 0;
            }
        }
        this.mTempRect.bottom = this.mTempRect.top + v1;
        return this.Wwwwwwwwwwwwwwwwwwwwwwwww(v, this.mTempRect.top, this.mTempRect.bottom);
    }

    @Override  // android.view.ViewGroup
    public void requestChildFocus(View view0, View view1) {
        if(this.ack) {
            this.acn = view1;
        }
        else {
            this.Ssssssss(view1);
        }
        super.requestChildFocus(view0, view1);
    }

    @Override  // android.view.ViewGroup
    public boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.ack = true;
        super.requestLayout();
    }

    @Override  // android.view.View
    public void scrollTo(int v, int v1) {
    }

    public void setFillViewport(boolean z) {
        if(z != this.acp) {
            this.acp = z;
            this.requestLayout();
        }
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.acy.setNestedScrollingEnabled(z);
    }

    public void setOnScrollChangeListener(OnScrollChangeListener nestedScrollView$OnScrollChangeListener0) {
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.acq = z;
    }

    @Override  // android.widget.FrameLayout
    public boolean shouldDelayChildPressedState() {
    }

    public final void smoothScrollBy(int v, int v1) {
    }

    public final void smoothScrollTo(int v, int v1) {
    }

    private void sometimesNaive(int v) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int v) {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int v, int v1) {
    }

    @Override  // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
    }

    @Override  // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int v) {
    }
}

