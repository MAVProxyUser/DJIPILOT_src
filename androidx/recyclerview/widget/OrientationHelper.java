package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

public abstract class OrientationHelper {
    public static final int HORIZONTAL;
    public static final int VERTICAL;
    private static final int aFY;
    protected final LayoutManager aFZ;
    private int aGa;
    final Rect aeW;

    private OrientationHelper(LayoutManager recyclerView$LayoutManager0) {
        this.aGa = 0x80000000;
        this.aeW = new Rect();
        this.aFZ = recyclerView$LayoutManager0;
    }

    OrientationHelper(LayoutManager recyclerView$LayoutManager0, androidx.recyclerview.widget.OrientationHelper.1 orientationHelper$10) {
    }

    public abstract void Kkkkkkkkkkkkkkkkkkkkkkkkk(View arg1, int arg2);

    public abstract int Uuuu(View arg1);

    public abstract int Uuuuu(View arg1);

    public abstract int Uuuuuu(View arg1);

    public abstract int Uuuuuuu(View arg1);

    public abstract int Uuuuuuuu(View arg1);

    public abstract int Uuuuuuuuu(View arg1);

    public static OrientationHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {

        final class androidx.recyclerview.widget.OrientationHelper.2 extends OrientationHelper {
            androidx.recyclerview.widget.OrientationHelper.2(LayoutManager recyclerView$LayoutManager0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public void Kkkkkkkkkkkkkkkkkkkkkkkkk(View view0, int v) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuu(View view0) {
                LayoutParams recyclerView$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                return this.aFZ.Xxxx(view0) + recyclerView$LayoutParams0.leftMargin + recyclerView$LayoutParams0.rightMargin;
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuuuuu(View view0) {
                LayoutParams recyclerView$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                return this.aFZ.Zzzzzzzzzzz(view0) - recyclerView$LayoutParams0.topMargin;
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public void bh(int v) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getEnd() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getEndPadding() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getMode() {
                return this.aFZ.os();
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getTotalSpace() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int oe() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int og() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int oh() {
                return this.aFZ.or();
            }
        }

    }

    public static OrientationHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0) {

        final class androidx.recyclerview.widget.OrientationHelper.1 extends OrientationHelper {
            androidx.recyclerview.widget.OrientationHelper.1(LayoutManager recyclerView$LayoutManager0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public void Kkkkkkkkkkkkkkkkkkkkkkkkk(View view0, int v) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int Uuuuuuuuu(View view0) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public void bh(int v) {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getEnd() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getEndPadding() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getMode() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int getTotalSpace() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int oe() {
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int og() {
                return this.aFZ.getWidth() - this.aFZ.getPaddingRight();
            }

            @Override  // androidx.recyclerview.widget.OrientationHelper
            public int oh() {
            }
        }

    }

    public static OrientationHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutManager recyclerView$LayoutManager0, int v) {
    }

    public abstract void bh(int arg1);

    public abstract int getEnd();

    public abstract int getEndPadding();

    public LayoutManager getLayoutManager() {
    }

    public abstract int getMode();

    public abstract int getTotalSpace();

    public void oc() {
    }

    public int od() {
        return 0x80000000 == this.aGa ? 0 : this.getTotalSpace() - this.aGa;
    }

    public abstract int oe();

    public abstract int og();

    public abstract int oh();
}

