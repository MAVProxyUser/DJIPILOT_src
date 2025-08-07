package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;

public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingChild, NestedScrollingParent {
    public interface OnChildScrollUpCallback {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwipeRefreshLayout arg1, View arg2);
    }

    public interface OnRefreshListener {
        void onRefresh();
    }

    public static final int DEFAULT;
    private static final int INVALID_POINTER;
    private static final String LOG_TAG;
    private final DecelerateInterpolator aFq;
    public static final int aKY;
    static final int aKZ;
    public static final int aKp;
    private int aLA;
    float aLB;
    protected int aLC;
    int aLD;
    int aLE;
    CircularProgressDrawable aLF;
    private Animation aLG;
    private Animation aLH;
    private Animation aLI;
    private Animation aLJ;
    private Animation aLK;
    boolean aLL;
    private int aLM;
    boolean aLN;
    private OnChildScrollUpCallback aLO;
    private Animation.AnimationListener aLP;
    private final Animation aLQ;
    private final Animation aLR;
    static final int aLa;
    private static final int aLb;
    private static final int aLc;
    private static final float aLd;
    private static final float aLe;
    private static final float aLf;
    private static final int aLg;
    private static final int aLh;
    private static final int aLi;
    private static final int aLj;
    private static final int aLk;
    private static final int aLl;
    OnRefreshListener aLm;
    boolean aLn;
    private float aLo;
    private float aLp;
    private final NestedScrollingChildHelper aLq;
    private final int[] aLr;
    private final int[] aLs;
    private boolean aLt;
    private int aLu;
    int aLv;
    private float aLw;
    boolean aLx;
    private boolean aLy;
    CircleImageView aLz;
    private View abl;
    private boolean aco;
    private float aeI;
    private static final int[] ael;
    protected int mFrom;
    private final NestedScrollingParentHelper mNestedScrollingParentHelper;
    private int mTouchSlop;
    private int pb;

    static {
    }

    public SwipeRefreshLayout(Context context0) {
    }

    public SwipeRefreshLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.aLn = false;
        this.aLo = -1.0f;
        this.aLr = new int[2];
        this.aLs = new int[2];
        this.pb = -1;
        this.aLA = -1;
        this.aLP = new Animation.AnimationListener() {
            final SwipeRefreshLayout aLS;

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        };
        this.aLQ = new Animation() {
            final SwipeRefreshLayout aLS;

            @Override  // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation0) {
            }
        };
        this.aLR = new Animation() {
            final SwipeRefreshLayout aLS;

            @Override  // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation0) {
                this.aLS.Illllllllllllll(f);
            }
        };
        this.mTouchSlop = ViewConfiguration.get(context0).getScaledTouchSlop();
        this.aLu = this.getResources().getInteger(0x10E0001);
        this.setWillNotDraw(false);
        this.aFq = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.aLM = (int)(displayMetrics0.density * 40.0f);
        this.qp();
        this.setChildrenDrawingOrderEnabled(true);
        this.aLD = (int)(displayMetrics0.density * 64.0f);
        this.aLo = (float)this.aLD;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
        this.aLq = new NestedScrollingChildHelper(this);
        this.setNestedScrollingEnabled(true);
        int v = -this.aLM;
        this.aLv = v;
        this.aLC = v;
        this.Illllllllllllll(1.0f);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, SwipeRefreshLayout.ael);
        this.setEnabled(typedArray0.getBoolean(0, true));
        typedArray0.recycle();
    }

    void Illllllllllllll(float f) {
        this.setTargetOffsetTopAndBottom(this.mFrom + ((int)(((float)(this.aLC - this.mFrom)) * f)) - this.aLz.getTop());
    }

    private void Illlllllllllllll(float f) {
    }

    private void Illllllllllllllll(float f) {

        class androidx.swiperefreshlayout.widget.SwipeRefreshLayout.5 implements Animation.AnimationListener {
            final SwipeRefreshLayout aLS;

            androidx.swiperefreshlayout.widget.SwipeRefreshLayout.5(SwipeRefreshLayout swipeRefreshLayout0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        }

    }

    private void Illlllllllllllllll(float f) {
    }

    private Animation Sssssss(int v, int v1) {
        Animation animation0 = new Animation(v, v1) {
            final SwipeRefreshLayout aLS;
            final int aLT;
            final int aLU;

            @Override  // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation0) {
            }
        };
        animation0.setDuration(300L);
        this.aLz.setAnimationListener(null);
        this.aLz.clearAnimation();
        this.aLz.startAnimation(animation0);
        return animation0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Animation.AnimationListener animation$AnimationListener0) {

        class androidx.swiperefreshlayout.widget.SwipeRefreshLayout.8 extends Animation {
            final SwipeRefreshLayout aLS;

            androidx.swiperefreshlayout.widget.SwipeRefreshLayout.8(SwipeRefreshLayout swipeRefreshLayout0) {
            }

            @Override  // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Animation.AnimationListener animation$AnimationListener0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation.AnimationListener animation$AnimationListener0) {

        class androidx.swiperefreshlayout.widget.SwipeRefreshLayout.3 extends Animation {
            final SwipeRefreshLayout aLS;

            androidx.swiperefreshlayout.widget.SwipeRefreshLayout.3(SwipeRefreshLayout swipeRefreshLayout0) {
            }

            @Override  // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Animation.AnimationListener animation$AnimationListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation.AnimationListener animation$AnimationListener0) {

        class androidx.swiperefreshlayout.widget.SwipeRefreshLayout.2 extends Animation {
            final SwipeRefreshLayout aLS;

            androidx.swiperefreshlayout.widget.SwipeRefreshLayout.2(SwipeRefreshLayout swipeRefreshLayout0) {
            }

            @Override  // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation0) {
            }
        }

    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public boolean dispatchNestedFling(float f, float f1, boolean z) {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public boolean dispatchNestedPreFling(float f, float f1) {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
    }

    @Override  // android.view.ViewGroup
    protected int getChildDrawingOrder(int v, int v1) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
    }

    public int getProgressCircleDiameter() {
        return this.aLM;
    }

    public int getProgressViewEndOffset() {
    }

    public int getProgressViewStartOffset() {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public boolean hasNestedScrollingParent() {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public boolean isNestedScrollingEnabled() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
        return this.dispatchNestedFling(f, f1, z);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view0, float f, float f1) {
        return this.dispatchNestedPreFling(f, f1);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
        if(v1 > 0) {
            float f = this.aLp;
            if((f > 0.0f)) {
                if((((float)v1) > f)) {
                    arr_v[1] = v1 - ((int)f);
                    this.aLp = 0.0f;
                }
                else {
                    this.aLp = f - ((float)v1);
                    arr_v[1] = v1;
                }
                this.Illlllllllllllllll(this.aLp);
            }
        }
        if((this.aLN) && v1 > 0 && this.aLp == 0.0f && Math.abs(v1 - arr_v[1]) > 0) {
            this.aLz.setVisibility(8);
        }
        int[] arr_v1 = this.aLr;
        if(this.dispatchNestedPreScroll(v - arr_v[0], v1 - arr_v[1], arr_v1, null)) {
            arr_v[0] += arr_v1[0];
            arr_v[1] += arr_v1[1];
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view0, View view1, int v) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view0, View view1, int v) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view0) {
        this.mNestedScrollingParentHelper.onStopNestedScroll(view0);
        this.aLt = false;
        float f = this.aLp;
        if((f > 0.0f)) {
            this.Illllllllllllllll(f);
            this.aLp = 0.0f;
        }
        this.stopNestedScroll();
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if((this.aLy) && v == 0) {
            this.aLy = false;
        }
        if((this.isEnabled()) && !this.aLy && !this.qu() && !this.aLn && !this.aLt) {
            switch(v) {
                case 0: {
                    this.pb = motionEvent0.getPointerId(0);
                    this.aco = false;
                    return true;
                }
                case 1: {
                    int v1 = motionEvent0.findPointerIndex(this.pb);
                    if(v1 < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don\'t have an active pointer id.");
                        return false;
                    }
                    if(this.aco) {
                        float f = motionEvent0.getY(v1);
                        this.aco = false;
                        this.Illllllllllllllll((f - this.aeI) * 0.5f);
                    }
                    this.pb = -1;
                    return false;
                }
                case 2: {
                    int v2 = motionEvent0.findPointerIndex(this.pb);
                    if(v2 < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float f1 = motionEvent0.getY(v2);
                    this.Illlllllllllllll(f1);
                    if(this.aco) {
                        float f2 = (f1 - this.aeI) * 0.5f;
                        if((f2 > 0.0f)) {
                            this.Illlllllllllllllll(f2);
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                case 3: {
                    return false;
                }
                case 5: {
                    int v3 = motionEvent0.getActionIndex();
                    if(v3 < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.pb = motionEvent0.getPointerId(v3);
                    return true;
                }
                case 6: {
                    break;
                }
                default: {
                    return true;
                }
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwww(motionEvent0);
            return true;
        }
        return false;
    }

    private void qp() {
    }

    private void qq() {
    }

    private void qr() {
    }

    public boolean qs() {
    }

    private void qt() {
    }

    public boolean qu() {
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    void reset() {
    }

    void setAnimationProgress(float f) {
    }

    @Deprecated
    public void setColorScheme(int[] arr_v) {
        this.setColorSchemeResources(arr_v);
    }

    public void setColorSchemeColors(int[] arr_v) {
    }

    public void setColorSchemeResources(int[] arr_v) {
        Context context0 = this.getContext();
        int[] arr_v1 = new int[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_v1[v] = ContextCompat.Wwwwwwwwwwwwwwwww(context0, arr_v[v]);
        }
        this.setColorSchemeColors(arr_v1);
    }

    private void setColorViewAlpha(int v) {
    }

    public void setDistanceToTriggerSync(int v) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public void setNestedScrollingEnabled(boolean z) {
    }

    public void setOnChildScrollUpCallback(OnChildScrollUpCallback swipeRefreshLayout$OnChildScrollUpCallback0) {
    }

    public void setOnRefreshListener(OnRefreshListener swipeRefreshLayout$OnRefreshListener0) {
        this.aLm = swipeRefreshLayout$OnRefreshListener0;
    }

    public void setProgressBackgroundColor(int v) {
    }

    public void setProgressBackgroundColorSchemeColor(int v) {
    }

    public void setProgressBackgroundColorSchemeResource(int v) {
        this.setProgressBackgroundColorSchemeColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getContext(), v));
    }

    public void setRefreshing(boolean z) {
    }

    public void setSize(int v) {
    }

    public void setSlingshotDistance(int v) {
    }

    void setTargetOffsetTopAndBottom(int v) {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public boolean startNestedScroll(int v) {
    }

    @Override  // androidx.core.view.NestedScrollingChild, android.view.View
    public void stopNestedScroll() {
    }
}

