package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

public abstract class SnapHelper extends OnFlingListener {
    static final float aFj;
    private Scroller aHI;
    RecyclerView mRecyclerView;
    private final OnScrollListener mScrollListener;

    public int[] QQOOO(int v, int v1) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnFlingListener
    public boolean QQOOOOOOOO(int v, int v1) {
    }

    protected SmoothScroller Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {
    }

    protected LinearSmoothScroller Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {

        class androidx.recyclerview.widget.SnapHelper.2 extends LinearSmoothScroller {
            final SnapHelper aHK;

            androidx.recyclerview.widget.SnapHelper.2(SnapHelper snapHelper0, Context context0) {
            }

            @Override  // androidx.recyclerview.widget.LinearSmoothScroller
            protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMetrics displayMetrics0) {
            }

            @Override  // androidx.recyclerview.widget.LinearSmoothScroller
            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, State recyclerView$State0, Action recyclerView$SmoothScroller$Action0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, int v, int v1) {
    }

    public abstract int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager arg1, int arg2, int arg3);

    public abstract View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) throws IllegalStateException {
        RecyclerView recyclerView1 = this.mRecyclerView;
        if(recyclerView1 == recyclerView0) {
            return;
        }
        if(recyclerView1 != null) {
            this.mX();
        }
        this.mRecyclerView = recyclerView0;
        if(this.mRecyclerView != null) {
            this.mW();
            this.aHI = new Scroller(this.mRecyclerView.getContext(), new DecelerateInterpolator());
            this.ph();
        }
    }

    public abstract int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager arg1, View arg2);

    private void mW() throws IllegalStateException {
        if(this.mRecyclerView.getOnFlingListener() == null) {
            this.mRecyclerView.addOnScrollListener(this.mScrollListener);
            this.mRecyclerView.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    private void mX() {
    }

    void ph() {
    }

    class androidx.recyclerview.widget.SnapHelper.1 extends OnScrollListener {
        boolean aHJ;
        final SnapHelper aHK;

        androidx.recyclerview.widget.SnapHelper.1(SnapHelper snapHelper0) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
        }
    }

}

