package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;

public class OverlayView extends View {
    private float iOV;
    private final RectF iPA;
    private final RectF iPB;
    private int iPC;
    private int iPD;
    private float[] iPE;
    private boolean iPF;
    private boolean iPG;
    private boolean iPH;
    private int iPI;
    private Path iPJ;
    private Paint iPK;
    private Paint iPL;
    private Paint iPM;
    private Paint iPN;
    protected int iPO;
    protected int iPP;
    private boolean iPQ;
    protected float[] iPR;
    protected float[] iPS;
    private float iPT;
    private float iPU;
    private int iPV;
    private int iPW;
    private int iPX;
    private int iPY;
    private OverlayViewChangeListener iPZ;
    public static final boolean iPu;
    public static final boolean iPv;
    public static final boolean iPw;
    public static final boolean iPx;
    public static final int iPy;
    public static final int iPz;
    private boolean iQa;

    public OverlayView(Context context0) {
    }

    public OverlayView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public OverlayView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private int Illllll(float f, float f1) {
    }

    private void Illlllll(float f, float f1) {
    }

    protected void Kkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    protected void Kkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
    }

    public boolean cMo() {
        return this.iPQ;
    }

    public void cMp() {
    }

    private void cMq() {
    }

    public RectF getCropViewRect() {
    }

    public OverlayViewChangeListener getOverlayViewChangeListener() {
    }

    protected void init() {
        if(Build.VERSION.SDK_INT < 18 && Build.VERSION.SDK_INT >= 11) {
            this.setLayerType(1, null);
        }
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        this.Kkkkkkkkkkkkkkkkkk(canvas0);
        this.Kkkkkkkkkkkkkkkkk(canvas0);
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(z) {
            int v4 = this.getPaddingLeft();
            int v5 = this.getPaddingTop();
            int v6 = this.getWidth() - this.getPaddingRight();
            int v7 = this.getHeight() - this.getPaddingBottom();
            this.iPO = v6 - v4;
            this.iPP = v7 - v5;
            if(this.iQa) {
                this.iQa = false;
                this.setTargetAspectRatio(this.iOV);
            }
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setCircleDimmedLayer(boolean z) {
    }

    public void setCropFrameColor(int v) {
    }

    public void setCropFrameStrokeWidth(int v) {
    }

    public void setCropGridColor(int v) {
    }

    public void setCropGridColumnCount(int v) {
    }

    public void setCropGridRowCount(int v) {
        this.iPC = v;
        this.iPE = null;
    }

    public void setCropGridStrokeWidth(int v) {
    }

    public void setDimmedColor(int v) {
    }

    public void setFreestyleCropEnabled(boolean z) {
    }

    public void setOverlayViewChangeListener(OverlayViewChangeListener overlayViewChangeListener0) {
    }

    public void setShowCropFrame(boolean z) {
    }

    public void setShowCropGrid(boolean z) {
    }

    public void setTargetAspectRatio(float f) {
    }
}

