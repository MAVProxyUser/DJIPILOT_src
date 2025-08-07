package com.dji.scan.qr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.ResultPoint;
import java.util.List;

public class ViewfinderView extends View {
    protected static final int POINT_SIZE;
    protected static final String TAG;
    protected Rect hjV;
    protected Rect hjW;
    protected static final int[] hkR;
    protected static final long hkS;
    protected static final int hkT;
    protected static final int hkU;
    protected Bitmap hkV;
    protected final int hkW;
    protected final int hkX;
    protected final int hkY;
    protected final int hkZ;
    protected List hkz;
    protected int hla;
    protected List hlb;
    protected CameraPreview hlc;
    private Bitmap hld;
    private boolean hle;
    private int hlf;
    private int hlg;
    private static final int hlh;
    private float hli;
    protected final Paint paint;

    static {
    }

    public ViewfinderView(Context context0, AttributeSet attributeSet0) {
    }

    public void Kkkkkkkk(Bitmap bitmap0) {
        this.hkV = bitmap0;
        this.invalidate();
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Rect rect0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Rect rect0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultPoint resultPoint0) {
    }

    protected void caT() {
    }

    public void caU() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
    }

    public void setCameraPreview(CameraPreview cameraPreview0) {

        class com.dji.scan.qr.ViewfinderView.1 implements StateListener {
            final ViewfinderView hlj;

            com.dji.scan.qr.ViewfinderView.1(ViewfinderView viewfinderView0) {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void cah() {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void cau() {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void cav() {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void caw() {
            }
        }

    }
}

