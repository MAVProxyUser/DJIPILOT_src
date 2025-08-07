package com.google.android.material.appbar;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.Interpolator;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R.attr;
import java.lang.ref.WeakReference;
import java.util.List;

public class AppBarLayout extends LinearLayout {
    public static class BaseBehavior extends HeaderBehavior {
        public static abstract class BaseDragCallback {
            public abstract boolean canDrag(AppBarLayout arg1);
        }

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator CREATOR;
            boolean firstVisibleChildAtMinimumHeight;
            int firstVisibleChildIndex;
            float firstVisibleChildPercentageShown;

            static {
            }

            public SavedState(Parcel parcel0, ClassLoader classLoader0) {
                super(parcel0, classLoader0);
                this.firstVisibleChildIndex = parcel0.readInt();
                this.firstVisibleChildPercentageShown = parcel0.readFloat();
                this.firstVisibleChildAtMinimumHeight = parcel0.readByte() != 0;
            }

            public SavedState(Parcelable parcelable0) {
            }

            @Override  // androidx.customview.view.AbsSavedState
            public void writeToParcel(Parcel parcel0, int v) {
            }

            final class com.google.android.material.appbar.AppBarLayout.BaseBehavior.SavedState.1 implements Parcelable.ClassLoaderCreator {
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
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                    return this.newArray(v);
                }
            }

        }

        private static final int INVALID_POSITION;
        private static final int MAX_OFFSET_ANIMATION_DURATION;
        private WeakReference lastNestedScrollingChildRef;
        private int lastStartedType;
        private ValueAnimator offsetAnimator;
        private int offsetDelta;
        private int offsetToChildIndexOnLayout;
        private boolean offsetToChildIndexOnLayoutIsMinHeight;
        private float offsetToChildIndexOnLayoutPerc;
        private BaseDragCallback onDragCallback;

        public BaseBehavior() {
        }

        public BaseBehavior(Context context0, AttributeSet attributeSet0) {
        }

        static int access$000(BaseBehavior appBarLayout$BaseBehavior0) {
        }

        private void animateOffsetTo(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, float f) {
            int v1 = Math.abs(this.getTopBottomOffsetForScrollingSibling() - v);
            float f1 = Math.abs(f);
            this.animateOffsetWithDuration(coordinatorLayout0, appBarLayout0, v, (f1 > 0.0f ? Math.round(((float)v1) / f1 * 1000.0f) * 3 : ((int)((((float)v1) / ((float)appBarLayout0.getHeight()) + 1.0f) * 150.0f))));
        }

        private void animateOffsetWithDuration(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1) {

            class com.google.android.material.appbar.AppBarLayout.BaseBehavior.1 implements ValueAnimator.AnimatorUpdateListener {
                final AppBarLayout val$child;
                final CoordinatorLayout val$coordinatorLayout;

                com.google.android.material.appbar.AppBarLayout.BaseBehavior.1(BaseBehavior appBarLayout$BaseBehavior0, CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
                }

                @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                }
            }

        }

        @Override  // com.google.android.material.appbar.HeaderBehavior
        boolean canDragView(View view0) {
        }

        boolean canDragView(AppBarLayout appBarLayout0) {
            BaseDragCallback appBarLayout$BaseBehavior$BaseDragCallback0 = this.onDragCallback;
            if(appBarLayout$BaseBehavior$BaseDragCallback0 != null) {
                return appBarLayout$BaseBehavior$BaseDragCallback0.canDrag(appBarLayout0);
            }
            WeakReference weakReference0 = this.lastNestedScrollingChildRef;
            if(weakReference0 != null) {
                View view0 = (View)weakReference0.get();
                return view0 != null && (view0.isShown()) && !view0.canScrollVertically(-1);
            }
            return true;
        }

        private boolean canScrollChildren(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0) {
            return (appBarLayout0.hasScrollableChildren()) && coordinatorLayout0.getHeight() - view0.getHeight() <= appBarLayout0.getHeight();
        }

        private static boolean checkFlag(int v, int v1) {
        }

        private View findFirstScrollingChild(CoordinatorLayout coordinatorLayout0) {
        }

        private static View getAppBarChildOnOffset(AppBarLayout appBarLayout0, int v) {
        }

        private int getChildIndexOnOffset(AppBarLayout appBarLayout0, int v) {
            int v1 = appBarLayout0.getChildCount();
            for(int v2 = 0; v2 < v1; ++v2) {
                View view0 = appBarLayout0.getChildAt(v2);
                int v3 = view0.getTop();
                int v4 = view0.getBottom();
                LayoutParams appBarLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                if(BaseBehavior.checkFlag(appBarLayout$LayoutParams0.getScrollFlags(), 0x20)) {
                    v3 -= appBarLayout$LayoutParams0.topMargin;
                    v4 += appBarLayout$LayoutParams0.bottomMargin;
                }
                if(v3 <= -v && v4 >= -v) {
                    return v2;
                }
            }
            return -1;
        }

        @Override  // com.google.android.material.appbar.HeaderBehavior
        int getMaxDragOffset(View view0) {
        }

        int getMaxDragOffset(AppBarLayout appBarLayout0) {
        }

        @Override  // com.google.android.material.appbar.HeaderBehavior
        int getScrollRangeForDragFling(View view0) {
            return this.getScrollRangeForDragFling(((AppBarLayout)view0));
        }

        int getScrollRangeForDragFling(AppBarLayout appBarLayout0) {
        }

        @Override  // com.google.android.material.appbar.HeaderBehavior
        int getTopBottomOffsetForScrollingSibling() {
        }

        private int interpolateOffset(AppBarLayout appBarLayout0, int v) {
        }

        boolean isOffsetAnimatorRunning() {
        }

        @Override  // com.google.android.material.appbar.HeaderBehavior
        void onFlingFinished(CoordinatorLayout coordinatorLayout0, View view0) {
            this.onFlingFinished(coordinatorLayout0, ((AppBarLayout)view0));
        }

        void onFlingFinished(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
            this.snapToChildIfNeeded(coordinatorLayout0, appBarLayout0);
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
        }

        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1, int v2, int v3) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v, int v2) {
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int[] arr_v, int v2) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4) {
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int v2, int v3, int v4) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, View view0, Parcelable parcelable0) {
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, Parcelable parcelable0) {
            if((parcelable0 instanceof SavedState)) {
                super.onRestoreInstanceState(coordinatorLayout0, appBarLayout0, ((SavedState)parcelable0).getSuperState());
                this.offsetToChildIndexOnLayout = ((SavedState)parcelable0).firstVisibleChildIndex;
                this.offsetToChildIndexOnLayoutPerc = ((SavedState)parcelable0).firstVisibleChildPercentageShown;
                this.offsetToChildIndexOnLayoutIsMinHeight = ((SavedState)parcelable0).firstVisibleChildAtMinimumHeight;
                return;
            }
            super.onRestoreInstanceState(coordinatorLayout0, appBarLayout0, parcelable0);
            this.offsetToChildIndexOnLayout = -1;
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, View view0) {
            return this.onSaveInstanceState(coordinatorLayout0, ((AppBarLayout)view0));
        }

        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, View view1, int v, int v1) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v) {
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v) {
        }

        public void setDragCallback(BaseDragCallback appBarLayout$BaseBehavior$BaseDragCallback0) {
        }

        @Override  // com.google.android.material.appbar.HeaderBehavior
        int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2) {
        }

        int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1, int v2) {
        }

        private boolean shouldJumpElevationState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
        }

        private void snapToChildIfNeeded(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
        }

        private void stopNestedScrollIfNeeded(int v, AppBarLayout appBarLayout0, View view0, int v1) {
            if(v1 == 1) {
                int v2 = this.getTopBottomOffsetForScrollingSibling();
                if(v < 0 && v2 == 0 || v > 0 && v2 == -appBarLayout0.getDownNestedScrollRange()) {
                    ViewCompat.Wwwwwwwwwwwwwwwwwww(view0, 1);
                }
            }
        }

        private void updateAppBarLayoutDrawableState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1, boolean z) {
            boolean z1;
            View view0 = BaseBehavior.getAppBarChildOnOffset(appBarLayout0, v);
            if(view0 != null) {
                int v2 = ((LayoutParams)view0.getLayoutParams()).getScrollFlags();
                if((v2 & 1) == 0) {
                    z1 = false;
                }
                else {
                    int v3 = ViewCompat.Kkkkk(view0);
                    if(v1 <= 0 || (v2 & 12) == 0) {
                        z1 = (v2 & 2) != 0 && -v >= view0.getBottom() - v3 - appBarLayout0.getTopInset();
                    }
                    else if(-v >= view0.getBottom() - v3 - appBarLayout0.getTopInset()) {
                        z1 = true;
                    }
                    else {
                        z1 = false;
                    }
                }
                if(appBarLayout0.isLiftOnScroll()) {
                    View view1 = this.findFirstScrollingChild(coordinatorLayout0);
                    if(view1 != null) {
                        z1 = view1.getScrollY() > 0;
                    }
                }
                boolean z2 = appBarLayout0.setLiftedState(z1);
                if(Build.VERSION.SDK_INT >= 11 && ((z) || (z2) && (this.shouldJumpElevationState(coordinatorLayout0, appBarLayout0)))) {
                    appBarLayout0.jumpDrawablesToCurrentState();
                }
            }
        }
    }

    public interface BaseOnOffsetChangedListener {
        void onOffsetChanged(AppBarLayout arg1, int arg2);
    }

    public static class Behavior extends BaseBehavior {
        public static abstract class DragCallback extends BaseDragCallback {
        }

        public Behavior() {
        }

        public Behavior(Context context0, AttributeSet attributeSet0) {
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public int getLeftAndRightOffset() {
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1, int v2, int v3) {
            return super.onMeasureChild(coordinatorLayout0, appBarLayout0, v, v1, v2, v3);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int[] arr_v, int v2) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int v2, int v3, int v4) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, Parcelable parcelable0) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, View view1, int v, int v1) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void setDragCallback(BaseDragCallback appBarLayout$BaseBehavior$BaseDragCallback0) {
            super.setDragCallback(appBarLayout$BaseBehavior$BaseDragCallback0);
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public boolean setLeftAndRightOffset(int v) {
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public boolean setTopAndBottomOffset(int v) {
            return super.setTopAndBottomOffset(v);
        }
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {
        public @interface ScrollFlags {
        }

        static final int COLLAPSIBLE_FLAGS;
        static final int FLAG_QUICK_RETURN;
        static final int FLAG_SNAP;
        public static final int SCROLL_FLAG_ENTER_ALWAYS;
        public static final int SCROLL_FLAG_ENTER_ALWAYS_COLLAPSED;
        public static final int SCROLL_FLAG_EXIT_UNTIL_COLLAPSED;
        public static final int SCROLL_FLAG_SCROLL;
        public static final int SCROLL_FLAG_SNAP;
        public static final int SCROLL_FLAG_SNAP_MARGINS;
        int scrollFlags;
        Interpolator scrollInterpolator;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(int v, int v1, float f) {
            super(v, v1, f);
            this.scrollFlags = 1;
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(LinearLayout.LayoutParams linearLayout$LayoutParams0) {
        }

        public LayoutParams(LayoutParams appBarLayout$LayoutParams0) {
        }

        public int getScrollFlags() {
        }

        public Interpolator getScrollInterpolator() {
        }

        boolean isCollapsible() {
        }

        public void setScrollFlags(int v) {
        }

        public void setScrollInterpolator(Interpolator interpolator0) {
        }
    }

    public interface OnOffsetChangedListener extends BaseOnOffsetChangedListener {
        @Override  // com.google.android.material.appbar.AppBarLayout$BaseOnOffsetChangedListener
        void onOffsetChanged(AppBarLayout arg1, int arg2);
    }

    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context0, AttributeSet attributeSet0) {
        }

        @Override  // com.google.android.material.appbar.HeaderScrollingViewBehavior
        View findFirstDependency(List list0) {
        }

        AppBarLayout findFirstDependency(List list0) {
        }

        private static int getAppBarLayoutOffset(AppBarLayout appBarLayout0) {
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public int getLeftAndRightOffset() {
        }

        @Override  // com.google.android.material.appbar.HeaderScrollingViewBehavior
        float getOverlapRatioForOffset(View view0) {
        }

        @Override  // com.google.android.material.appbar.HeaderScrollingViewBehavior
        int getScrollRange(View view0) {
            return (view0 instanceof AppBarLayout) ? ((AppBarLayout)view0).getTotalScrollRange() : super.getScrollRange(view0);
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public int getTopAndBottomOffset() {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        }

        private void offsetChildAsNeeded(View view0, View view1) {
            androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior coordinatorLayout$Behavior0 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams)view1.getLayoutParams()).getBehavior();
            if((coordinatorLayout$Behavior0 instanceof BaseBehavior)) {
                ViewCompat.Wwwwwwwwwwwwwwwww(view0, view1.getBottom() - view0.getTop() + BaseBehavior.access$000(((BaseBehavior)coordinatorLayout$Behavior0)) + this.getVerticalLayoutGap() - this.getOverlapPixelsForOffset(view1));
            }
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        }

        @Override  // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0, boolean z) {
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public boolean setLeftAndRightOffset(int v) {
        }

        @Override  // com.google.android.material.appbar.ViewOffsetBehavior
        public boolean setTopAndBottomOffset(int v) {
        }

        private void updateLiftedStateIfNeeded(View view0, View view1) {
        }
    }

    private static final int INVALID_SCROLL_RANGE;
    static final int PENDING_ACTION_ANIMATE_ENABLED;
    static final int PENDING_ACTION_COLLAPSED;
    static final int PENDING_ACTION_EXPANDED;
    static final int PENDING_ACTION_FORCE;
    static final int PENDING_ACTION_NONE;
    private int downPreScrollRange;
    private int downScrollRange;
    private boolean haveChildWithInterpolator;
    private WindowInsetsCompat lastInsets;
    private boolean liftOnScroll;
    private boolean liftable;
    private boolean liftableOverride;
    private boolean lifted;
    private List listeners;
    private int pendingAction;
    private int[] tmpStatesArray;
    private int totalScrollRange;

    public AppBarLayout(Context context0) {
    }

    public AppBarLayout(Context context0, AttributeSet attributeSet0) {

        class com.google.android.material.appbar.AppBarLayout.1 implements OnApplyWindowInsetsListener {
            com.google.android.material.appbar.AppBarLayout.1(AppBarLayout appBarLayout0) {
            }

            @Override  // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
            }
        }

    }

    public void addOnOffsetChangedListener(BaseOnOffsetChangedListener appBarLayout$BaseOnOffsetChangedListener0) {
    }

    public void addOnOffsetChangedListener(OnOffsetChangedListener appBarLayout$OnOffsetChangedListener0) {
    }

    @Override  // android.widget.LinearLayout
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    void dispatchOffsetUpdates(int v) {
        List list0 = this.listeners;
        if(list0 != null) {
            int v2 = list0.size();
            for(int v1 = 0; v1 < v2; ++v1) {
                BaseOnOffsetChangedListener appBarLayout$BaseOnOffsetChangedListener0 = (BaseOnOffsetChangedListener)this.listeners.get(v1);
                if(appBarLayout$BaseOnOffsetChangedListener0 != null) {
                    appBarLayout$BaseOnOffsetChangedListener0.onOffsetChanged(this, v);
                }
            }
        }
    }

    @Override  // android.widget.LinearLayout
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return this.generateDefaultLayoutParams();
    }

    @Override  // android.widget.LinearLayout
    protected LinearLayout.LayoutParams generateDefaultLayoutParams() {
    }

    protected LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.widget.LinearLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.LinearLayout
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.widget.LinearLayout
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.widget.LinearLayout
    protected LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return this.generateLayoutParams(viewGroup$LayoutParams0);
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    int getDownNestedPreScrollRange() {
    }

    int getDownNestedScrollRange() {
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
    }

    int getPendingAction() {
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
    }

    public final int getTotalScrollRange() {
    }

    int getUpNestedPreScrollRange() {
    }

    boolean hasChildWithInterpolator() {
    }

    private boolean hasCollapsibleChild() {
    }

    boolean hasScrollableChildren() {
    }

    private void invalidateScrollRanges() {
    }

    public boolean isLiftOnScroll() {
    }

    @Override  // android.view.ViewGroup
    protected int[] onCreateDrawableState(int v) {
        if(this.tmpStatesArray == null) {
            this.tmpStatesArray = new int[4];
        }
        int[] arr_v = this.tmpStatesArray;
        int[] arr_v1 = super.onCreateDrawableState(v + arr_v.length);
        arr_v[0] = this.liftable ? attr.state_liftable : 0x80FBFB67;
        arr_v[1] = !this.liftable || !this.lifted ? 0x80FBFB66 : attr.state_lifted;
        arr_v[2] = this.liftable ? attr.state_collapsible : 0x80FBFB69;
        arr_v[3] = !this.liftable || !this.lifted ? 0x80FBFB6A : attr.state_collapsed;
        return AppBarLayout.mergeDrawableStates(arr_v1, arr_v);
    }

    @Override  // android.widget.LinearLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.invalidateScrollRanges();
        boolean z1 = false;
        this.haveChildWithInterpolator = false;
        int v4 = this.getChildCount();
        for(int v5 = 0; v5 < v4; ++v5) {
            if(((LayoutParams)this.getChildAt(v5).getLayoutParams()).getScrollInterpolator() != null) {
                this.haveChildWithInterpolator = true;
                break;
            }
        }
        if(!this.liftableOverride) {
            if((this.liftOnScroll) || (this.hasCollapsibleChild())) {
                z1 = true;
            }
            this.setLiftableState(z1);
        }
    }

    @Override  // android.widget.LinearLayout
    protected void onMeasure(int v, int v1) {
    }

    WindowInsetsCompat onWindowInsetChanged(WindowInsetsCompat windowInsetsCompat0) {
        WindowInsetsCompat windowInsetsCompat1 = ViewCompat.Illllllllllllllll(this) ? windowInsetsCompat0 : null;
        if(!ObjectsCompat.equals(this.lastInsets, windowInsetsCompat1)) {
            this.lastInsets = windowInsetsCompat1;
            this.invalidateScrollRanges();
        }
        return windowInsetsCompat0;
    }

    public void removeOnOffsetChangedListener(BaseOnOffsetChangedListener appBarLayout$BaseOnOffsetChangedListener0) {
    }

    public void removeOnOffsetChangedListener(OnOffsetChangedListener appBarLayout$OnOffsetChangedListener0) {
    }

    void resetPendingAction() {
    }

    private void setExpanded(boolean z, boolean z1, boolean z2) {
    }

    public void setExpanded(boolean z) {
    }

    public void setExpanded(boolean z, boolean z1) {
        this.setExpanded(z, z1, true);
    }

    public void setLiftOnScroll(boolean z) {
        this.liftOnScroll = z;
    }

    public boolean setLiftable(boolean z) {
    }

    private boolean setLiftableState(boolean z) {
    }

    public boolean setLifted(boolean z) {
    }

    boolean setLiftedState(boolean z) {
        if(this.lifted != z) {
            this.lifted = z;
            this.refreshDrawableState();
            return true;
        }
        return false;
    }

    @Override  // android.widget.LinearLayout
    public void setOrientation(int v) {
    }

    public void setTargetElevation(float f) {
    }
}

