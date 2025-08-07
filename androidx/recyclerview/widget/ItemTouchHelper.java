package androidx.recyclerview.widget;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.core.view.GestureDetectorCompat;
import java.util.List;

public class ItemTouchHelper extends ItemDecoration implements OnChildAttachStateChangeListener {
    public static abstract class Callback {
        private static final int ABS_HORIZONTAL_DIR_FLAGS;
        public static final int DEFAULT_DRAG_ANIMATION_DURATION;
        public static final int DEFAULT_SWIPE_ANIMATION_DURATION;
        private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS;
        static final int RELATIVE_DIR_FLAGS;
        private int mCachedMaxScrollSpeed;
        private static final Interpolator sDragScrollInterpolator;
        private static final Interpolator sDragViewScrollCapInterpolator;

        static {
            Callback.sDragScrollInterpolator = new Interpolator() {
                @Override  // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                }
            };
            Callback.sDragViewScrollCapInterpolator = new Interpolator() {
                @Override  // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                }
            };
        }

        public Callback() {
            this.mCachedMaxScrollSpeed = -1;
        }

        public boolean canDropOver(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
        }

        public ViewHolder chooseDropTarget(ViewHolder recyclerView$ViewHolder0, List list0, int v, int v1) {
        }

        public void clearView(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
        }

        public int convertToAbsoluteDirection(int v, int v1) {
        }

        public static int convertToRelativeDirection(int v, int v1) {
        }

        final int getAbsoluteMovementFlags(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
        }

        public long getAnimationDuration(RecyclerView recyclerView0, int v, float f, float f1) {
            ItemAnimator recyclerView$ItemAnimator0 = recyclerView0.getItemAnimator();
            if(recyclerView$ItemAnimator0 == null) {
                return v == 8 ? 200L : 0xFAL;
            }
            return v == 8 ? recyclerView$ItemAnimator0.oi() : recyclerView$ItemAnimator0.ok();
        }

        public int getBoundingBoxMargin() {
        }

        public static ItemTouchUIUtil getDefaultUIUtil() {
        }

        private int getMaxDragScroll(RecyclerView recyclerView0) {
        }

        public float getMoveThreshold(ViewHolder recyclerView$ViewHolder0) {
        }

        public abstract int getMovementFlags(RecyclerView arg1, ViewHolder arg2);

        public float getSwipeEscapeVelocity(float f) {
            return f;
        }

        public float getSwipeThreshold(ViewHolder recyclerView$ViewHolder0) {
        }

        public float getSwipeVelocityThreshold(float f) {
            return f;
        }

        boolean hasDragFlag(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
            return (this.getAbsoluteMovementFlags(recyclerView0, recyclerView$ViewHolder0) & 0xFF0000) != 0;
        }

        boolean hasSwipeFlag(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
            return (this.getAbsoluteMovementFlags(recyclerView0, recyclerView$ViewHolder0) & 0xFF00) != 0;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView0, int v, int v1, int v2, long v3) {
        }

        public boolean isItemViewSwipeEnabled() {
        }

        public boolean isLongPressDragEnabled() {
        }

        public static int makeFlag(int v, int v1) {
            return v1 << v * 8;
        }

        public static int makeMovementFlags(int v, int v1) {
            return Callback.makeFlag(2, v) | (Callback.makeFlag(1, v1) | Callback.makeFlag(0, v1 | v));
        }

        public void onChildDraw(Canvas canvas0, RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, float f, float f1, int v, boolean z) {
        }

        public void onChildDrawOver(Canvas canvas0, RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, float f, float f1, int v, boolean z) {
        }

        void onDraw(Canvas canvas0, RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, List list0, int v, float f, float f1) {
        }

        void onDrawOver(Canvas canvas0, RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, List list0, int v, float f, float f1) {
        }

        public abstract boolean onMove(RecyclerView arg1, ViewHolder arg2, ViewHolder arg3);

        public void onMoved(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0, int v, ViewHolder recyclerView$ViewHolder1, int v1, int v2, int v3) {
            LayoutManager recyclerView$LayoutManager0 = recyclerView0.getLayoutManager();
            if((recyclerView$LayoutManager0 instanceof ViewDropHandler)) {
                ((ViewDropHandler)recyclerView$LayoutManager0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0.itemView, recyclerView$ViewHolder1.itemView, v2, v3);
                return;
            }
            if(recyclerView$LayoutManager0.nC()) {
                if(recyclerView$LayoutManager0.Xx(recyclerView$ViewHolder1.itemView) <= recyclerView0.getPaddingLeft()) {
                    recyclerView0.scrollToPosition(v1);
                }
                if(recyclerView$LayoutManager0.Zzzzzzzzzz(recyclerView$ViewHolder1.itemView) >= recyclerView0.getWidth() - recyclerView0.getPaddingRight()) {
                    recyclerView0.scrollToPosition(v1);
                }
            }
            if(recyclerView$LayoutManager0.nD()) {
                if(recyclerView$LayoutManager0.Zzzzzzzzzzz(recyclerView$ViewHolder1.itemView) <= recyclerView0.getPaddingTop()) {
                    recyclerView0.scrollToPosition(v1);
                }
                if(recyclerView$LayoutManager0.Zzzzzzzzz(recyclerView$ViewHolder1.itemView) >= recyclerView0.getHeight() - recyclerView0.getPaddingBottom()) {
                    recyclerView0.scrollToPosition(v1);
                }
            }
        }

        public void onSelectedChanged(ViewHolder recyclerView$ViewHolder0, int v) {
        }

        public abstract void onSwiped(ViewHolder arg1, int arg2);
    }

    class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {
        final ItemTouchHelper aEa;
        private boolean aEe;

        ItemTouchHelperGestureListener(ItemTouchHelper itemTouchHelper0) {
        }

        void nz() {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public void onLongPress(MotionEvent motionEvent0) {
        }
    }

    static class RecoverAnimation implements Animator.AnimatorListener {
        final int aDP;
        final float aEf;
        final float aEg;
        final float aEh;
        final float aEi;
        final ViewHolder aEj;
        private final ValueAnimator aEk;
        final int aEl;
        boolean aEm;
        float aEn;
        float aEo;
        boolean aEp;
        private float aEq;
        boolean mEnded;

        RecoverAnimation(ViewHolder recyclerView$ViewHolder0, int v, int v1, float f, float f1, float f2, float f3) {

            class androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.1 implements ValueAnimator.AnimatorUpdateListener {
                final RecoverAnimation aEr;

                androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.1(RecoverAnimation itemTouchHelper$RecoverAnimation0) {
                }

                @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                    float f = valueAnimator0.getAnimatedFraction();
                    this.aEr.setFraction(f);
                }
            }

        }

        public void cancel() {
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationCancel(Animator animator0) {
            this.setFraction(1.0f);
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationRepeat(Animator animator0) {
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationStart(Animator animator0) {
        }

        public void setDuration(long v) {
        }

        public void setFraction(float f) {
        }

        public void start() {
        }

        public void update() {
        }
    }

    public static abstract class SimpleCallback extends Callback {
        private int aEs;
        private int aEt;

        public SimpleCallback(int v, int v1) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
        }

        public void aY(int v) {
        }

        public void aZ(int v) {
        }

        @Override  // androidx.recyclerview.widget.ItemTouchHelper$Callback
        public int getMovementFlags(RecyclerView recyclerView0, ViewHolder recyclerView$ViewHolder0) {
        }
    }

    public interface ViewDropHandler {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, View arg2, int arg3, int arg4);
    }

    private static final boolean DEBUG;
    public static final int END;
    public static final int LEFT;
    public static final int RIGHT;
    public static final int START;
    private static final String TAG;
    static final int aDA;
    static final int aDB;
    private static final int aDC;
    final List aDD;
    private final float[] aDE;
    ViewHolder aDF;
    float aDG;
    float aDH;
    private float aDI;
    private float aDJ;
    float aDK;
    float aDL;
    private float aDM;
    private float aDN;
    Callback aDO;
    private int aDP;
    int aDQ;
    List aDR;
    final Runnable aDS;
    private List aDT;
    private List aDU;
    View aDV;
    int aDW;
    private ItemTouchHelperGestureListener aDX;
    private final OnItemTouchListener aDY;
    private long aDZ;
    public static final int aDp;
    public static final int aDq;
    public static final int aDr;
    public static final int aDs;
    public static final int aDt;
    public static final int aDu;
    public static final int aDv;
    public static final int aDw;
    private static final int aDx;
    static final int aDy;
    private static final int aDz;
    private Rect aeW;
    private ChildDrawingOrderCallback mChildDrawingOrderCallback;
    GestureDetectorCompat mGestureDetector;
    RecyclerView mRecyclerView;
    VelocityTracker mVelocityTracker;
    int pb;
    private int rN;

    public ItemTouchHelper(Callback itemTouchHelper$Callback0) {
    }

    void Lll(View view0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener
    public void Llll(View view0) {
        this.Lll(view0);
        ViewHolder recyclerView$ViewHolder0 = this.mRecyclerView.getChildViewHolder(view0);
        if(recyclerView$ViewHolder0 == null) {
            return;
        }
        if(this.aDF != null && recyclerView$ViewHolder0 == this.aDF) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0, false);
        if(this.aDD.remove(recyclerView$ViewHolder0.itemView)) {
            this.aDO.clearView(this.mRecyclerView, recyclerView$ViewHolder0);
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener
    public void Lllll(View view0) {
    }

    RecoverAnimation Wwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    View Wwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        ViewHolder recyclerView$ViewHolder0 = this.aDF;
        if(recyclerView$ViewHolder0 != null) {
            View view0 = recyclerView$ViewHolder0.itemView;
            if(ItemTouchHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, f, f1, this.aDM + this.aDK, this.aDN + this.aDL)) {
                return view0;
            }
        }
        for(int v = this.aDR.size() - 1; v >= 0; --v) {
            RecoverAnimation itemTouchHelper$RecoverAnimation0 = (RecoverAnimation)this.aDR.get(v);
            View view1 = itemTouchHelper$RecoverAnimation0.aEj.itemView;
            if(ItemTouchHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, f, f1, itemTouchHelper$RecoverAnimation0.aEn, itemTouchHelper$RecoverAnimation0.aEo)) {
                return view1;
            }
        }
        return this.mRecyclerView.findChildViewUnder(f, f1);
    }

    private ViewHolder Wwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        if(!this.aDO.hasSwipeFlag(this.mRecyclerView, recyclerView$ViewHolder0)) {
            Log.e("ItemTouchHelper", "Start swipe has been called but swiping is not enabled");
            return;
        }
        if(recyclerView$ViewHolder0.itemView.getParent() != this.mRecyclerView) {
            Log.e("ItemTouchHelper", "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.");
            return;
        }
        this.nw();
        this.aDL = 0.0f;
        this.aDK = 0.0f;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0, 1);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        if(!this.aDO.hasDragFlag(this.mRecyclerView, recyclerView$ViewHolder0)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if(recyclerView$ViewHolder0.itemView.getParent() != this.mRecyclerView) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        this.nw();
        this.aDL = 0.0f;
        this.aDK = 0.0f;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0, 2);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0, State recyclerView$State0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, int v, int v1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1, float f2, float f3) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0, int v1) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0, State recyclerView$State0) {
        float f2;
        float f1;
        this.aDW = -1;
        if(this.aDF == null) {
            f2 = 0.0f;
            f1 = 0.0f;
        }
        else {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aDE);
            float f = this.aDE[0];
            f1 = this.aDE[1];
            f2 = f;
        }
        this.aDO.onDraw(canvas0, recyclerView0, this.aDF, this.aDR, this.aDP, f2, f1);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, View view0, RecyclerView recyclerView0, State recyclerView$State0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecoverAnimation itemTouchHelper$RecoverAnimation0, int v) {

        class androidx.recyclerview.widget.ItemTouchHelper.4 implements Runnable {
            final ItemTouchHelper aEa;
            final int aEb;
            final RecoverAnimation aEd;

            androidx.recyclerview.widget.ItemTouchHelper.4(ItemTouchHelper itemTouchHelper0, RecoverAnimation itemTouchHelper$RecoverAnimation0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v) {

        class androidx.recyclerview.widget.ItemTouchHelper.3 extends RecoverAnimation {
            final ItemTouchHelper aEa;
            final int aEb;
            final ViewHolder aEc;

            androidx.recyclerview.widget.ItemTouchHelper.3(ItemTouchHelper itemTouchHelper0, ViewHolder recyclerView$ViewHolder0, int v, int v1, float f, float f1, float f2, float f3, int v2, ViewHolder recyclerView$ViewHolder1) {
            }

            @Override  // androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
    }

    private void mW() {
        this.rN = ViewConfiguration.get(this.mRecyclerView.getContext()).getScaledTouchSlop();
        this.mRecyclerView.addItemDecoration(this);
        this.mRecyclerView.addOnItemTouchListener(this.aDY);
        this.mRecyclerView.addOnChildAttachStateChangeListener(this);
        this.ns();
    }

    private void mX() {
    }

    private void ns() {
    }

    private void nt() {
    }

    boolean nu() {
    }

    boolean nv() {
    }

    void nw() {
    }

    private void nx() {
    }

    private void ny() {
        if(Build.VERSION.SDK_INT >= 21) {
            return;
        }
        if(this.mChildDrawingOrderCallback == null) {
            this.mChildDrawingOrderCallback = new ChildDrawingOrderCallback() {
                final ItemTouchHelper aEa;

                @Override  // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
                public int O00(int v, int v1) {
                }
            };
        }
        this.mRecyclerView.setChildDrawingOrderCallback(this.mChildDrawingOrderCallback);
    }

    class androidx.recyclerview.widget.ItemTouchHelper.1 implements Runnable {
        final ItemTouchHelper aEa;

        androidx.recyclerview.widget.ItemTouchHelper.1(ItemTouchHelper itemTouchHelper0) {
        }

        @Override
        public void run() {
        }
    }


    class androidx.recyclerview.widget.ItemTouchHelper.2 implements OnItemTouchListener {
        final ItemTouchHelper aEa;

        androidx.recyclerview.widget.ItemTouchHelper.2(ItemTouchHelper itemTouchHelper0) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
            this.aEa.mGestureDetector.onTouchEvent(motionEvent0);
            int v = motionEvent0.getActionMasked();
            if(v == 0) {
                this.aEa.pb = motionEvent0.getPointerId(0);
                this.aEa.aDG = motionEvent0.getX();
                this.aEa.aDH = motionEvent0.getY();
                this.aEa.nw();
                if(this.aEa.aDF == null) {
                    RecoverAnimation itemTouchHelper$RecoverAnimation0 = this.aEa.Wwwwwwwwwwwwwwwwww(motionEvent0);
                    if(itemTouchHelper$RecoverAnimation0 != null) {
                        this.aEa.aDG -= itemTouchHelper$RecoverAnimation0.aEn;
                        this.aEa.aDH -= itemTouchHelper$RecoverAnimation0.aEo;
                        this.aEa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(itemTouchHelper$RecoverAnimation0.aEj, true);
                        if(this.aEa.aDD.remove(itemTouchHelper$RecoverAnimation0.aEj.itemView)) {
                            this.aEa.aDO.clearView(this.aEa.mRecyclerView, itemTouchHelper$RecoverAnimation0.aEj);
                        }
                        this.aEa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(itemTouchHelper$RecoverAnimation0.aEj, itemTouchHelper$RecoverAnimation0.aDP);
                        this.aEa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0, this.aEa.aDQ, 0);
                    }
                }
            }
            else {
                switch(v) {
                    case 1: 
                    case 3: {
                        this.aEa.pb = -1;
                        this.aEa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0);
                        break;
                    }
                    default: {
                        if(this.aEa.pb != -1) {
                            int v1 = motionEvent0.findPointerIndex(this.aEa.pb);
                            if(v1 >= 0) {
                                this.aEa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, motionEvent0, v1);
                            }
                        }
                    }
                }
            }
            if(this.aEa.mVelocityTracker != null) {
                this.aEa.mVelocityTracker.addMovement(motionEvent0);
            }
            return this.aEa.aDF != null;
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        }
    }

}

