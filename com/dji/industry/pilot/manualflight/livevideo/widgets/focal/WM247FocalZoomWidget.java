package com.dji.industry.pilot.manualflight.livevideo.widgets.focal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.remotecontroller.HardwareState.RightDial;

public class WM247FocalZoomWidget extends View implements IFocalZoomWidget {
    private static final String TAG;
    private Paint diY;
    private CameraMode dwF;
    private static final int fiY;
    private static final int fiZ;
    private int fjA;
    private int fjB;
    private int fjC;
    private int fjD;
    private float fjG;
    private float fjJ;
    private float fjK;
    private float fjS;
    private long fjT;
    private static final int[] fjW;
    private int[] fjY;
    private int[] fjZ;
    private static final int fja;
    private static final int fjb;
    private static final int fjc;
    private float fjd;
    private float fje;
    private float fjf;
    private float fjg;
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
    private int fkC;
    private int fkD;
    private boolean fkE;
    private float[] fka;
    private int fkc;
    private Handler fkd;
    private int fke;
    private int fkf;
    private Paint fkg;
    private Paint fkh;
    private Paint fki;
    private int fkj;
    private int fkk;
    private int fkl;
    private int fkm;
    private Bitmap fkn;
    private Bitmap fko;
    private Bitmap fkp;
    private Bitmap fkq;
    private float fks;
    private float fkt;
    private float fku;
    private FocalSelectorKeyLogic fkv;
    private float mDensity;
    private VelocityTracker mVelocityTracker;

    static {
    }

    public WM247FocalZoomWidget(Context context0, FocalSelectorKeyLogic focalSelectorKeyLogic0) {
    }

    private void Ccc(float f) {
        if(this.fjg != f) {
            this.fjg = f;
        }
        this.fkf = this.Mmmmmmmmm(f);
        if(SystemClock.uptimeMillis() - this.fjT < ((long)this.getFocalTouchTimeout()) && this.fkD != this.fkC) {
            this.fkv.setFocusDistanceKey(this.fkf);
            Handler handler0 = this.fkd;
            if(handler0 != null) {
                handler0.removeMessages(0);
            }
            this.iq(true);
            return;
        }
        this.iq(false);
    }

    private void Mmmmmm(float f) {
    }

    private void Mmmmmmm(float f) {
    }

    private float Mmmmmmmm(float f) {
    }

    private int Mmmmmmmmm(float f) {
        return Math.round(f * ((float)this.fkD));
    }

    private void Mmmmmmmmmm(float f) {
        float f1 = ((float)(((int)(f * 10.0f)))) / 10.0f;
        float f2 = this.fjd;
        if(f1 <= f2) {
            f2 = this.fje;
            if(f1 >= f2) {
                f2 = f1;
            }
        }
        this.Ccc(f2);
        this.invalidate();
    }

    private void Wwwwwwwwww(int v, float f) {
        if(v < 0) {
            v = 0;
        }
        else {
            while(v > this.fjY.length - 1) {
                --v;
            }
        }
        this.fkc = v;
        int v1 = this.fkc;
        if(v1 == 0) {
            int[] arr_v = this.fjY;
            this.fje = (float)arr_v[0];
            this.fjf = -1.0f;
            this.fjd = (float)arr_v[1];
            if(f == 0.0f) {
                f = this.fje;
            }
        }
        else {
            int[] arr_v1 = this.fjY;
            if(v1 == arr_v1.length - 1) {
                this.fje = (float)arr_v1[v1 - 1];
                this.fjf = -1.0f;
                this.fjd = (float)arr_v1[v1];
                if(f == 0.0f) {
                    f = this.fjd;
                }
                float f1 = this.fjd;
                if((f > f1)) {
                    f = f1;
                }
            }
            else {
                this.fje = (float)arr_v1[v1 - 1];
                this.fjf = (float)arr_v1[v1];
                this.fjd = (float)arr_v1[v1 + 1];
                if(f == 0.0f) {
                    f = this.fjf;
                }
            }
        }
        this.Ccc(f);
        this.invalidate();
    }

    private void Wwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
        if(this.fkc == -1) {
            return;
        }
        float f = this.getCurrentSliderY();
        RectF rectF0 = new RectF(0.0f, f, ((float)this.fji), ((float)this.fjD) * this.mDensity + f);
        canvas0.drawRoundRect(rectF0, ((float)this.fjz) * this.mDensity, ((float)this.fjz) * this.mDensity, this.fjm);
        Paint.FontMetrics paint$FontMetrics0 = this.fjn.getFontMetrics();
        float f1 = rectF0.top + ((float)((this.fkj + 8) / 2)) * this.mDensity + ((paint$FontMetrics0.bottom - paint$FontMetrics0.top) / 2.0f - paint$FontMetrics0.bottom);
        canvas0.drawText("VISIBLE", rectF0.centerX(), f1, this.fkg);
        this.fjn.setTextSize(((float)this.fjC) * this.mDensity);
        Paint.FontMetrics paint$FontMetrics1 = this.fjn.getFontMetrics();
        float f2 = rectF0.top + ((float)(this.fkj + 4)) * this.mDensity + ((float)(this.fjC + 8)) * this.mDensity / 2.0f + ((paint$FontMetrics1.bottom - paint$FontMetrics1.top) / 2.0f - paint$FontMetrics1.bottom);
        canvas0.drawText(this.fjg + "X", rectF0.centerX(), f2, this.fjn);
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247FocalZoomWidget wM247FocalZoomWidget0) {
    }

    static FocalSelectorKeyLogic Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247FocalZoomWidget wM247FocalZoomWidget0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z, int v3) {
    }

    private void anG() {
    }

    private void bgG() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bgU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhQ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhR() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhS() {
    }

    private void bik() {
    }

    private void bil() {
    }

    private void bim() {
    }

    private void bio() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.WM247FocalZoomWidget.1 implements Handler.Callback {
            final WM247FocalZoomWidget fkF;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.WM247FocalZoomWidget.1(WM247FocalZoomWidget wM247FocalZoomWidget0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    private void bip() {
        this.Wwwwwwwwww(this.fkc - (this.fjg == this.fje ? 2 : 1), 0.0f);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void dispose() {
    }

    private void drawBackground(Canvas canvas0) {
    }

    private float getCurrentSliderY() {
    }

    private int getFocalTouchTimeout() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public View getView() {
        return this;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void hide() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void io(boolean z) {
    }

    private void iq(boolean z) {
    }

    public static void lambda$-h5zWspBe7PUNdklEhMmrY2JBVE(WM247FocalZoomWidget wM247FocalZoomWidget0, int v) {
        wM247FocalZoomWidget0.qZ(v);
    }

    public static void lambda$SsER3tOkTyqKVFr2iPqAqhmBFsE(WM247FocalZoomWidget wM247FocalZoomWidget0, float f) {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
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

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void qT(int v) {
    }

    private float qY(int v) {
    }

    private void qZ(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraMode(CameraMode settingsDefinitions$CameraMode0) {
        if(this.dwF != settingsDefinitions$CameraMode0) {
            this.dwF = settingsDefinitions$CameraMode0;
            this.fjT = 0L;
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraType(CameraType settingsDefinitions$CameraType0) {
    }

    private void setCurrentValue(float f) {
    }

    private void setCurrentValueByClick(float f) {
    }

    private void setCurrentValueByMove(float f) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setRightWheel(RightDial hardwareState$RightDial0) {
        this.fjT = 0L;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setVideoSize(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }
}

