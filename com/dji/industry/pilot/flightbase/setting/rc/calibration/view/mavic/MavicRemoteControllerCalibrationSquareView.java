package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.utils.AndUtil;

public class MavicRemoteControllerCalibrationSquareView extends View {
    private static final int Hz;
    private static final String TAG;
    private int bottom;
    private static final int elG;
    private static final int elH;
    private static final int elI;
    private Bitmap elJ;
    private Bitmap elK;
    private static final int elL;
    private int[] elM;
    private int elN;
    private int elO;
    private int elP;
    private int elQ;
    private int elR;
    private int elS;
    private int elT;
    private int elU;
    private float elV;
    private float elW;
    private float elX;
    private float elY;
    private float elZ;
    private float ema;
    private float emb;
    private float emc;
    private float emd;
    private float eme;
    private float emf;
    private RectF emg;
    private RectF emh;
    private Paint emi;
    private Paint emj;
    private Paint emk;
    private Paint eml;
    private Paint emm;
    private int left;
    private int right;
    private int top;

    static {
        MavicRemoteControllerCalibrationSquareView.elG = MavicRemoteControllerCalibrationSquareView.dpToPx(10);
        MavicRemoteControllerCalibrationSquareView.elH = MavicRemoteControllerCalibrationSquareView.dpToPx(35);
        MavicRemoteControllerCalibrationSquareView.elI = MavicRemoteControllerCalibrationSquareView.dpToPx(20);
        MavicRemoteControllerCalibrationSquareView.Hz = MavicRemoteControllerCalibrationSquareView.elI / 2;
        MavicRemoteControllerCalibrationSquareView.elL = Color.parseColor("#1FA3F6");
    }

    public MavicRemoteControllerCalibrationSquareView(Context context0) {
    }

    public MavicRemoteControllerCalibrationSquareView(Context context0, AttributeSet attributeSet0) {
    }

    public MavicRemoteControllerCalibrationSquareView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MavicRemoteControllerCalibrationSquareView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void Wwwwwwww(int v, int v1, int v2, int v3) {
    }

    public void Wwwwwwwww(int v, int v1, int v2, int v3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RectF rectF0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, String s, Rect rect0) {
    }

    public boolean aKA() {
    }

    public boolean aKz() {
    }

    private int aM(int v) {
    }

    private static int dpToPx(int v) {
        return AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pandora.getContext(), ((float)v));
    }

    public void fC(boolean z) {
    }

    private void init() {
        this.emg = new RectF();
        this.emh = new RectF();
        this.emj = new Paint();
        this.emj.setAntiAlias(true);
        this.emj.setDither(true);
        this.emj.setColor(-1);
        this.emj.setStyle(Paint.Style.STROKE);
        this.emj.setStrokeWidth(2.0f);
        this.emi = new Paint(1);
        this.emi.setStrokeWidth(0.0f);
        this.emi.setTextSize(((float)MavicRemoteControllerCalibrationSquareView.elG));
        this.emi.setColor(-1);
        this.emi.setTextAlign(Paint.Align.CENTER);
        this.eml = new Paint();
        this.eml.setAntiAlias(true);
        this.eml.setDither(true);
        this.eml.setColor(-1);
        this.eml.setStrokeWidth(10.0f);
        this.emk = new Paint();
        this.emk.setAntiAlias(true);
        this.emk.setDither(true);
        this.emk.setColor(MavicRemoteControllerCalibrationSquareView.elL);
        this.emk.setAlpha(0xFF);
        this.emk.setStyle(Paint.Style.STROKE);
        this.emk.setStrokeWidth(10.0f);
        this.emm = new Paint();
        this.emm.setAntiAlias(true);
        this.emm.setDither(true);
        this.emm.setColor(MavicRemoteControllerCalibrationSquareView.elL);
        this.emm.setAlpha(76);
        this.emm.setStyle(Paint.Style.STROKE);
        this.emm.setStrokeWidth(((float)MavicRemoteControllerCalibrationSquareView.elI));
        this.elJ = BitmapFactory.decodeResource(this.getResources(), 0x7F080310);  // drawable:hint_circle
        this.elK = Bitmap.createScaledBitmap(this.elJ, MavicRemoteControllerCalibrationSquareView.elI, MavicRemoteControllerCalibrationSquareView.elI, false);
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.elO = v;
        this.elP = v1;
        int v4 = this.elO;
        this.elQ = v4 / 2;
        int v5 = this.elP;
        this.elR = v5 / 2;
        this.elS = v4 / 2;
        this.elT = MavicRemoteControllerCalibrationSquareView.Hz + MavicRemoteControllerCalibrationSquareView.elH;
        this.elV = (float)((v4 - MavicRemoteControllerCalibrationSquareView.elH * 2) / this.elN);
        float f = this.elV;
        this.elU = ((int)(((float)MavicRemoteControllerCalibrationSquareView.elI) / f)) - 1;
        this.elW = ((float)MavicRemoteControllerCalibrationSquareView.elH) + f * 7.0f;
        this.elX = (float)(MavicRemoteControllerCalibrationSquareView.elI / 2 + MavicRemoteControllerCalibrationSquareView.elH);
        this.elY = (float)MavicRemoteControllerCalibrationSquareView.elH;
        this.elZ = (float)(MavicRemoteControllerCalibrationSquareView.elI / 2 + MavicRemoteControllerCalibrationSquareView.elH);
        this.ema = (float)(v4 - MavicRemoteControllerCalibrationSquareView.elH - MavicRemoteControllerCalibrationSquareView.elI / 2);
        this.emb = (float)MavicRemoteControllerCalibrationSquareView.elH;
        this.emc = (float)(v4 - MavicRemoteControllerCalibrationSquareView.elH);
        this.emd = (float)(v5 - MavicRemoteControllerCalibrationSquareView.elH - MavicRemoteControllerCalibrationSquareView.elI / 2);
        this.eme = (float)(MavicRemoteControllerCalibrationSquareView.elI / 2 + MavicRemoteControllerCalibrationSquareView.elH);
        this.emf = (float)(v5 - MavicRemoteControllerCalibrationSquareView.elH);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicRemoteControllerCalibrationSquareView.elH, this.emg);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicRemoteControllerCalibrationSquareView.elH + MavicRemoteControllerCalibrationSquareView.elI, this.emh);
    }

    private int pi(int v) {
    }

    private boolean pj(int v) {
    }

    public void reset() {
    }

    public void setSegmentNum(int v) {
    }
}

