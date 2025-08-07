package com.meetme.android.horizontallistview;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.EdgeEffect;
import android.widget.ListAdapter;
import android.widget.Scroller;
import java.util.List;
import java.util.Queue;

public class HorizontalListView extends AdapterView {
    class GestureListener extends GestureDetector.SimpleOnGestureListener {
        final HorizontalListView itD;

        private GestureListener(HorizontalListView horizontalListView0) {
        }

        GestureListener(com.meetme.android.horizontallistview.HorizontalListView.1 horizontalListView$10) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public void onLongPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        }
    }

    static final class HoneycombPlus {
        static {
        }

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scroller scroller0, float f) {
        }
    }

    static final class IceCreamSandwichPlus {
        static {
        }

        public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scroller scroller0) {
        }
    }

    public interface OnScrollStateChangedListener {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class ScrollState extends Enum {
            public static final enum ScrollState SCROLL_STATE_FLING;
            public static final enum ScrollState SCROLL_STATE_IDLE;
            public static final enum ScrollState SCROLL_STATE_TOUCH_SCROLL;
            private static final ScrollState[] itE;

            static {
            }

            private ScrollState(String s, int v) {
            }

            public static ScrollState valueOf(String s) {
            }

            public static ScrollState[] values() {
            }
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollState arg1);
    }

    public interface RunningOutOfDataListener {
        void cDa();
    }

    protected ListAdapter O00000;
    private Rect aNW;
    private GestureDetector dDe;
    private static final int isX;
    private static final int isY;
    private static final float isZ;
    private boolean itA;
    private DataSetObserver itB;
    private Runnable itC;
    private static final float ita;
    private static final String itb;
    private static final String itc;
    protected Scroller itd;
    private final GestureListener ite;
    private int itg;
    private List ith;
    private boolean iti;
    private View itj;
    protected int itk;
    protected int itl;
    private Integer itm;
    private int itn;
    private int ito;
    private int itp;
    private int itq;
    private RunningOutOfDataListener itr;
    private int its;
    private boolean itt;
    private OnScrollStateChangedListener itu;
    private ScrollState itv;
    private EdgeEffect itw;
    private EdgeEffect itx;
    private int ity;
    private boolean itz;
    private Drawable mDivider;
    private int mDividerWidth;
    private View.OnClickListener rt;

    public HorizontalListView(Context context0, AttributeSet attributeSet0) {
    }

    private void CC(int v) {
    }

    private View CD(int v) {
    }

    private boolean CE(int v) {
    }

    private void CF(int v) {
    }

    private void CG(int v) {
    }

    private void CH(int v) {
    }

    private View CI(int v) {
        int v1 = this.ito;
        if(v >= v1 && v <= this.itp) {
            this.getChildAt(v - v1);
        }
        return null;
    }

    private boolean CJ(int v) {
    }

    public void CK(int v) {
        this.itd.startScroll(this.itl, 0, v - this.itl, 0);
        this.setCurrentScrollState(ScrollState.SCROLL_STATE_FLING);
        this.requestLayout();
    }

    private void CL(int v) {
    }

    private void Illllllllllllllllllllllll(View view0, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
        int v1 = this.O00000.getItemViewType(v);
        if(this.CE(v1)) {
            ((Queue)this.ith.get(v1)).offer(view0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    static View.OnClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Rect rect0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0, boolean z) {
        horizontalListView0.itt = z;
        return z;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0, int v, int v1) {
    }

    static GestureDetector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0, ScrollState horizontalListView$OnScrollStateChangedListener$ScrollState0) {
        horizontalListView0.setCurrentScrollState(horizontalListView$OnScrollStateChangedListener$ScrollState0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0, Boolean boolean0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HorizontalListView horizontalListView0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RunningOutOfDataListener horizontalListView$RunningOutOfDataListener0, int v) {
    }

    private void bT(View view0) {
    }

    private ViewGroup.LayoutParams bU(View view0) {
    }

    private void bb(int v, int v1) {
        while(v + v1 + this.mDividerWidth < this.getWidth() && this.itp + 1 < this.O00000.getCount()) {
            ++this.itp;
            if(this.ito < 0) {
                this.ito = this.itp;
            }
            View view0 = this.O00000.getView(this.itp, this.CD(this.itp), this);
            this.Illllllllllllllllllllllll(view0, -1);
            v += (this.itp == 0 ? 0 : this.mDividerWidth) + view0.getMeasuredWidth();
            this.cCY();
        }
    }

    private void bc(int v, int v1) {
    }

    private int bd(int v, int v1) {
        int v2 = this.getChildCount();
        for(int v3 = 0; v3 < v2; ++v3) {
            this.getChildAt(v3).getHitRect(this.aNW);
            if(this.aNW.contains(v, v1)) {
                return v3;
            }
        }
        return -1;
    }

    private void cCT() {
        this.setOnTouchListener(new View.OnTouchListener() {
            final HorizontalListView itD;

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        });
    }

    private float cCU() {
    }

    private boolean cCV() {
        if(this.CJ(this.itp)) {
            View view0 = this.getRightmostChild();
            if(view0 != null) {
                int v = this.itn;
                this.itn = this.itk + (view0.getRight() - this.getPaddingLeft()) - this.getRenderWidth();
                if(this.itn < 0) {
                    this.itn = 0;
                }
                return this.itn != v;
            }
        }
        return false;
    }

    private void cCW() {
    }

    private void cCX() {
    }

    private void cCY() {
    }

    private boolean cCZ() {
        return this.O00000 != null && !this.O00000.isEmpty() && this.itn > 0;
    }

    private void dS(Boolean boolean0) {
    }

    public void destroy() {
    }

    @Override  // android.view.ViewGroup
    protected void dispatchDraw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    protected void dispatchSetPressed(boolean z) {
    }

    @Override  // android.widget.AdapterView
    public Adapter getAdapter() {
    }

    public ListAdapter getAdapter() {
        return this.O00000;
    }

    @Override  // android.widget.AdapterView
    public int getFirstVisiblePosition() {
    }

    @Override  // android.widget.AdapterView
    public int getLastVisiblePosition() {
    }

    @Override  // android.view.View
    protected float getLeftFadingEdgeStrength() {
    }

    private View getLeftmostChild() {
    }

    private int getRenderHeight() {
    }

    private int getRenderWidth() {
    }

    @Override  // android.view.View
    protected float getRightFadingEdgeStrength() {
        int v = this.getHorizontalFadingEdgeLength();
        int v1 = this.itk;
        int v2 = this.itn;
        if(v1 == v2) {
            return 0.0f;
        }
        return v2 - v1 >= v ? 1.0f : ((float)(v2 - v1)) / ((float)v);
    }

    private View getRightmostChild() {
        return this.getChildAt(this.getChildCount() - 1);
    }

    @Override  // android.widget.AdapterView
    public View getSelectedView() {
        return this.CI(this.itq);
    }

    private void initView() {
    }

    protected boolean onDown(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        this.Kkkkkkkkkkkkkkkkkkk(canvas0);
    }

    protected boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
    }

    @Override  // android.widget.AdapterView
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private void reset() {
        this.initView();
        this.removeAllViewsInLayout();
        this.requestLayout();
    }

    @Override  // android.widget.AdapterView
    public void setAdapter(Adapter adapter0) {
    }

    public void setAdapter(ListAdapter listAdapter0) {
    }

    private void setCurrentScrollState(ScrollState horizontalListView$OnScrollStateChangedListener$ScrollState0) {
    }

    public void setDivider(Drawable drawable0) {
    }

    public void setDividerWidth(int v) {
    }

    @Override  // android.widget.AdapterView
    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.rt = view$OnClickListener0;
    }

    public void setOnScrollStateChangedListener(OnScrollStateChangedListener horizontalListView$OnScrollStateChangedListener0) {
    }

    @Override  // android.widget.AdapterView
    public void setSelection(int v) {
    }

    class com.meetme.android.horizontallistview.HorizontalListView.2 extends DataSetObserver {
        final HorizontalListView itD;

        com.meetme.android.horizontallistview.HorizontalListView.2(HorizontalListView horizontalListView0) {
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
        }

        @Override  // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }


    class com.meetme.android.horizontallistview.HorizontalListView.3 implements Runnable {
        final HorizontalListView itD;

        com.meetme.android.horizontallistview.HorizontalListView.3(HorizontalListView horizontalListView0) {
        }

        @Override
        public void run() {
        }
    }

}

