package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

public class PagerSnapHelper extends SnapHelper {
    private OrientationHelper aFw;
    private OrientationHelper aFx;
    private static final int aGb;

    @Override  // androidx.recyclerview.widget.SnapHelper
    protected LinearSmoothScroller Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {

        class androidx.recyclerview.widget.PagerSnapHelper.1 extends LinearSmoothScroller {
            final PagerSnapHelper aGc;

            androidx.recyclerview.widget.PagerSnapHelper.1(PagerSnapHelper pagerSnapHelper0, Context context0) {
            }

            @Override  // androidx.recyclerview.widget.LinearSmoothScroller
            protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMetrics displayMetrics0) {
            }

            @Override  // androidx.recyclerview.widget.LinearSmoothScroller
            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, State recyclerView$State0, Action recyclerView$SmoothScroller$Action0) {
            }

            @Override  // androidx.recyclerview.widget.LinearSmoothScroller
            protected int bg(int v) {
            }
        }

    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, OrientationHelper orientationHelper0) {
    }

    private OrientationHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {
    }

    private OrientationHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, View view0, OrientationHelper orientationHelper0) {
        int v = orientationHelper0.Uuuuuuuuu(view0) + orientationHelper0.Uuuuu(view0) / 2;
        return recyclerView$LayoutManager0.getClipToPadding() ? v - (orientationHelper0.oe() + orientationHelper0.getTotalSpace() / 2) : v - orientationHelper0.getEnd() / 2;
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, OrientationHelper orientationHelper0) {
    }

    @Override  // androidx.recyclerview.widget.SnapHelper
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, int v, int v1) {
    }

    @Override  // androidx.recyclerview.widget.SnapHelper
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {
    }

    @Override  // androidx.recyclerview.widget.SnapHelper
    public int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, View view0) {
    }
}

