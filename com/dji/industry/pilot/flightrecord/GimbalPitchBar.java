package com.dji.industry.pilot.flightrecord;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

public class GimbalPitchBar extends View {
    private Rect aCd;
    private int chC;
    private int cpL;
    private Paint eBA;
    private Paint eBB;
    private int eBC;
    private Bitmap eBD;
    private Bitmap eBE;
    private Bitmap eBF;
    private Bitmap eBG;
    private Bitmap eBH;
    private int eBI;
    private int eBJ;
    private String eBK;
    private boolean eBL;
    private GimbalPitchBarBehavior eBM;
    private static final int eBx;
    private static final int eBy;
    private Paint eBz;
    private int mColor;
    private int mTextSize;
    private int mValue;
    private int ti;

    public GimbalPitchBar(Context context0) {
        this(context0, null);
    }

    public GimbalPitchBar(Context context0, AttributeSet attributeSet0) {
    }

    public GimbalPitchBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    public GimbalPitchBar(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.mColor = 0xFF0000FF;
        this.chC = Color.argb(0x7D, 0, 0, 0);
        this.eBC = 2;
        this.ti = 2;
        this.mTextSize = 10;
        this.cpL = -90;
        this.eBI = 30;
        this.eBJ = -45;
        this.mValue = 0;
        this.eBK = "0";
        this.aCd = new Rect();
        this.eBL = false;
        this.Wwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Paint paint0) {
        paint0.setDither(true);
        paint0.setAntiAlias(true);
        paint0.setStyle(Paint.Style.STROKE);
        paint0.setStrokeCap(Paint.Cap.ROUND);
        paint0.setStrokeJoin(Paint.Join.ROUND);
    }

    private void aQt() {
    }

    private void aQu() {
    }

    private void aQv() {
    }

    public int getMaxValue() {
    }

    public int getMidValue() {
    }

    public int getMinValue() {
    }

    public int getValue() {
    }

    public boolean isMock() {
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
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    private Bitmap pP(int v) {
        Bitmap bitmap0 = Bitmap.createBitmap(this.eBC * 2 + this.ti, this.ti + this.eBC * 2, Bitmap.Config.ARGB_8888);
        Canvas canvas0 = new Canvas(bitmap0);
        this.eBA.setStyle(Paint.Style.FILL);
        this.eBA.setColor(v);
        this.eBz.setStyle(Paint.Style.FILL);
        this.eBz.setColor(this.chC);
        canvas0.drawCircle(((float)bitmap0.getWidth()) / 2.0f, ((float)bitmap0.getHeight()) / 2.0f, ((float)this.ti) / 2.0f, this.eBz);
        canvas0.drawCircle(((float)bitmap0.getHeight()) / 2.0f, ((float)bitmap0.getHeight()) / 2.0f, ((float)this.ti) / 2.0f, this.eBA);
        return bitmap0;
    }

    private float pQ(int v) {
    }

    public void setKeyIndex(int v) {
        GimbalPitchBarBehavior gimbalPitchBarBehavior0 = this.eBM;
        if(gimbalPitchBarBehavior0 != null) {
            gimbalPitchBarBehavior0.setKeyIndex(v);
        }
    }

    public void setMaxValue(int v) {
        this.eBI = v;
    }

    public void setMidValue(int v) {
    }

    public void setMinValue(int v) {
    }

    public void setMock(boolean z) {
    }

    public void setValue(int v) {
    }
}

