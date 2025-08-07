package com.mapbox.mapboxsdk.annotations;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

class Bubble extends Drawable {
    private RectF beE;
    private Paint bjd;
    private float hYm;
    private float hYn;
    private float hYo;
    private float hYp;
    private Path hYq;
    private Paint paint;
    private Path path;
    private float strokeWidth;

    Bubble(RectF rectF0, ArrowDirection arrowDirection0, float f, float f1, float f2, float f3, int v, float f4, int v1) {
        this.paint = new Paint(1);
        this.path = new Path();
        this.beE = rectF0;
        this.hYm = f;
        this.hYn = f1;
        this.hYo = f2;
        this.hYp = f3;
        this.paint.setColor(v);
        this.strokeWidth = f4;
        if((f4 > 0.0f)) {
            this.bjd = new Paint(1);
            this.bjd.setColor(v1);
            this.hYq = new Path();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrowDirection0, this.path, f4);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrowDirection0, this.hYq, 0.0f);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrowDirection0, this.path, 0.0f);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
        path0.moveTo(rectF0.left + this.hYp + f, rectF0.top + f);
        path0.lineTo(rectF0.width() - this.hYp - f, rectF0.top + f);
        path0.arcTo(new RectF(rectF0.right - this.hYp, rectF0.top + f, rectF0.right - f, this.hYp + rectF0.top), 270.0f, 90.0f);
        path0.lineTo(rectF0.right - f, rectF0.bottom - this.hYn - this.hYp - f);
        path0.arcTo(new RectF(rectF0.right - this.hYp, rectF0.bottom - this.hYp - this.hYn, rectF0.right - f, rectF0.bottom - this.hYn - f), 0.0f, 90.0f);
        path0.lineTo(rectF0.left + this.hYm + this.hYo - f / 2.0f, rectF0.bottom - this.hYn - f);
        path0.lineTo(rectF0.left + this.hYo + this.hYm / 2.0f, rectF0.bottom - f - f);
        path0.lineTo(rectF0.left + this.hYo + f / 2.0f, rectF0.bottom - this.hYn - f);
        path0.lineTo(rectF0.left + Math.min(this.hYp, this.hYo) + f, rectF0.bottom - this.hYn - f);
        path0.arcTo(new RectF(rectF0.left + f, rectF0.bottom - this.hYp - this.hYn, this.hYp + rectF0.left, rectF0.bottom - this.hYn - f), 90.0f, 90.0f);
        path0.lineTo(rectF0.left + f, rectF0.top + this.hYp + f);
        path0.arcTo(new RectF(rectF0.left + f, rectF0.top + f, this.hYp + rectF0.left, this.hYp + rectF0.top), 180.0f, 90.0f);
        path0.close();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
        path0.moveTo(rectF0.left + Math.min(this.hYo, this.hYp) + f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.left + this.hYo + f / 2.0f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.left + this.hYm / 2.0f + this.hYo, rectF0.top + f + f);
        path0.lineTo(rectF0.left + this.hYm + this.hYo - f / 2.0f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.right - this.hYp - f, rectF0.top + this.hYn + f);
        path0.arcTo(new RectF(rectF0.right - this.hYp, rectF0.top + this.hYn + f, rectF0.right - f, this.hYp + rectF0.top + this.hYn), 270.0f, 90.0f);
        path0.lineTo(rectF0.right - f, rectF0.bottom - this.hYp - f);
        path0.arcTo(new RectF(rectF0.right - this.hYp, rectF0.bottom - this.hYp, rectF0.right - f, rectF0.bottom - f), 0.0f, 90.0f);
        path0.lineTo(rectF0.left + this.hYp + f, rectF0.bottom - f);
        path0.arcTo(new RectF(rectF0.left + f, rectF0.bottom - this.hYp, this.hYp + rectF0.left, rectF0.bottom - f), 90.0f, 90.0f);
        path0.lineTo(rectF0.left + f, rectF0.top + this.hYn + this.hYp + f);
        path0.arcTo(new RectF(rectF0.left + f, rectF0.top + this.hYn + f, this.hYp + rectF0.left, this.hYp + rectF0.top + this.hYn), 180.0f, 90.0f);
        path0.close();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
        path0.moveTo(rectF0.left + this.hYo + f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.left + this.hYo + f / 2.0f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.left + this.hYm / 2.0f + this.hYo, rectF0.top + f + f);
        path0.lineTo(rectF0.left + this.hYm + this.hYo - f / 2.0f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.right - f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.right - f, rectF0.bottom - f);
        path0.lineTo(rectF0.left + f, rectF0.bottom - f);
        path0.lineTo(rectF0.left + f, rectF0.top + this.hYn + f);
        path0.lineTo(rectF0.left + this.hYo + f, rectF0.top + this.hYn + f);
        path0.close();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Path path0, float f) {
        path0.moveTo(this.hYm + rectF0.left + f, rectF0.top + f);
        path0.lineTo(rectF0.width() - f, rectF0.top + f);
        path0.lineTo(rectF0.right - f, rectF0.bottom - f);
        path0.lineTo(rectF0.left + this.hYm + f, rectF0.bottom - f);
        path0.lineTo(rectF0.left + this.hYm + f, this.hYn + this.hYo - f / 2.0f);
        path0.lineTo(rectF0.left + f + f, this.hYo + this.hYn / 2.0f);
        path0.lineTo(rectF0.left + this.hYm + f, this.hYo + f / 2.0f);
        path0.lineTo(rectF0.left + this.hYm + f, rectF0.top + f);
        path0.close();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrowDirection arrowDirection0, Path path0, float f) {
        switch(arrowDirection0.getValue()) {
            case 0: {
                float f1 = this.hYp;
                if((f1 <= 0.0f)) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                    return;
                }
                if(((f > 0.0f)) && ((f > f1))) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                return;
            }
            case 1: {
                float f2 = this.hYp;
                if((f2 <= 0.0f)) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                    return;
                }
                if(((f > 0.0f)) && ((f > f2))) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                return;
            }
            case 2: {
                float f3 = this.hYp;
                if((f3 <= 0.0f)) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                    return;
                }
                if(((f > 0.0f)) && ((f > f3))) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
                return;
            }
            case 3: {
                break;
            }
            default: {
                return;
            }
        }
        float f4 = this.hYp;
        if((f4 <= 0.0f)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
            return;
        }
        if(((f > 0.0f)) && ((f > f4))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.beE, path0, f);
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
        super.onBoundsChange(rect0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        this.paint.setAlpha(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }
}

