package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

public final class ScrollerCompat {
    OverScroller acg;

    ScrollerCompat(Context context0, Interpolator interpolator0) {
    }

    public static ScrollerCompat Kkkkkkkkkkkkkkkkk(Context context0) {
    }

    public static ScrollerCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Interpolator interpolator0) {
    }

    public void abortAnimation() {
    }

    public boolean computeScrollOffset() {
    }

    public void fling(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
    }

    public void fling(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9) {
    }

    public float getCurrVelocity() {
    }

    @Deprecated
    public int getCurrX() {
        return this.acg.getCurrX();
    }

    public int getCurrY() {
    }

    @Deprecated
    public int getFinalX() {
        return this.acg.getFinalX();
    }

    public int getFinalY() {
    }

    public boolean isFinished() {
    }

    public boolean isOverScrolled() {
    }

    @Deprecated
    public void notifyHorizontalEdgeReached(int v, int v1, int v2) {
        this.acg.notifyHorizontalEdgeReached(v, v1, v2);
    }

    public void notifyVerticalEdgeReached(int v, int v1, int v2) {
    }

    public boolean springBack(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    public void startScroll(int v, int v1, int v2, int v3) {
    }

    public void startScroll(int v, int v1, int v2, int v3, int v4) {
    }
}

