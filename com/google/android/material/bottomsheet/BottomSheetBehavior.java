package com.google.android.material.bottomsheet;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper.Callback;
import androidx.customview.widget.ViewDragHelper;
import java.lang.ref.WeakReference;
import java.util.Map;

public class BottomSheetBehavior extends Behavior {
    public static abstract class BottomSheetCallback {
        public abstract void onSlide(View arg1, float arg2);

        public abstract void onStateChanged(View arg1, int arg2);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        final int state;

        static {
        }

        public SavedState(Parcel parcel0) {
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        public SavedState(Parcelable parcelable0, int v) {
            super(parcelable0);
            this.state = v;
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.google.android.material.bottomsheet.BottomSheetBehavior.SavedState.1 implements Parcelable.ClassLoaderCreator {
            public SavedState createFromParcel(Parcel parcel0) {
            }

            public SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            public SavedState[] newArray(int v) {
                return new SavedState[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    class SettleRunnable implements Runnable {
        private final int targetState;
        private final View view;

        SettleRunnable(BottomSheetBehavior bottomSheetBehavior0, View view0, int v) {
        }

        @Override
        public void run() {
        }
    }

    public @interface State {
    }

    private static final float HIDE_FRICTION;
    private static final float HIDE_THRESHOLD;
    public static final int PEEK_HEIGHT_AUTO;
    public static final int STATE_COLLAPSED;
    public static final int STATE_DRAGGING;
    public static final int STATE_EXPANDED;
    public static final int STATE_HALF_EXPANDED;
    public static final int STATE_HIDDEN;
    public static final int STATE_SETTLING;
    int activePointerId;
    private BottomSheetCallback callback;
    int collapsedOffset;
    private final Callback dragCallback;
    private boolean fitToContents;
    int fitToContentsOffset;
    int halfExpandedOffset;
    boolean hideable;
    private boolean ignoreEvents;
    private Map importantForAccessibilityMap;
    private int initialY;
    private int lastNestedScrollDy;
    private int lastPeekHeight;
    private float maximumVelocity;
    private boolean nestedScrolled;
    WeakReference nestedScrollingChildRef;
    int parentHeight;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightMin;
    private boolean skipCollapsed;
    int state;
    boolean touchingScrollingChild;
    private VelocityTracker velocityTracker;
    ViewDragHelper viewDragHelper;
    WeakReference viewRef;

    public BottomSheetBehavior() {
    }

    public BottomSheetBehavior(Context context0, AttributeSet attributeSet0) {
    }

    static boolean access$000(BottomSheetBehavior bottomSheetBehavior0) {
    }

    static int access$100(BottomSheetBehavior bottomSheetBehavior0) {
        return bottomSheetBehavior0.getExpandedOffset();
    }

    private void calculateCollapsedOffset() {
    }

    void dispatchOnSlide(int v) {
    }

    View findScrollingChild(View view0) {
    }

    public static BottomSheetBehavior from(View view0) {
    }

    private int getExpandedOffset() {
    }

    public final int getPeekHeight() {
    }

    int getPeekHeightMin() {
    }

    public boolean getSkipCollapsed() {
    }

    public final int getState() {
        return this.state;
    }

    private float getYVelocity() {
    }

    public boolean isFitToContents() {
    }

    public boolean isHideable() {
        return this.hideable;
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout0, View view0, View view1, float f, float f1) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v, int v2) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, View view0, Parcelable parcelable0) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, View view0) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
    }

    private void reset() {
        this.activePointerId = -1;
        VelocityTracker velocityTracker0 = this.velocityTracker;
        if(velocityTracker0 != null) {
            velocityTracker0.recycle();
            this.velocityTracker = null;
        }
    }

    public void setBottomSheetCallback(BottomSheetCallback bottomSheetBehavior$BottomSheetCallback0) {
    }

    public void setFitToContents(boolean z) {
    }

    public void setHideable(boolean z) {
    }

    public final void setPeekHeight(int v) {
    }

    public void setSkipCollapsed(boolean z) {
    }

    public final void setState(int v) {

        class com.google.android.material.bottomsheet.BottomSheetBehavior.1 implements Runnable {
            final View val$child;
            final int val$finalState;

            com.google.android.material.bottomsheet.BottomSheetBehavior.1(BottomSheetBehavior bottomSheetBehavior0, View view0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    void setStateInternal(int v) {
    }

    boolean shouldHide(View view0, float f) {
    }

    void startSettlingAnimation(View view0, int v) {
    }

    private void updateImportantForAccessibility(boolean z) {
    }

    class com.google.android.material.bottomsheet.BottomSheetBehavior.2 extends Callback {
        com.google.android.material.bottomsheet.BottomSheetBehavior.2(BottomSheetBehavior bottomSheetBehavior0) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionHorizontal(View view0, int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionVertical(View view0, int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int getViewVerticalDragRange(View view0) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewDragStateChanged(int v) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewPositionChanged(View view0, int v, int v1, int v2, int v3) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewReleased(View view0, float f, float f1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public boolean tryCaptureView(View view0, int v) {
        }
    }

}

