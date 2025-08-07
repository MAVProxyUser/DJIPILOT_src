package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

public class NestedScrollingChildHelper {
    private ViewParent XR;
    private ViewParent XS;
    private boolean XU;
    private int[] XV;
    private final View mView;

    public NestedScrollingChildHelper(View view0) {
    }

    private ViewParent Cccccc(int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int[] arr_v, int v4, int[] arr_v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ViewParent viewParent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int[] arr_v, int v4, int[] arr_v1) {
    }

    public boolean dispatchNestedFling(float f, float f1, boolean z) {
    }

    public boolean dispatchNestedPreFling(float f, float f1) {
        if(this.isNestedScrollingEnabled()) {
            ViewParent viewParent0 = this.Cccccc(0);
            return viewParent0 == null ? false : ViewParentCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewParent0, this.mView, f, f1);
        }
        return false;
    }

    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
    }

    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1, int v2) {
    }

    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, v2, v3, arr_v, 0, null);
    }

    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v, int v4) {
    }

    public boolean hasNestedScrollingParent() {
    }

    public boolean hasNestedScrollingParent(int v) {
    }

    private int[] hn() {
        if(this.XV == null) {
            this.XV = new int[2];
        }
        return this.XV;
    }

    public boolean isNestedScrollingEnabled() {
    }

    public void onDetachedFromWindow() {
    }

    public void onStopNestedScroll(View view0) {
        ViewCompat.Illlllll(this.mView);
    }

    public void setNestedScrollingEnabled(boolean z) {
    }

    public boolean startNestedScroll(int v) {
    }

    public boolean startNestedScroll(int v, int v1) {
    }

    public void stopNestedScroll() {
    }

    public void stopNestedScroll(int v) {
    }
}

