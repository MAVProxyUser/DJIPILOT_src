package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class GimbalMoveControllerWidget extends View {
    private float faw;
    private float fax;
    private int fea;
    private int feb;
    private int fec;
    private int fed;
    private int fee;
    private int fef;
    private Bitmap feg;
    private Bitmap feh;
    private Bitmap fei;
    private Paint fej;
    private float fek;
    private float fel;
    private boolean fem;
    private boolean fen;
    private volatile long feo;

    public GimbalMoveControllerWidget(Context context0) {
    }

    public GimbalMoveControllerWidget(Context context0, AttributeSet attributeSet0) {
    }

    public GimbalMoveControllerWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Kkkkkkk(float f, float f1) {
    }

    public void Kkkkkkkk(float f, float f1) {
        this.setVisibility(0);
        this.faw = f;
        this.fax = f1;
        this.fek = f;
        this.fel = f1;
        this.fem = true;
        this.invalidate();
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.fem) {
            this.feo = System.currentTimeMillis();
            this.fej.setAlpha(0xFF);
            canvas0.drawBitmap(this.feg, this.faw - ((float)this.fee), this.fax - ((float)this.fef), this.fej);
            canvas0.drawBitmap(this.feh, this.fek - ((float)this.fec), this.fel - ((float)this.fed), this.fej);
            if(((Math.abs(this.fek - this.faw) > ((float)(this.fea << 2)))) || ((Math.abs(this.fel - this.fax) > ((float)(this.feb << 2))))) {
                float f = this.fen ? this.fek - this.faw : 0.0f;
                float f1 = this.fel - this.fax;
                float f2 = (float)Math.sqrt(f * f + f1 * f1);
                float f3 = (float)Math.pow(f2, 0.7);
                float f4 = f3 / f2;
                float f5 = f * f4;
                float f6 = f1 * f4;
                float f7 = Math.min(0.7f, f3 / ((float)this.fea) / 2.0f) * 255.0f;
                double f8 = Math.asin(f6 / f3);
                if((f5 < 0.0f)) {
                    f8 = 3.141593 - f8;
                }
                this.fej.setAlpha(((int)f7));
                float f9 = (float)(Math.min(0.5, ((double)(f3 / ((float)this.fea))) / 5.0) + 1.0);
                float f10 = ((float)this.fea) * f9;
                float f11 = ((float)this.feb) * f9;
                float f12 = this.faw + f5 - f10;
                float f13 = this.fax + f6 - f11;
                Matrix matrix0 = new Matrix();
                matrix0.postScale(f9, f9);
                matrix0.postRotate(((float)Math.toDegrees(f8)), f10, f11);
                matrix0.postTranslate(f12, f13);
                canvas0.drawBitmap(this.fei, matrix0, this.fej);
            }
        }
    }

    public void onStop() {
        this.faw = 0.0f;
        this.fax = 0.0f;
        this.fem = false;
        this.invalidate();
        this.setVisibility(8);
    }

    public void setCanRotateYaw(boolean z) {
    }
}

