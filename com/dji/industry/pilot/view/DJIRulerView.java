package com.dji.industry.pilot.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.Scroller;

public class DJIRulerView extends View {
    public interface OnRulerChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView arg1, int arg2, int arg3, boolean arg4);
    }

    public interface OnRulerScrollListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView arg1);
    }

    final class ScrollRunnable implements Runnable {
        private int euL;
        private int gHb;
        private int gHc;
        private boolean gHd;
        final DJIRulerView gHe;

        private ScrollRunnable(DJIRulerView dJIRulerView0, int v, int v1) {
        }

        private ScrollRunnable(int v, int v1, int v2) {
            this.gHb = 0;
            this.gHc = 0;
            this.euL = 2;
            this.gHd = false;
            this.gHb = v;
            this.gHc = v1;
            this.euL = v2;
            if(v < v1) {
                this.gHd = true;
            }
        }

        ScrollRunnable(DJIRulerView dJIRulerView0, int v, int v1, int v2, com.dji.industry.pilot.view.DJIRulerView.1 dJIRulerView$10) {
        }

        ScrollRunnable(DJIRulerView dJIRulerView0, int v, int v1, com.dji.industry.pilot.view.DJIRulerView.1 dJIRulerView$10) {
        }

        @Override
        public void run() {
            if(this.gHd) {
                if(this.gHc <= this.gHb + this.euL + 1) {
                    int v = DJIRulerView.this.fdI;
                    DJIRulerView.this.fdI = this.gHc;
                    if(DJIRulerView.this.gHa != null) {
                        DJIRulerView.this.gHa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView.this, this.gHc, v, true);
                    }
                    DJIRulerView.this.Ap = (int)(((float)this.gHc) * DJIRulerView.this.mDensity);
                    DJIRulerView.this.postInvalidate();
                    return;
                }
                DJIRulerView.this.fdI += this.euL;
                if(DJIRulerView.this.fdI >= this.gHc) {
                    int v1 = DJIRulerView.this.fdI;
                    DJIRulerView.this.fdI = this.gHc;
                    if(DJIRulerView.this.gHa != null) {
                        DJIRulerView.this.gHa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView.this, this.gHc, v1, true);
                    }
                    DJIRulerView.this.Ap = (int)(((float)this.gHc) * DJIRulerView.this.mDensity);
                    DJIRulerView.this.postInvalidate();
                    return;
                }
                DJIRulerView.this.Ap = (int)(((float)DJIRulerView.this.fdI) * DJIRulerView.this.mDensity);
                DJIRulerView.this.invalidate();
                DJIRulerView.this.postDelayed(this, 10L);
                return;
            }
            if(this.gHc + this.euL + 1 >= this.gHb) {
                int v2 = DJIRulerView.this.fdI;
                DJIRulerView.this.fdI = this.gHc;
                if(DJIRulerView.this.gHa != null) {
                    DJIRulerView.this.gHa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView.this, this.gHc, v2, true);
                }
                DJIRulerView.this.Ap = (int)(((float)this.gHc) * DJIRulerView.this.mDensity);
                DJIRulerView.this.postInvalidate();
                return;
            }
            DJIRulerView.this.fdI -= this.euL;
            if(DJIRulerView.this.fdI <= this.gHc) {
                int v3 = DJIRulerView.this.fdI;
                DJIRulerView.this.fdI = this.gHc;
                if(DJIRulerView.this.gHa != null) {
                    DJIRulerView.this.gHa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView.this, this.gHc, v3, true);
                }
                DJIRulerView.this.Ap = (int)(((float)this.gHc) * DJIRulerView.this.mDensity);
                DJIRulerView.this.postInvalidate();
                return;
            }
            DJIRulerView.this.Ap = (int)(((float)DJIRulerView.this.fdI) * DJIRulerView.this.mDensity);
            DJIRulerView.this.invalidate();
            DJIRulerView.this.postDelayed(this, 10L);
        }
    }

    protected int Ap;
    private static final String TAG;
    protected Scroller aVF;
    protected static final int eHb;
    protected int fdI;
    protected int fjL;
    protected static final int gGT;
    protected Drawable gGU;
    protected int gGV;
    protected int gGW;
    protected int gGX;
    protected final RectF gGY;
    protected OnRulerScrollListener gGZ;
    protected OnRulerChangeListener gHa;
    protected Paint gwz;
    protected Context mContext;
    protected float mDensity;
    protected int mHeight;
    protected int mInterval;
    protected int mLastTouchY;
    protected int mMaxSize;
    protected VelocityTracker mVelocityTracker;
    protected int mWidth;

    static {
    }

    public DJIRulerView(Context context0, AttributeSet attributeSet0) {
    }

    private int Illlllllllllllllllllll(float f, float f1) {
    }

    public boolean bPf() {
        return this.fdI == 0;
    }

    public boolean bPg() {
    }

    public void bPh() {
    }

    public void bPi() {
    }

    protected void bPj() {
    }

    private void bPk() {
    }

    private void bPl() {
    }

    private void bPm() {
    }

    protected void bc(Context context0) {
    }

    @Override  // android.view.View
    public void computeScroll() {
    }

    public int getCurSize() {
    }

    public int getMaxSize() {
        return this.mMaxSize;
    }

    public void go() {
    }

    public void hide() {
    }

    protected void initAttributes(AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        this.bPk();
        this.mVelocityTracker.addMovement(motionEvent0);
        switch(motionEvent0.getAction()) {
            case 0: {
                this.bPm();
                if(!this.aVF.isFinished()) {
                    this.aVF.abortAnimation();
                }
                this.mLastTouchY = (int)motionEvent0.getY();
                OnRulerScrollListener dJIRulerView$OnRulerScrollListener0 = this.gGZ;
                if(dJIRulerView$OnRulerScrollListener0 != null) {
                    dJIRulerView$OnRulerScrollListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
                return true;
            }
            case 2: {
                int v1 = (int)motionEvent0.getY();
                int v2 = this.mLastTouchY - v1;
                this.mLastTouchY = v1;
                this.xC(v2);
                return true;
            }
            case 1: 
            case 3: {
                this.mVelocityTracker.computeCurrentVelocity(1000, ((float)this.gGX));
                int v = (int)this.mVelocityTracker.getYVelocity();
                if(Math.abs(v) > this.fjL) {
                    this.aVF.fling(0, this.Ap, 0, -v, 0, 0, 0, ((int)(((float)(this.mMaxSize + 1)) * this.mDensity)));
                }
                else {
                    OnRulerScrollListener dJIRulerView$OnRulerScrollListener1 = this.gGZ;
                    if(dJIRulerView$OnRulerScrollListener1 != null) {
                        dJIRulerView$OnRulerScrollListener1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                    }
                }
                this.bPl();
                return true;
            }
            default: {
                return true;
            }
        }
    }

    public void setCurSize(int v) {
    }

    public void setCurSizeNow(int v) {
    }

    public void setMaxSize(int v) {
    }

    public void setOnChangeListener(OnRulerChangeListener dJIRulerView$OnRulerChangeListener0) {
        this.gHa = dJIRulerView$OnRulerChangeListener0;
    }

    public void setOnScrollListener(OnRulerScrollListener dJIRulerView$OnRulerScrollListener0) {
    }

    public void show() {
    }

    public int xA(int v) {
    }

    private void xB(int v) {
    }

    private void xC(int v) {
        int v1 = (int)(((float)(this.mMaxSize + 1)) * this.mDensity);
        this.Ap += v;
        int v2 = this.Ap;
        if(v2 < 0) {
            this.Ap = 0;
        }
        else if(v2 > v1) {
            this.Ap = v1;
        }
        this.xB(this.Ap);
        this.postInvalidate();
    }

    public int xz(int v) {
    }

    class com.dji.industry.pilot.view.DJIRulerView.1 {
    }

}

