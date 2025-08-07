package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

public class LinearSnapHelper extends SnapHelper {
    private static final float aFv;
    private OrientationHelper aFw;
    private OrientationHelper aFx;

    private OrientationHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, OrientationHelper orientationHelper0) {
        int v = recyclerView$LayoutManager0.getChildCount();
        if(v == 0) {
            return 1.0f;
        }
        View view0 = null;
        View view1 = null;
        int v2 = 0x7FFFFFFF;
        int v3 = 0x80000000;
        for(int v1 = 0; v1 < v; ++v1) {
            View view2 = recyclerView$LayoutManager0.getChildAt(v1);
            int v4 = recyclerView$LayoutManager0.Xxxxxxxxxxx(view2);
            if(v4 != -1) {
                if(v4 < v2) {
                    view0 = view2;
                    v2 = v4;
                }
                if(v4 > v3) {
                    view1 = view2;
                    v3 = v4;
                }
            }
        }
        if(view0 != null && view1 != null) {
            int v5 = Math.min(orientationHelper0.Uuuuuuuuu(view0), orientationHelper0.Uuuuuuuuu(view1));
            int v6 = Math.max(orientationHelper0.Uuuuuuuu(view0), orientationHelper0.Uuuuuuuu(view1)) - v5;
            return v6 == 0 ? 1.0f : ((float)v6) * 1.0f / ((float)(v3 - v2 + 1));
        }
        return 1.0f;
    }

    private OrientationHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {
        if(this.aFw == null || this.aFw.aFZ != recyclerView$LayoutManager0) {
            this.aFw = OrientationHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0);
        }
        return this.aFw;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, View view0, OrientationHelper orientationHelper0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, OrientationHelper orientationHelper0, int v, int v1) {
        int[] arr_v = this.QQOOO(v, v1);
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0, orientationHelper0);
        if((f <= 0.0f)) {
            return 0;
        }
        return Math.abs(arr_v[0]) <= Math.abs(arr_v[1]) ? Math.round(((float)arr_v[1]) / f) : Math.round(((float)arr_v[0]) / f);
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, OrientationHelper orientationHelper0) {
    }

    @Override  // androidx.recyclerview.widget.SnapHelper
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, int v, int v1) {
        int v5;
        int v4;
        if(!(recyclerView$LayoutManager0 instanceof ScrollVectorProvider)) {
            return -1;
        }
        int v2 = recyclerView$LayoutManager0.getItemCount();
        if(v2 == 0) {
            return -1;
        }
        View view0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0);
        if(view0 == null) {
            return -1;
        }
        int v3 = recyclerView$LayoutManager0.Xxxxxxxxxxx(view0);
        if(v3 == -1) {
            return -1;
        }
        PointF pointF0 = ((ScrollVectorProvider)recyclerView$LayoutManager0).bb(v2 - 1);
        if(pointF0 == null) {
            return -1;
        }
        if(recyclerView$LayoutManager0.nC()) {
            v4 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0), v, 0);
            if((pointF0.x < 0.0f)) {
                v4 = -v4;
            }
        }
        else {
            v4 = 0;
        }
        if(recyclerView$LayoutManager0.nD()) {
            v5 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0), 0, v1);
            if((pointF0.y < 0.0f)) {
                v5 = -v5;
            }
        }
        else {
            v5 = 0;
        }
        if(recyclerView$LayoutManager0.nD()) {
            v4 = v5;
        }
        if(v4 == 0) {
            return -1;
        }
        int v6 = v3 + v4 >= 0 ? v3 + v4 : 0;
        return v6 < v2 ? v6 : v2 - 1;
    }

    @Override  // androidx.recyclerview.widget.SnapHelper
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {
        if(recyclerView$LayoutManager0.nD()) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0));
        }
        return recyclerView$LayoutManager0.nC() ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$LayoutManager0)) : null;
    }

    @Override  // androidx.recyclerview.widget.SnapHelper
    public int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, View view0) {
    }
}

