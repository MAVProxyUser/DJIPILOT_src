package androidx.customview.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;

public class ViewDragHelper {
    public static abstract class Callback {
        public int clampViewPositionHorizontal(View view0, int v, int v1) {
        }

        public int clampViewPositionVertical(View view0, int v, int v1) {
        }

        public int getOrderedChildIndex(int v) {
        }

        public int getViewHorizontalDragRange(View view0) {
        }

        public int getViewVerticalDragRange(View view0) {
        }

        public void onEdgeDragStarted(int v, int v1) {
        }

        public boolean onEdgeLock(int v) {
        }

        public void onEdgeTouched(int v, int v1) {
        }

        public void onViewCaptured(View view0, int v) {
        }

        public void onViewDragStateChanged(int v) {
        }

        public void onViewPositionChanged(View view0, int v, int v1, int v2, int v3) {
        }

        public void onViewReleased(View view0, float f, float f1) {
        }

        public abstract boolean tryCaptureView(View arg1, int arg2);
    }

    public static final int EDGE_BOTTOM;
    public static final int EDGE_LEFT;
    public static final int EDGE_RIGHT;
    public static final int EDGE_TOP;
    public static final int INVALID_POINTER;
    public static final int STATE_DRAGGING;
    public static final int STATE_IDLE;
    public static final int STATE_SETTLING;
    private static final String TAG;
    private OverScroller acg;
    public static final int adA;
    private static final int adB;
    private static final int adC;
    private static final int adD;
    private int adE;
    private float[] adF;
    private float[] adG;
    private float[] adH;
    private float[] adI;
    private int[] adJ;
    private int[] adK;
    private int[] adL;
    private int adM;
    private float adN;
    private float adO;
    private int adP;
    private int adQ;
    private final Callback adR;
    private View adS;
    private boolean adT;
    private final ViewGroup adU;
    private static final Interpolator adV;
    private final Runnable adW;
    public static final int adx;
    public static final int ady;
    public static final int adz;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private int pb;

    static {
    }

    private ViewDragHelper(Context context0, ViewGroup viewGroup0, Callback viewDragHelper$Callback0) {
    }

    public boolean IIlllllll(boolean z) {
    }

    private int Illllllllllllllllllllll(int v, int v1) {
    }

    public View Illlllllllllllllllllllll(int v, int v1) {
        for(int v2 = this.adU.getChildCount() - 1; v2 >= 0; --v2) {
            View view0 = this.adU.getChildAt(this.adR.getOrderedChildIndex(v2));
            if(v >= view0.getLeft() && v < view0.getRight() && v1 >= view0.getTop() && v1 < view0.getBottom()) {
                return view0;
            }
        }
        return null;
    }

    public boolean Illllllllllllllllllllllll(int v, int v1) {
    }

    public boolean Illlllllllllllllllllllllll(int v, int v1) {
    }

    public boolean Illllllllllllllllllllllllll(int v, int v1) {
    }

    public boolean Illlllllllllllllllllllllllll(int v, int v1) {
    }

    private float Kkkkkkkkkkkkkkkk(float f) {
    }

    public void Kkkkkkkkkkkkkkkkk(float f) {
    }

    boolean Wwwwwww(View view0, int v) {
    }

    public void Wwwwwwww(View view0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        int v4 = this.adS.getLeft();
        int v5 = this.adS.getTop();
        if(v2 != 0) {
            v = this.adR.clampViewPositionHorizontal(this.adS, v, v2);
            ViewCompat.Wwwwwwwwwwwwwww(this.adS, v - v4);
        }
        if(v3 != 0) {
            v1 = this.adR.clampViewPositionVertical(this.adS, v1, v3);
            ViewCompat.Wwwwwwwwwwwwwwwww(this.adS, v1 - v5);
        }
        if(v2 != 0 || v3 != 0) {
            this.adR.onViewPositionChanged(this.adS, v, v1, v - v4, v1 - v5);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v) {
        int v1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, v, 1) ? 1 : 0;
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f1, f, v, 4)) {
            v1 |= 4;
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, v, 2)) {
            v1 |= 2;
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f1, f, v, 8)) {
            v1 |= 8;
        }
        if(v1 != 0) {
            this.adK[v] |= v1;
            this.adR.onEdgeDragStarted(v1, v);
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1) {
    }

    public static ViewDragHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, float f, Callback viewDragHelper$Callback0) {
        ViewDragHelper viewDragHelper0 = ViewDragHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, viewDragHelper$Callback0);
        viewDragHelper0.mTouchSlop = (int)(((float)viewDragHelper0.mTouchSlop) * (1.0f / f));
        return viewDragHelper0;
    }

    public static ViewDragHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Callback viewDragHelper$Callback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v, int v1) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, int v, int v1, int v2, int v3) {
    }

    public void abort() {
        this.cancel();
        if(this.adE == 2) {
            int v = this.acg.getCurrX();
            int v1 = this.acg.getCurrY();
            this.acg.abortAnimation();
            int v2 = this.acg.getCurrX();
            int v3 = this.acg.getCurrY();
            this.adR.onViewPositionChanged(this.adS, v2, v3, v2 - v, v3 - v1);
        }
        this.q(0);
    }

    public void cancel() {
        this.pb = -1;
        this.iS();
        VelocityTracker velocityTracker0 = this.mVelocityTracker;
        if(velocityTracker0 != null) {
            velocityTracker0.recycle();
            this.mVelocityTracker = null;
        }
    }

    public int getTouchSlop() {
        return this.mTouchSlop;
    }

    public float iN() {
        return this.adO;
    }

    public int iO() {
    }

    public int iP() {
    }

    public View iQ() {
    }

    public int iR() {
    }

    private void iS() {
    }

    private void iT() {
    }

    public void m(int v) {
    }

    private void n(int v) {
        if(this.adF != null && (this.p(v))) {
            this.adF[v] = 0.0f;
            this.adG[v] = 0.0f;
            this.adH[v] = 0.0f;
            this.adI[v] = 0.0f;
            this.adJ[v] = 0;
            this.adK[v] = 0;
            this.adL[v] = 0;
            this.adM &= ~(1 << v);
        }
    }

    private void o(int v) {
    }

    public boolean p(int v) {
    }

    void q(int v) {
    }

    public boolean r(int v) {
    }

    public boolean s(int v) {
    }

    private boolean u(int v) {
    }

    final class androidx.customview.widget.ViewDragHelper.1 implements Interpolator {
        @Override  // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
        }
    }


    class androidx.customview.widget.ViewDragHelper.2 implements Runnable {
        final ViewDragHelper adX;

        androidx.customview.widget.ViewDragHelper.2(ViewDragHelper viewDragHelper0) {
        }

        @Override
        public void run() {
        }
    }

}

