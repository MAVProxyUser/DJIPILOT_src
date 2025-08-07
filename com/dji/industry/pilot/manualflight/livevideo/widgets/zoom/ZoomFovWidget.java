package com.dji.industry.pilot.manualflight.livevideo.widgets.zoom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class ZoomFovWidget extends View {
    private Paint eBB;
    private float ebG;
    private float ebH;
    private int fji;
    private int fjj;
    private static final int fuQ;
    private static final int fuR;
    private int fuS;
    private int fuT;
    private int fuU;
    private int fuV;
    private int fuW;
    private int fuX;
    private int fuY;
    private int fuZ;
    private String fva;
    private Paint fvb;
    private float fvc;
    private float fvd;
    private float fve;
    private boolean fvf;
    private RectF fvg;
    ZoomFovLogic fvh;
    private float mDensity;

    public ZoomFovWidget(Context context0, ZoomFovLogic zoomFovLogic0) {
        super(context0);
        this.fuV = 2;
        this.fuW = 1;
        this.fuX = 14;
        this.fuY = 22;
        this.fuZ = 3;
        this.ebG = -1.0f;
        this.fvc = -1.0f;
        this.ebH = -1.0f;
        this.fvd = -1.0f;
        this.fve = 0.0f;
        this.fvh = zoomFovLogic0;
        this.anG();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, RectF rectF0, boolean z) {
    }

    private void anG() {
    }

    private void bkc() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.fji = this.getWidth();
        this.fjj = this.getHeight();
        this.bkc();
    }
}

