package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

public class LinearSmoothScroller extends SmoothScroller {
    private static final boolean DEBUG;
    private static final String TAG;
    private static final float aFj;
    private static final int aFk;
    public static final int aFl;
    public static final int aFm;
    public static final int aFn;
    private static final float aFo;
    protected final LinearInterpolator aFp;
    protected final DecelerateInterpolator aFq;
    protected PointF aFr;
    private final float aFs;
    protected int aFt;
    protected int aFu;

    public LinearSmoothScroller(Context context0) {
    }

    public int Kkkkkkkkkkkkkkkkkkkkkkkkkk(View view0, int v) {
    }

    private int OO000000(int v, int v1) {
    }

    public int Www(View view0, int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMetrics displayMetrics0) {
        return 25.0f / ((float)displayMetrics0.densityDpi);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$SmoothScroller
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, State recyclerView$State0, Action recyclerView$SmoothScroller$Action0) {
        if(this.getChildCount() == 0) {
            this.stop();
            return;
        }
        this.aFt = this.OO000000(this.aFt, v);
        this.aFu = this.OO000000(this.aFu, v1);
        if(this.aFt == 0 && this.aFu == 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$SmoothScroller$Action0);
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$SmoothScroller
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, State recyclerView$State0, Action recyclerView$SmoothScroller$Action0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action recyclerView$SmoothScroller$Action0) {
    }

    protected int bf(int v) {
    }

    protected int bg(int v) {
        return (int)Math.ceil(((float)Math.abs(v)) * this.aFs);
    }

    protected int nY() {
    }

    protected int nZ() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$SmoothScroller
    protected void onStart() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$SmoothScroller
    protected void onStop() {
    }
}

