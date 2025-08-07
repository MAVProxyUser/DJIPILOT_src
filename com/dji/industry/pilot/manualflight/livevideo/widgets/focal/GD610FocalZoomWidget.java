package com.dji.industry.pilot.manualflight.livevideo.widgets.focal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.common.remotecontroller.ProfessionalRC.Event;
import java.util.ArrayList;

public class GD610FocalZoomWidget extends View implements IFocalZoomWidget {
    private static final String TAG;
    private Paint diY;
    private static final int fiY;
    private static final int fiZ;
    private int fjA;
    private int fjB;
    private int fjC;
    private int fjD;
    private float fjG;
    private float fjJ;
    private float fjK;
    private int fjL;
    private float fjN;
    private float fjO;
    private boolean fjP;
    private boolean fjQ;
    private float fjR;
    private float fjS;
    private long fjT;
    private static final int[] fjW;
    private static final int[] fjX;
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
    private float[] fka;
    private int[] fkb;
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
    private int fkr;
    private float fks;
    private float fkt;
    private float fku;
    private FocalSelectorKeyLogic fkv;
    private float mDensity;
    private VelocityTracker mVelocityTracker;

    static {
    }

    public GD610FocalZoomWidget(Context context0, FocalSelectorKeyLogic focalSelectorKeyLogic0) {
        super(context0);
        this.fjY = GD610FocalZoomWidget.fjW;
        this.fjZ = new int[]{10, 16, 25, 0xFA};
        this.fka = new float[]{0.1f, 0.2f, 0.3f, 0.5f};
        this.fkb = new int[]{317, 326, 0x14F, 345, 354, 364, 373, 0x180, 394, 404, 0x19F, 425, 436, 0x1BF, 459, 470, 482, 493, 506, 0x206, 531, 0x220, 557, 571, 584, 598, 613, 626, 641, 0x290, 0x29F, 0x2B0, 704, 720, 0x2E0, 0x2F2, 770, 789, 807, 825, 844, 862, 882, 902, 922, 0x3AF, 964, 987, 1009, 0x407, 1054, 1078, 1102, 0x465, 0x47F, 0x49A, 1202, 1230, 0x4E8, 0x503, 0x522, 0x53F, 0x55C, 1402, 0x599, 0x5B9, 0x5DA, 0x5F8, 0x61A, 0x63E, 0x65F, 0x685, 1703, 0x6CF, 0x6F3, 0x719, 0x745, 1901, 0x795, 0x7C0, 2027, 2072, 0x846, 0x86F, 0x8A0, 0x8D2, 0x900, 0x935, 2405, 0x99D, 0x9D0, 0xA05, 0xA43, 0xA7B, 0xAB5, 0xAF1, 0xB2E, 0xB6E, 0xBA6, 3050, 0xC30, 0xC6E, 0xCBA, 0xCFC, 0xD41, 0xD89, 0xDDF, 0xE2D, 0xE6F, 0xEC2, 0xF19, 0xF64, 0xFC2, 0x1014, 4202, 4310, 4386, 4485, 0x11EF, 4680, 4775, 4903, 4985, 5102, 0x146F, 5337, 5454, 5562};
        this.fkc = -1;
        this.fjg = (float)GD610FocalZoomWidget.fjW[2];
        this.fjq = 2;
        this.fjr = 2;
        this.fjs = 2;
        this.fju = 12;
        this.fjw = 2;
        this.fjx = 4;
        this.fjz = 2;
        this.fjA = 2;
        this.fjC = 12;
        this.fkj = 6;
        this.fjD = 30;
        this.fkl = 4;
        this.fkm = 1;
        this.fjL = 100;
        this.fjO = 0.1f;
        this.fjP = false;
        this.fjQ = false;
        this.fjR = 0.0f;
        this.fjS = 0.0f;
        this.fkv = focalSelectorKeyLogic0;
        this.anG();
        this.bio();
    }

    private void Ccc(float f) {
    }

    private int Mmmmmmmmm(float f) {
    }

    private void Mmmmmmmmmm(float f) {
    }

    private void Wwwwwwwwww(int v, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
        if((z) && v > 0 && v1 > v) {
            int v2 = (int)this.qY(v);
            int v3 = (int)this.qY(v1);
            ArrayList arrayList0 = new ArrayList();
            arrayList0.add(Integer.valueOf(v2));
            for(int v5 = 0; true; ++v5) {
                int[] arr_v = GD610FocalZoomWidget.fjW;
                if(v5 >= arr_v.length) {
                    break;
                }
                if(v2 < arr_v[v5] && arr_v[v5] < v3) {
                    arrayList0.add(Integer.valueOf(arr_v[v5]));
                }
            }
            arrayList0.add(Integer.valueOf(v3));
            int[] arr_v1 = new int[arrayList0.size()];
            for(int v4 = 0; v4 < arrayList0.size(); ++v4) {
                arr_v1[v4] = (int)(((Integer)arrayList0.get(v4)));
            }
            if((this.fjd > ((float)arr_v1[arr_v1.length - 1]))) {
                this.fjd = (float)arr_v1[arr_v1.length - 1];
                this.fjf = -1.0f;
                this.fje = (float)arr_v1[arr_v1.length - 2];
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1, this.fjg);
            return;
        }
        this.fkc = -1;
        this.fjd = 0.0f;
        this.bhQ();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610FocalZoomWidget gD610FocalZoomWidget0) {
    }

    static FocalSelectorKeyLogic Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610FocalZoomWidget gD610FocalZoomWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, float f) {
        this.fjY = arr_v;
        this.setCurrentValue(f);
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
        this.fjj = this.getHeight();
        this.fji = this.getWidth();
        this.fkr = (int)((((float)this.fji) - ((float)this.fjs) * this.mDensity * 2.0f) / 3.0f);
        this.fks = ((float)this.fji) + ((float)this.fju) * this.mDensity + ((float)this.fju) * this.mDensity / 2.0f + ((float)this.fjs) * this.mDensity;
        this.fjG = ((float)(this.fjj - this.fji)) - ((float)this.fju) * this.mDensity - ((float)this.fju) * this.mDensity / 2.0f - ((float)this.fjs) * this.mDensity;
        this.fkt = (float)this.fji;
        this.fku = (float)(this.fjj - this.fji);
        this.fjJ = this.fks - ((float)this.fju) * this.mDensity - ((float)this.fkm) * this.mDensity;
        this.fjK = this.fjG - ((float)this.fjD) * this.mDensity / 2.0f - ((float)this.fkm) * this.mDensity;
    }

    private void bim() {
    }

    private void bin() {
        int v = this.fkv.getKeyIndex();
        new SimpleEvent("tag_set_zoom_multi", ((float)this.fjg), v).send();
    }

    private void bio() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.GD610FocalZoomWidget.1 implements Handler.Callback {
            final GD610FocalZoomWidget fkw;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.GD610FocalZoomWidget.1(GD610FocalZoomWidget gD610FocalZoomWidget0) {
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
        Handler handler0 = this.fkd;
        if(handler0 != null) {
            handler0.removeCallbacksAndMessages(null);
        }
    }

    private void drawBackground(Canvas canvas0) {
    }

    private float getCurrentSliderY() {
    }

    private int getFocalTouchTimeout() {
        return this.fkv.isTracking() ? 100 : 7000;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public View getView() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void hide() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void io(boolean z) {
    }

    private void iq(boolean z) {
        new SimpleEvent("tag_camera_zoom_manual", Boolean.valueOf((z) && !this.fkv.isTracking())).send();
    }

    public static void lambda$A4UGKMEqL7XFHPP7UrDplcFrqrQ(GD610FocalZoomWidget gD610FocalZoomWidget0, int v) {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        RxBus.aWN().register(this);
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        this.drawBackground(canvas0);
        this.Wwwwwwwwwwwwwwwwwwwwww(canvas0);
        this.Wwwwwwwwwwwwwwwwwwwww(canvas0);
        this.Wwwwwwwwwwwwwwwwwwww(canvas0);
        this.Wwwwwwwwwwwwwwwwwww(canvas0);
    }

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.bil();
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
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraType(CameraType settingsDefinitions$CameraType0) {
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
            if((f1 <= this.fks)) {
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
        else if((f1 <= this.fks)) {
            f6 = this.fjd;
        }
        else if((f1 >= this.fjG)) {
            f6 = this.fje;
        }
        else {
            f6 = this.fjd - (f1 - f3) / (f2 - f3) * (this.fjd - this.fje);
        }
        this.Mmmmmmmmmm(f6);
    }

    private void setCurrentValueByMove(float f) {
        float f3;
        if((Math.abs(f) > 100.0f)) {
            return;
        }
        float f1 = (this.fjK - this.fjJ) / 2.0f;
        float f2 = this.fjf;
        if(f2 != -1.0f) {
            if(!(this.fjg > f2)) {
                f3 = f < 0.0f ? Math.abs(f) / f1 * (this.fjf - this.fje) + 0.0f : 0.0f - Math.abs(f) / f1 * (this.fjf - this.fje);
            }
            else if((f < 0.0f)) {
                f3 = Math.abs(f) / f1 * (this.fjd - this.fjf) + 0.0f;
            }
            else {
                f3 = 0.0f - Math.abs(f) / f1 * (this.fjd - this.fjf);
            }
        }
        else if((f < 0.0f)) {
            f3 = Math.abs(f) / (this.fjK - this.fjJ) * (this.fjd - this.fje) + 0.0f;
        }
        else {
            f3 = 0.0f - Math.abs(f) / (this.fjK - this.fjJ) * (this.fjd - this.fje);
        }
        float f4 = f3 + this.fjg;
        float f5 = this.fjd;
        if((f4 > f5)) {
            f4 = f5;
        }
        float f6 = this.fje;
        if((f4 < f6)) {
            f4 = f6;
        }
        this.Mmmmmmmmmm(f4);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setRightWheel(RightDial hardwareState$RightDial0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setVideoSize(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.GD610FocalZoomWidget.2 {
        static final int[] fdp;

        static {
        }
    }

}

