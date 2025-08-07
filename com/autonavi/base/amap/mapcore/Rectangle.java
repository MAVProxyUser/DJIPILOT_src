package com.autonavi.base.amap.mapcore;

import android.graphics.Rect;
import com.autonavi.amap.mapcore.IPoint;

public class Rectangle {
    private int beyond180Mode;
    public float bottom;
    public FPoint[] clipMapRect;
    public IPoint[] clipRect;
    public float left;
    public Rect rect;
    public float right;
    public float top;

    public Rectangle() {
    }

    public Rectangle(float f, float f1, float f2, float f3) {
    }

    public Rectangle(Rect rect0, int v, int v1) {
    }

    public boolean contains(int v, int v1) {
    }

    public boolean contains(Rect rect0) {
        return rect0 == null ? false : this.rect.contains(rect0);
    }

    public boolean contains(IPoint iPoint0) {
    }

    public int getBeyond180Mode() {
    }

    public FPoint[] getClipMapRect() {
    }

    public IPoint[] getClipRect() {
        return this.clipRect;
    }

    public Rect getRect() {
        return this.rect;
    }

    public boolean isOverlap(int v, int v1, int v2, int v3) {
    }

    public boolean isOverlap(Rect rect0) {
    }

    private void updateClipMapRect(int v, int v1) {
        if(this.clipMapRect == null) {
            this.clipMapRect = new FPoint[4];
            FPoint[] arr_fPoint = this.clipMapRect;
            arr_fPoint[0] = FPoint.obtain(0.0f, 0.0f);
            FPoint[] arr_fPoint1 = this.clipMapRect;
            arr_fPoint1[1] = FPoint.obtain(0.0f, 0.0f);
            FPoint[] arr_fPoint2 = this.clipMapRect;
            arr_fPoint2[2] = FPoint.obtain(0.0f, 0.0f);
            FPoint[] arr_fPoint3 = this.clipMapRect;
            arr_fPoint3[3] = FPoint.obtain(0.0f, 0.0f);
        }
        Rect rect0 = this.rect;
        if(rect0 != null) {
            this.clipMapRect[0].x = (float)(rect0.left - v);
            this.clipMapRect[0].y = (float)(this.rect.top - v1);
            this.clipMapRect[1].x = (float)(this.rect.right - v);
            this.clipMapRect[1].y = (float)(this.rect.top - v1);
            this.clipMapRect[2].x = (float)(this.rect.right - v);
            this.clipMapRect[2].y = (float)(this.rect.bottom - v1);
            this.clipMapRect[3].x = (float)(this.rect.left - v);
            this.clipMapRect[3].y = (float)(this.rect.bottom - v1);
        }
    }

    private void updateClipRect() {
    }

    public void updateRect(Rect rect0, int v, int v1) {
        if(rect0 != null) {
            this.rect = rect0;
            this.rect.inset(-rect0.width() / 8, -rect0.height() / 8);
            if((((float)this.rect.left) / 100000.0f * (((float)this.rect.right) / 100000.0f) < 0.0f)) {
                this.beyond180Mode = -1;
            }
            else if(this.rect.right > 0x10000000) {
                this.beyond180Mode = 1;
            }
            else {
                this.beyond180Mode = 0;
            }
            this.updateClipRect();
            this.updateClipMapRect(v, v1);
        }
    }
}

