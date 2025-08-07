package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class HallStickCalibrationView extends View {
    private final int HEAD;
    private static int Hz;
    private int bottom;
    private static int elG;
    private static int elH;
    private static int elI;
    private static final int elL;
    private int[] elM;
    private int elN;
    private int elO;
    private int elP;
    private int elQ;
    private int elR;
    private int elU;
    private float elV;
    private float elY;
    private float elZ;
    private static int emE;
    private static final int emF;
    private boolean emG;
    private final int emH;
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
    private Paint eml;
    private Paint emm;
    private int left;
    private int right;
    private int top;

    static {
    }

    public HallStickCalibrationView(Context context0, AttributeSet attributeSet0) {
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

    public boolean aKz() {
    }

    private int d(int v, int v1) {
    }

    private void fC(boolean z) {
    }

    private void init() {
        this.emg = new RectF();
        this.emh = new RectF();
        this.emj = new Paint();
        this.emj.setAntiAlias(true);
        this.emj.setDither(true);
        this.emj.setColor(-1);
        this.emj.setStyle(Paint.Style.STROKE);
        this.emj.setStrokeWidth(((float)HallStickCalibrationView.emE));
        this.emi = new Paint(1);
        this.emi.setStrokeWidth(0.0f);
        this.emi.setTextSize(((float)HallStickCalibrationView.elG));
        this.emi.setColor(-1);
        this.emi.setTextAlign(Paint.Align.CENTER);
        this.eml = new Paint();
        this.eml.setAntiAlias(true);
        this.eml.setDither(true);
        this.eml.setColor(-1);
        this.eml.setStrokeWidth(10.0f);
        this.emm = new Paint();
        this.emm.setAntiAlias(true);
        this.emm.setDither(true);
        this.emm.setColor(HallStickCalibrationView.elL);
        this.emm.setStyle(Paint.Style.STROKE);
        this.emm.setStrokeWidth(((float)HallStickCalibrationView.elI));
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
        int v6 = HallStickCalibrationView.elH;
        this.elV = (float)((v4 - v6 * 2) / this.elN);
        int v7 = HallStickCalibrationView.elI;
        this.elU = (int)(((float)v7) / this.elV);
        this.elY = (float)(v6 + HallStickCalibrationView.emE);
        this.elZ = (float)(v7 / 2 + v6 + HallStickCalibrationView.emE);
        this.ema = (float)(v4 - v6 - v7 / 2 - HallStickCalibrationView.emE);
        this.emb = (float)(v6 + HallStickCalibrationView.emE);
        this.emc = (float)(v4 - v6 - HallStickCalibrationView.emE);
        this.emd = (float)(v5 - v6 - v7 / 2 - HallStickCalibrationView.emE);
        this.eme = (float)(v7 / 2 + v6 + HallStickCalibrationView.emE);
        this.emf = (float)(v5 - v6 - HallStickCalibrationView.emE);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v6, this.emg);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HallStickCalibrationView.elH + HallStickCalibrationView.elI, this.emh);
    }

    private String pk(int v) {
    }

    public void reset() {
    }

    public void setSegmentNum(int v) {
    }

    private boolean sometimesNaive(int v, int v1) {
    }
}

