package dji.publics.DJIKit;

import android.graphics.Camera;
import android.graphics.Matrix;

public class DJIMatrix {
    private float HP;
    private float HQ;
    private float centerX;
    private float centerY;
    private Camera hVr;
    private boolean lAA;
    private float lAr;
    private float lAs;
    private float lAt;
    private float lAu;
    private float lAv;
    private float lAw;
    private boolean lAx;
    private boolean lAy;
    private boolean lAz;
    private Matrix mMatrix;

    public DJIMatrix() {
        this.lAx = false;
        this.lAy = false;
        this.lAz = false;
        this.lAA = false;
        this.hVr = new Camera();
        this.mMatrix = new Matrix();
    }

    public void O000000(float f, float f1) {
    }

    public void Wwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public Matrix dMv() {
    }

    private void dMw() {
    }

    public void reset() {
    }

    private void rotate() {
        this.hVr.rotateX(this.lAu);
        this.hVr.rotateY(this.lAv);
        this.hVr.rotateY(this.lAw);
    }

    public void setRotate(float f, float f1, float f2) {
    }

    public void setScale(float f, float f1) {
        this.HP = f;
        this.HQ = f1;
        this.lAz = true;
    }
}

