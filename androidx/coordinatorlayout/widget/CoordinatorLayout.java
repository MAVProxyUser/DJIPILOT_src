package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup.OnHierarchyChangeListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver.OnPreDrawListener;
import androidx.coordinatorlayout.R.style;
import androidx.coordinatorlayout.R.styleable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools.Pool;
import androidx.core.view.GravityCompat;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2 {
    public interface AttachedBehavior {
        Behavior getBehavior();
    }

    public static abstract class Behavior {
        public Behavior() {
        }

        public Behavior(Context context0, AttributeSet attributeSet0) {
        }

        public boolean blocksInteractionBelow(CoordinatorLayout coordinatorLayout0, View view0) {
        }

        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0) {
        }

        public int getScrimColor(CoordinatorLayout coordinatorLayout0, View view0) {
        }

        public float getScrimOpacity(CoordinatorLayout coordinatorLayout0, View view0) {
            return 0.0f;
        }

        public static Object getTag(View view0) {
        }

        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        }

        public WindowInsetsCompat onApplyWindowInsets(CoordinatorLayout coordinatorLayout0, View view0, WindowInsetsCompat windowInsetsCompat0) {
        }

        public void onAttachedToLayoutParams(LayoutParams coordinatorLayout$LayoutParams0) {
        }

        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        }

        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        }

        public void onDetachedFromLayoutParams() {
        }

        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        }

        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
        }

        public boolean onNestedFling(CoordinatorLayout coordinatorLayout0, View view0, View view1, float f, float f1, boolean z) {
        }

        public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout0, View view0, View view1, float f, float f1) {
            return false;
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v) {
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v, int v2) {
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3) {
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4) {
        }

        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v) {
        }

        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        }

        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0, boolean z) {
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, View view0, Parcelable parcelable0) {
        }

        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, View view0) {
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v) {
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v) {
        }

        public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
            return false;
        }

        public static void setTag(View view0, Object object0) {
        }
    }

    public @interface DefaultBehavior {
        Class value();
    }

    public @interface DispatchChangeEvent {
    }

    class HierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        final CoordinatorLayout Io;

        HierarchyChangeListener(CoordinatorLayout coordinatorLayout0) {
        }

        @Override  // android.view.ViewGroup$OnHierarchyChangeListener
        public void onChildViewAdded(View view0, View view1) {
        }

        @Override  // android.view.ViewGroup$OnHierarchyChangeListener
        public void onChildViewRemoved(View view0, View view1) {
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private boolean IB;
        private boolean IC;
        private boolean IE;
        final Rect IF;
        Object IG;
        Behavior Ip;
        boolean Iq;
        public int Ir;
        public int Is;
        int It;
        public int Iu;
        public int Iv;
        int Iw;
        int Ix;
        View Iy;
        private boolean Iz;
        public int gravity;
        View hU;

        public LayoutParams(int v, int v1) {
            super(v, v1);
            this.Iq = false;
            this.gravity = 0;
            this.Ir = 0;
            this.Is = -1;
            this.It = -1;
            this.Iu = 0;
            this.Iv = 0;
            this.IF = new Rect();
        }

        LayoutParams(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
            this.Iq = false;
            this.gravity = 0;
            this.Ir = 0;
            this.Is = -1;
            this.It = -1;
            this.Iu = 0;
            this.Iv = 0;
            this.IF = new Rect();
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.CoordinatorLayout_Layout);
            this.gravity = typedArray0.getInteger(styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.It = typedArray0.getResourceId(styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.Ir = typedArray0.getInteger(styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.Is = typedArray0.getInteger(styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.Iu = typedArray0.getInt(styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.Iv = typedArray0.getInt(styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            this.Iq = typedArray0.hasValue(styleable.CoordinatorLayout_Layout_layout_behavior);
            if(this.Iq) {
                this.Ip = CoordinatorLayout.parseBehavior(context0, attributeSet0, typedArray0.getString(styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            typedArray0.recycle();
            Behavior coordinatorLayout$Behavior0 = this.Ip;
            if(coordinatorLayout$Behavior0 != null) {
                coordinatorLayout$Behavior0.onAttachedToLayoutParams(this);
            }
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(LayoutParams coordinatorLayout$LayoutParams0) {
        }

        void Kkkkkkkkkkkkk(boolean z) {
            this.IE = z;
        }

        boolean Oooooo(int v) {
        }

        void Ooooooo(int v) {
        }

        public void Oooooooo(int v) {
            this.eq();
            this.It = v;
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
            int v1 = GravityCompat.getAbsoluteGravity(((LayoutParams)view0.getLayoutParams()).Iu, v);
            return v1 != 0 && (GravityCompat.getAbsoluteGravity(this.Iv, v) & v1) == v1;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, CoordinatorLayout coordinatorLayout0) {
            if(this.hU.getId() != this.It) {
                return false;
            }
            View view1 = this.hU;
            ViewParent viewParent0 = view1.getParent();
            while(viewParent0 != coordinatorLayout0) {
                if(viewParent0 != null && viewParent0 != view0) {
                    if((viewParent0 instanceof View)) {
                        view1 = (View)viewParent0;
                    }
                    viewParent0 = viewParent0.getParent();
                    continue;
                }
                this.Iy = null;
                this.hU = null;
                return false;
            }
            this.Iy = view1;
            return true;
        }

        View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinatorLayout coordinatorLayout0, View view0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, CoordinatorLayout coordinatorLayout0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Behavior coordinatorLayout$Behavior0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinatorLayout coordinatorLayout0, View view0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        }

        public int ej() {
        }

        Rect ek() {
        }

        boolean el() {
        }

        boolean em() {
        }

        void en() {
        }

        boolean eo() {
        }

        void ep() {
        }

        void eq() {
        }

        public Behavior getBehavior() {
        }
    }

    class OnPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        final CoordinatorLayout Io;

        OnPreDrawListener(CoordinatorLayout coordinatorLayout0) {
        }

        @Override  // android.view.ViewTreeObserver$OnPreDrawListener
        public boolean onPreDraw() {
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        SparseArray IH;

        static {
            SavedState.CREATOR = new Parcelable.ClassLoaderCreator() {
                {
                    super();
                }

                public SavedState[] Ooooo(int v) {
                    return new SavedState[v];
                }

                public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
                }

                public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                @Override  // android.os.Parcelable$ClassLoaderCreator
                public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            };
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        public SavedState(Parcelable parcelable0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }
    }

    static class ViewElevationComparator implements Comparator {
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
            float f = ViewCompat.Ill(view0);
            float f1 = ViewCompat.Ill(view1);
            if((f > f1)) {
                return -1;
            }
            return f < f1 ? 1 : 0;
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)object0), ((View)object1));
        }
    }

    static final Class[] CONSTRUCTOR_PARAMS;
    static final int EVENT_NESTED_SCROLL;
    static final int EVENT_PRE_DRAW;
    static final int EVENT_VIEW_REMOVED;
    static final String TAG;
    static final Comparator TOP_SORTED_CHILDREN_COMPARATOR;
    private static final int TYPE_ON_INTERCEPT;
    private static final int TYPE_ON_TOUCH;
    static final String WIDGET_PACKAGE_NAME;
    private OnApplyWindowInsetsListener mApplyWindowInsetsListener;
    private View mBehaviorTouchView;
    private final DirectedAcyclicGraph mChildDag;
    private final List mDependencySortedChildren;
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private WindowInsetsCompat mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final NestedScrollingParentHelper mNestedScrollingParentHelper;
    private View mNestedScrollingTarget;
    ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;
    private OnPreDrawListener mOnPreDrawListener;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;
    private final List mTempDependenciesList;
    private final int[] mTempIntPair;
    private final List mTempList1;
    static final ThreadLocal sConstructors;
    private static final Pool sRectPool;

    static {
    }

    public CoordinatorLayout(Context context0) {
    }

    public CoordinatorLayout(Context context0, AttributeSet attributeSet0) {
    }

    public CoordinatorLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mDependencySortedChildren = new ArrayList();
        this.mChildDag = new DirectedAcyclicGraph();
        this.mTempList1 = new ArrayList();
        this.mTempDependenciesList = new ArrayList();
        this.mTempIntPair = new int[2];
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
        TypedArray typedArray0 = v == 0 ? context0.obtainStyledAttributes(attributeSet0, styleable.CoordinatorLayout, 0, style.Widget_Support_CoordinatorLayout) : context0.obtainStyledAttributes(attributeSet0, styleable.CoordinatorLayout, v, 0);
        int v2 = typedArray0.getResourceId(styleable.CoordinatorLayout_keylines, 0);
        if(v2 != 0) {
            Resources resources0 = context0.getResources();
            this.mKeylines = resources0.getIntArray(v2);
            float f = resources0.getDisplayMetrics().density;
            for(int v1 = 0; v1 < this.mKeylines.length; ++v1) {
                this.mKeylines[v1] = (int)(((float)this.mKeylines[v1]) * f);
            }
        }
        this.mStatusBarBackground = typedArray0.getDrawable(styleable.CoordinatorLayout_statusBarBackground);
        typedArray0.recycle();
        this.setupForInsets();
        super.setOnHierarchyChangeListener(new HierarchyChangeListener(this));
    }

    private static Rect acquireTempRect() {
        Rect rect0 = (Rect)CoordinatorLayout.sRectPool.acquire();
        return rect0 == null ? new Rect() : rect0;
    }

    void addPreDrawListener() {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    private static int clamp(int v, int v1, int v2) {
        if(v < v1) {
            return v1;
        }
        return v <= v2 ? v : v2;
    }

    private void constrainChildRect(LayoutParams coordinatorLayout$LayoutParams0, Rect rect0, int v, int v1) {
    }

    private WindowInsetsCompat dispatchApplyWindowInsetsToBehaviors(WindowInsetsCompat windowInsetsCompat0) {
    }

    public void dispatchDependentViewsChanged(View view0) {
    }

    public boolean doViewsOverlap(View view0, View view1) {
    }

    @Override  // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas0, View view0, long v) {
        boolean z = ((LayoutParams)view0.getLayoutParams()).Ip == null;
        return super.drawChild(canvas0, view0, v);
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    void ensurePreDrawListener() {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    protected LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return this.generateLayoutParams(viewGroup$LayoutParams0);
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    void getChildRect(View view0, boolean z, Rect rect0) {
        if(!view0.isLayoutRequested() && view0.getVisibility() != 8) {
            if(z) {
                this.getDescendantRect(view0, rect0);
                return;
            }
            rect0.set(view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom());
            return;
        }
        rect0.setEmpty();
    }

    public List getDependencies(View view0) {
        List list0 = this.mChildDag.Wwwwwwwwwwwwwwwwwwwwww(view0);
        this.mTempDependenciesList.clear();
        if(list0 != null) {
            this.mTempDependenciesList.addAll(list0);
        }
        return this.mTempDependenciesList;
    }

    final List getDependencySortedChildren() {
        this.prepareChildren();
        return Collections.unmodifiableList(this.mDependencySortedChildren);
    }

    public List getDependents(View view0) {
    }

    void getDescendantRect(View view0, Rect rect0) {
        ViewGroupUtils.getDescendantRect(this, view0, rect0);
    }

    void getDesiredAnchoredChildRect(View view0, int v, Rect rect0, Rect rect1) {
        LayoutParams coordinatorLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
        int v1 = view0.getMeasuredWidth();
        int v2 = view0.getMeasuredHeight();
        this.getDesiredAnchoredChildRectWithoutConstraints(view0, v, rect0, rect1, coordinatorLayout$LayoutParams0, v1, v2);
        this.constrainChildRect(coordinatorLayout$LayoutParams0, rect1, v1, v2);
    }

    private void getDesiredAnchoredChildRectWithoutConstraints(View view0, int v, Rect rect0, Rect rect1, LayoutParams coordinatorLayout$LayoutParams0, int v1, int v2) {
    }

    private int getKeyline(int v) {
    }

    void getLastChildRect(View view0, Rect rect0) {
    }

    public final WindowInsetsCompat getLastWindowInsets() {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
    }

    LayoutParams getResolvedLayoutParams(View view0) {
    }

    public Drawable getStatusBarBackground() {
        return this.mStatusBarBackground;
    }

    @Override  // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), this.getPaddingTop() + this.getPaddingBottom());
    }

    @Override  // android.view.View
    protected int getSuggestedMinimumWidth() {
    }

    private void getTopSortedChildren(List list0) {
    }

    private boolean hasDependencies(View view0) {
    }

    public boolean isPointInChildBounds(View view0, int v, int v1) {
        boolean z;
        Rect rect0 = CoordinatorLayout.acquireTempRect();
        this.getDescendantRect(view0, rect0);
        try {
            z = rect0.contains(v, v1);
        }
        catch(Throwable throwable0) {
            CoordinatorLayout.releaseTempRect(rect0);
            throw throwable0;
        }
        CoordinatorLayout.releaseTempRect(rect0);
        return z;
    }

    private void layoutChild(View view0, int v) {
    }

    private void layoutChildWithAnchor(View view0, View view1, int v) {
        Rect rect0 = CoordinatorLayout.acquireTempRect();
        Rect rect1 = CoordinatorLayout.acquireTempRect();
        try {
            this.getDescendantRect(view1, rect0);
            this.getDesiredAnchoredChildRect(view0, v, rect0, rect1);
            view0.layout(rect1.left, rect1.top, rect1.right, rect1.bottom);
        }
        catch(Throwable throwable0) {
            CoordinatorLayout.releaseTempRect(rect0);
            CoordinatorLayout.releaseTempRect(rect1);
            throw throwable0;
        }
        CoordinatorLayout.releaseTempRect(rect0);
        CoordinatorLayout.releaseTempRect(rect1);
    }

    private void layoutChildWithKeyline(View view0, int v, int v1) {
    }

    private void offsetChildByInset(View view0, Rect rect0, int v) {
        int v6;
        int v3;
        if(!ViewCompat.Illll(view0)) {
            return;
        }
        if(view0.getWidth() > 0 && view0.getHeight() > 0) {
            LayoutParams coordinatorLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
            Behavior coordinatorLayout$Behavior0 = coordinatorLayout$LayoutParams0.getBehavior();
            Rect rect1 = CoordinatorLayout.acquireTempRect();
            Rect rect2 = CoordinatorLayout.acquireTempRect();
            rect2.set(view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom());
            if(coordinatorLayout$Behavior0 == null || !coordinatorLayout$Behavior0.getInsetDodgeRect(this, view0, rect1)) {
                rect1.set(rect2);
            }
            else if(!rect2.contains(rect1)) {
                throw new IllegalArgumentException("Rect should be within the child\'s bounds. Rect:" + rect1.toShortString() + " | Bounds:" + rect2.toShortString());
            }
            CoordinatorLayout.releaseTempRect(rect2);
            if(rect1.isEmpty()) {
                CoordinatorLayout.releaseTempRect(rect1);
                return;
            }
            int v1 = GravityCompat.getAbsoluteGravity(coordinatorLayout$LayoutParams0.Iv, v);
            if((v1 & 0x30) == 0x30) {
                int v2 = rect1.top - coordinatorLayout$LayoutParams0.topMargin - coordinatorLayout$LayoutParams0.Ix;
                if(v2 < rect0.top) {
                    this.setInsetOffsetY(view0, rect0.top - v2);
                    v3 = 1;
                }
                else {
                    v3 = 0;
                }
            }
            else {
                v3 = 0;
            }
            if((v1 & 80) == 80) {
                int v4 = this.getHeight() - rect1.bottom - coordinatorLayout$LayoutParams0.bottomMargin + coordinatorLayout$LayoutParams0.Ix;
                if(v4 < rect0.bottom) {
                    this.setInsetOffsetY(view0, v4 - rect0.bottom);
                    v3 = 1;
                }
            }
            if(v3 == 0) {
                this.setInsetOffsetY(view0, 0);
            }
            if((v1 & 3) == 3) {
                int v5 = rect1.left - coordinatorLayout$LayoutParams0.leftMargin - coordinatorLayout$LayoutParams0.Iw;
                if(v5 < rect0.left) {
                    this.setInsetOffsetX(view0, rect0.left - v5);
                    v6 = 1;
                }
                else {
                    v6 = 0;
                }
            }
            else {
                v6 = 0;
            }
            if((v1 & 5) == 5) {
                int v7 = this.getWidth() - rect1.right - coordinatorLayout$LayoutParams0.rightMargin + coordinatorLayout$LayoutParams0.Iw;
                if(v7 < rect0.right) {
                    this.setInsetOffsetX(view0, v7 - rect0.right);
                    v6 = 1;
                }
            }
            if(v6 == 0) {
                this.setInsetOffsetX(view0, 0);
            }
            CoordinatorLayout.releaseTempRect(rect1);
        }
    }

    void offsetChildToAnchor(View view0, int v) {
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.resetTouchBehaviors(false);
        if(this.mNeedsPreDrawListener) {
            if(this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new OnPreDrawListener(this);
            }
            this.getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        if(this.mLastInsets == null && (ViewCompat.Illllllllllllllll(this))) {
            ViewCompat.Illlllllllllllllll(this);
        }
        this.mIsAttachedToWindow = true;
    }

    final void onChildViewsChanged(int v) {
        int v1 = ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this);
        int v2 = this.mDependencySortedChildren.size();
        Rect rect0 = CoordinatorLayout.acquireTempRect();
        Rect rect1 = CoordinatorLayout.acquireTempRect();
        Rect rect2 = CoordinatorLayout.acquireTempRect();
        int v3 = 0;
        while(v3 < v2) {
            View view0 = (View)this.mDependencySortedChildren.get(v3);
            LayoutParams coordinatorLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
            if(v != 0 || view0.getVisibility() != 8) {
                for(int v4 = 0; v4 < v3; ++v4) {
                    View view1 = (View)this.mDependencySortedChildren.get(v4);
                    if(coordinatorLayout$LayoutParams0.Iy == view1) {
                        this.offsetChildToAnchor(view0, v1);
                    }
                }
                this.getChildRect(view0, true, rect1);
                if(coordinatorLayout$LayoutParams0.Iu != 0 && !rect1.isEmpty()) {
                    int v5 = GravityCompat.getAbsoluteGravity(coordinatorLayout$LayoutParams0.Iu, v1);
                    switch(v5 & 0x70) {
                        case 0x30: {
                            rect0.top = Math.max(rect0.top, rect1.bottom);
                            break;
                        }
                        case 80: {
                            rect0.bottom = Math.max(rect0.bottom, this.getHeight() - rect1.top);
                        }
                    }
                    switch(v5 & 7) {
                        case 3: {
                            rect0.left = Math.max(rect0.left, rect1.right);
                            break;
                        }
                        case 5: {
                            rect0.right = Math.max(rect0.right, this.getWidth() - rect1.left);
                        }
                    }
                }
                if(coordinatorLayout$LayoutParams0.Iv != 0 && view0.getVisibility() == 0) {
                    this.offsetChildByInset(view0, rect0, v1);
                }
                if(v == 2) {
                label_38:
                    for(int v6 = v3 + 1; v6 < v2; ++v6) {
                        View view2 = (View)this.mDependencySortedChildren.get(v6);
                        LayoutParams coordinatorLayout$LayoutParams1 = (LayoutParams)view2.getLayoutParams();
                        Behavior coordinatorLayout$Behavior0 = coordinatorLayout$LayoutParams1.getBehavior();
                        if(coordinatorLayout$Behavior0 != null && (coordinatorLayout$Behavior0.layoutDependsOn(this, view2, view0))) {
                            if(v == 0 && (coordinatorLayout$LayoutParams1.eo())) {
                                coordinatorLayout$LayoutParams1.ep();
                            }
                            else {
                                boolean z = v == 2 ? true : coordinatorLayout$Behavior0.onDependentViewChanged(this, view2, view0);
                                if(v == 1) {
                                    coordinatorLayout$LayoutParams1.Kkkkkkkkkkkkk(z);
                                }
                            }
                        }
                    }
                }
                else {
                    this.getLastChildRect(view0, rect2);
                    if(rect2.equals(rect1)) {
                        goto label_52;
                    }
                    this.recordLastChildRect(view0, rect1);
                    goto label_38;
                }
            }
        label_52:
            ++v3;
        }
        CoordinatorLayout.releaseTempRect(rect0);
        CoordinatorLayout.releaseTempRect(rect1);
        CoordinatorLayout.releaseTempRect(rect2);
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.resetTouchBehaviors(true);
        }
        boolean z = this.performIntercept(motionEvent0, 0);
        switch(v) {
            case 1: 
            case 3: {
                this.resetTouchBehaviors(true);
                return z;
            }
            default: {
                return z;
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    public void onLayoutChild(View view0, int v) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        int v32;
        int v31;
        int v30;
        LayoutParams coordinatorLayout$LayoutParams1;
        int v29;
        int v28;
        int v25;
        int v24;
        int v21;
        int v20;
        this.prepareChildren();
        this.ensurePreDrawListener();
        int v2 = this.getPaddingLeft();
        int v3 = this.getPaddingTop();
        int v4 = this.getPaddingRight();
        int v5 = this.getPaddingBottom();
        int v6 = ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this);
        int v7 = v6 == 1 ? 1 : 0;
        int v8 = View.MeasureSpec.getMode(v);
        int v9 = View.MeasureSpec.getSize(v);
        int v10 = View.MeasureSpec.getMode(v1);
        int v11 = View.MeasureSpec.getSize(v1);
        int v12 = this.getSuggestedMinimumWidth();
        int v13 = this.getSuggestedMinimumHeight();
        int v14 = this.mLastInsets == null || !ViewCompat.Illllllllllllllll(this) ? 0 : 1;
        int v15 = this.mDependencySortedChildren.size();
        int v16 = v12;
        int v17 = v13;
        int v18 = 0;
        int v19 = 0;
        while(v19 < v15) {
            View view0 = (View)this.mDependencySortedChildren.get(v19);
            if(view0.getVisibility() == 8) {
                v20 = v19;
                v21 = v15;
            }
            else {
                LayoutParams coordinatorLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                if(coordinatorLayout$LayoutParams0.Is >= 0 && v8 != 0) {
                    int v22 = this.getKeyline(coordinatorLayout$LayoutParams0.Is);
                    int v23 = GravityCompat.getAbsoluteGravity(CoordinatorLayout.resolveKeylineGravity(coordinatorLayout$LayoutParams0.gravity), v6) & 7;
                    v24 = v17;
                    if(v23 == 3 && v7 == 0 || v23 == 5 && v7 != 0) {
                        v25 = Math.max(0, v9 - v4 - v22);
                    }
                    else if(v23 == 5 && v7 == 0 || v23 == 3 && v7 != 0) {
                        v25 = Math.max(0, v22 - v2);
                    }
                    else {
                        v25 = 0;
                    }
                }
                else {
                    v24 = v17;
                    v25 = 0;
                }
                if(v14 != 0 && !ViewCompat.Illllllllllllllll(view0)) {
                    int v26 = this.mLastInsets.getSystemWindowInsetLeft() + this.mLastInsets.getSystemWindowInsetRight();
                    int v27 = this.mLastInsets.getSystemWindowInsetTop() + this.mLastInsets.getSystemWindowInsetBottom();
                    v28 = View.MeasureSpec.makeMeasureSpec(v9 - v26, v8);
                    v29 = View.MeasureSpec.makeMeasureSpec(v11 - v27, v10);
                }
                else {
                    v28 = v;
                    v29 = v1;
                }
                Behavior coordinatorLayout$Behavior0 = coordinatorLayout$LayoutParams0.getBehavior();
                if(coordinatorLayout$Behavior0 == null) {
                    coordinatorLayout$LayoutParams1 = coordinatorLayout$LayoutParams0;
                    v31 = v18;
                    v32 = v16;
                    v21 = v15;
                    v30 = v24;
                    v20 = v19;
                    this.onMeasureChild(view0, v28, v25, v29, 0);
                }
                else {
                    coordinatorLayout$LayoutParams1 = coordinatorLayout$LayoutParams0;
                    v30 = v24;
                    v31 = v18;
                    v32 = v16;
                    v20 = v19;
                    v21 = v15;
                    if(!coordinatorLayout$Behavior0.onMeasureChild(this, view0, v28, v25, v29, 0)) {
                        this.onMeasureChild(view0, v28, v25, v29, 0);
                    }
                }
                int v33 = Math.max(v32, v2 + v4 + view0.getMeasuredWidth() + coordinatorLayout$LayoutParams1.leftMargin + coordinatorLayout$LayoutParams1.rightMargin);
                int v34 = Math.max(v30, v3 + v5 + view0.getMeasuredHeight() + coordinatorLayout$LayoutParams1.topMargin + coordinatorLayout$LayoutParams1.bottomMargin);
                v16 = v33;
                v18 = View.combineMeasuredStates(v31, view0.getMeasuredState());
                v17 = v34;
            }
            v19 = v20 + 1;
            v15 = v21;
        }
        this.setMeasuredDimension(View.resolveSizeAndState(v16, v, 0xFF000000 & v18), View.resolveSizeAndState(v17, v1, v18 << 16));
    }

    public void onMeasureChild(View view0, int v, int v1, int v2, int v3) {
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
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view0, View view1, int v) {
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view0, View view1, int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view0, View view1, int v) {
        return this.onStartNestedScroll(view0, view1, v, 0);
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view0, View view1, int v, int v1) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view0) {
        this.onStopNestedScroll(view0, 0);
    }

    @Override  // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view0, int v) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    static Behavior parseBehavior(Context context0, AttributeSet attributeSet0, String s) {
    }

    private boolean performIntercept(MotionEvent motionEvent0, int v) {
    }

    private void prepareChildren() {
    }

    void recordLastChildRect(View view0, Rect rect0) {
    }

    private static void releaseTempRect(Rect rect0) {
    }

    void removePreDrawListener() {
    }

    @Override  // android.view.ViewGroup
    public boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    private void resetTouchBehaviors(boolean z) {
    }

    private static int resolveAnchoredChildGravity(int v) {
    }

    private static int resolveGravity(int v) {
        if((v & 7) == 0) {
            v |= 0x800003;
        }
        return (v & 0x70) == 0 ? v | 0x30 : v;
    }

    private static int resolveKeylineGravity(int v) {
        return v == 0 ? 0x800035 : v;
    }

    @Override  // android.view.View
    public void setFitsSystemWindows(boolean z) {
    }

    private void setInsetOffsetX(View view0, int v) {
        LayoutParams coordinatorLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
        if(coordinatorLayout$LayoutParams0.Iw != v) {
            ViewCompat.Wwwwwwwwwwwwwww(view0, v - coordinatorLayout$LayoutParams0.Iw);
            coordinatorLayout$LayoutParams0.Iw = v;
        }
    }

    private void setInsetOffsetY(View view0, int v) {
    }

    @Override  // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener viewGroup$OnHierarchyChangeListener0) {
    }

    public void setStatusBarBackground(Drawable drawable0) {
        Drawable drawable1 = this.mStatusBarBackground;
        if(drawable1 != drawable0) {
            Drawable drawable2 = null;
            if(drawable1 != null) {
                drawable1.setCallback(null);
            }
            if(drawable0 != null) {
                drawable2 = drawable0.mutate();
            }
            this.mStatusBarBackground = drawable2;
            Drawable drawable3 = this.mStatusBarBackground;
            if(drawable3 != null) {
                if(drawable3.isStateful()) {
                    this.mStatusBarBackground.setState(this.getDrawableState());
                }
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mStatusBarBackground, ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this));
                this.mStatusBarBackground.setVisible(this.getVisibility() == 0, false);
                this.mStatusBarBackground.setCallback(this);
            }
            ViewCompat.Wwww(this);
        }
    }

    public void setStatusBarBackgroundColor(int v) {
    }

    public void setStatusBarBackgroundResource(int v) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }

    final WindowInsetsCompat setWindowInsets(WindowInsetsCompat windowInsetsCompat0) {
    }

    private void setupForInsets() {

        class androidx.coordinatorlayout.widget.CoordinatorLayout.1 implements OnApplyWindowInsetsListener {
            final CoordinatorLayout Io;

            androidx.coordinatorlayout.widget.CoordinatorLayout.1(CoordinatorLayout coordinatorLayout0) {
            }

            @Override  // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
                return this.Io.setWindowInsets(windowInsetsCompat0);
            }
        }

    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }
}

