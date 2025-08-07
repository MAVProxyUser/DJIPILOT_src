package androidx.transition;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.widget.FrameLayout;

class GhostViewApi14 extends View implements GhostViewImpl {
    Matrix aNA;
    private final ViewTreeObserver.OnPreDrawListener aNB;
    ViewGroup aNx;
    View aNy;
    int aNz;
    private int mDeltaX;
    private int mDeltaY;
    private final Matrix mMatrix;
    final View mView;

    GhostViewApi14(View view0) {
        super(view0.getContext());
        this.mMatrix = new Matrix();
        this.aNB = new ViewTreeObserver.OnPreDrawListener() {
            final GhostViewApi14 aNC;

            @Override  // android.view.ViewTreeObserver$OnPreDrawListener
            public boolean onPreDraw() {
            }
        };
        this.mView = view0;
        this.setLayerType(2, null);
    }

    private static FrameLayout Wwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
        while(!(viewGroup0 instanceof FrameLayout)) {
            ViewParent viewParent0 = viewGroup0.getParent();
            if(!(viewParent0 instanceof ViewGroup)) {
                return null;
            }
            viewGroup0 = (ViewGroup)viewParent0;
        }
        return (FrameLayout)viewGroup0;
    }

    @Override  // androidx.transition.GhostViewImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        this.aNx = viewGroup0;
        this.aNy = view0;
    }

    static GhostViewImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewGroup viewGroup0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, GhostViewApi14 ghostViewApi140) {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        GhostViewApi14.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mView, this);
        int[] arr_v = new int[2];
        int[] arr_v1 = new int[2];
        this.getLocationOnScreen(arr_v);
        this.mView.getLocationOnScreen(arr_v1);
        arr_v1[0] = (int)(((float)arr_v1[0]) - this.mView.getTranslationX());
        arr_v1[1] = (int)(((float)arr_v1[1]) - this.mView.getTranslationY());
        this.mDeltaX = arr_v1[0] - arr_v[0];
        this.mDeltaY = arr_v1[1] - arr_v[1];
        this.mView.getViewTreeObserver().addOnPreDrawListener(this.aNB);
        this.mView.setVisibility(4);
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
        this.mView.getViewTreeObserver().removeOnPreDrawListener(this.aNB);
        this.mView.setVisibility(0);
        GhostViewApi14.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mView, null);
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View, androidx.transition.GhostViewImpl
    public void setVisibility(int v) {
    }

    static GhostViewApi14 sometimesNaive(View view0) {
    }

    static void tooSimple(View view0) {
    }
}

