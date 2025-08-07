package com.dji.industry.pilot.manualflight.livevideo.widgets.focal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;

public class FocalZoomSliderView extends View {
    private static final String TAG;
    private Paint diY;
    private int dwT;
    private boolean fae;
    private static final int fiY;
    private static final int fiZ;
    private int fjA;
    private int fjB;
    private int fjC;
    private int fjD;
    private float fjE;
    private float fjF;
    private float fjG;
    private float fjH;
    private float fjI;
    private float fjJ;
    private float fjK;
    private int fjL;
    private int fjM;
    private float fjN;
    private float fjO;
    private boolean fjP;
    private boolean fjQ;
    private float fjR;
    private float fjS;
    private long fjT;
    private boolean fjU;
    private static final int fja;
    private static final int fjb;
    private static final int fjc;
    private float fjd;
    private float fje;
    private float fjf;
    private float fjg;
    private float fjh;
    private int fji;
    private int fjj;
    private Paint fjk;
    private Paint fjl;
    private Paint fjm;
    private Paint fjn;
    private int fjo;
    private int fjp;
    private int fjq;
    private int fjr;
    private int fjs;
    private int fjt;
    private int fju;
    private int fjv;
    private int fjw;
    private int fjx;
    private int fjy;
    private int fjz;
    private float mDensity;
    private Handler mHandler;
    private VelocityTracker mVelocityTracker;

    public FocalZoomSliderView(Context context0, AttributeSet attributeSet0) {
    }

    private void Cc(float f) {
    }

    private void Ccc(float f) {
        if(this.fjg != f) {
            this.fjg = f;
            this.bin();
        }
        if(SystemClock.uptimeMillis() - this.fjT < ((long)this.getFocalTouchTimeout())) {
            Handler handler0 = this.mHandler;
            if(handler0 != null) {
                handler0.removeMessages(0);
            }
            this.iq(true);
            return;
        }
        this.iq(false);
    }

    private void Mmmmmmmmmmm(float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
        float f = ((float)this.fji) / 2.0f;
        Paint.FontMetrics paint$FontMetrics0 = this.fjk.getFontMetrics();
        canvas0.drawText(((int)this.fjd) + "X", f, this.fjE - paint$FontMetrics0.bottom, this.fjk);
        canvas0.drawText(((int)this.fje) + "X", f, this.fjG - paint$FontMetrics0.top, this.fjk);
        if(((int)this.fjf) != -1) {
            canvas0.drawText(((int)this.fjf) + "X", f, this.fjF - paint$FontMetrics0.bottom, this.fjk);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocalZoomSliderView focalZoomSliderView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z, boolean z1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocalZoomSliderView focalZoomSliderView0) {
    }

    private void aSU() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.FocalZoomSliderView.1 implements Handler.Callback {
            final FocalZoomSliderView fjV;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.FocalZoomSliderView.1(FocalZoomSliderView focalZoomSliderView0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    private void anG() {
    }

    private void bik() {
    }

    private void bil() {
        this.fjj = this.getHeight();
        this.fji = this.getWidth();
        this.fjE = ((float)this.fju) * this.mDensity + ((float)this.fju) * this.mDensity / 2.0f + ((float)this.fjs) * this.mDensity;
        this.fjF = ((float)this.fjj) / 2.0f + ((float)this.fju) * this.mDensity / 2.0f;
        this.fjG = ((float)this.fjj) - ((float)this.fju) * this.mDensity - ((float)this.fju) * this.mDensity / 2.0f - ((float)this.fjs) * this.mDensity;
        this.fjH = ((float)this.fjs) * this.mDensity;
        this.fjI = ((float)this.fjj) - ((float)this.fjs) * this.mDensity;
        this.fjJ = this.fjE - ((float)this.fju) * this.mDensity;
        this.fjK = this.fjG - ((float)this.fjD) * this.mDensity / 2.0f;
    }

    private void bim() {
    }

    private void bin() {
    }

    private void drawBackground(Canvas canvas0) {
    }

    private float getCurrentSliderY() {
    }

    public float getCurrentTimesValue() {
    }

    private int getFocalTouchTimeout() {
    }

    private void iq(boolean z) {
    }

    public static void lambda$CBuZtK96YmTW6WNGtsVNnrKH5nY(FocalZoomSliderView focalZoomSliderView0, float f) {
        focalZoomSliderView0.Cc(f);
    }

    public static void lambda$zjgZzOsAtUxrg53yMzFTaSLTdlM(FocalZoomSliderView focalZoomSliderView0, float f) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private void setCurrentValue(float f) {
    }

    private void setCurrentValueByClick(float f) {
        float f6;
        float f1 = f - ((float)this.fjD) * this.mDensity / 2.0f;
        float f2 = this.fjK;
        float f3 = this.fjJ;
        float f4 = (f2 - f3) / 2.0f;
        float f5 = this.fjf;
        if(f5 != -1.0f) {
            if((f1 <= this.fjE)) {
                f6 = this.fjd;
            }
            else if((f1 >= this.fjG)) {
                f6 = this.fje;
            }
            else {
                float f7 = f1 - f3;
                f6 = f7 <= f4 ? this.fjd - f7 / f4 * (this.fjd - f5) : f5 - (f7 - f4) / f4 * (f5 - this.fje);
            }
        }
        else if((f1 <= this.fjE)) {
            f6 = this.fjd;
        }
        else if((f1 >= this.fjG)) {
            f6 = this.fje;
        }
        else {
            f6 = this.fjd - (f1 - f3) / (f2 - f3) * (this.fjd - this.fje);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f6, true);
    }

    private void setCurrentValueByMove(float f) {
    }

    public void setHighLevelValue(float f) {
        if(this.fjd != f) {
            this.fjd = f;
            this.fjU = true;
            this.invalidate();
        }
    }

    public void setKeyIndex(int v) {
    }

    public void setLowLevelValue(float f) {
        if(this.fje != f) {
            this.fje = f;
            this.fjU = true;
            this.invalidate();
        }
    }

    public void setMiddleLevelValue(float f) {
    }

    public void setStep(float f) {
        this.fjO = f;
    }

    public void setTrackingStatus(boolean z) {
    }
}

