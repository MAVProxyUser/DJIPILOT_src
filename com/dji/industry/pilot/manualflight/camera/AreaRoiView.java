package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

public class AreaRoiView extends FrameLayout {
    public interface OnResizeListener {
        void onStartResize(View arg1);
    }

    public static int Ar;
    private ImageView cpj;
    private float cpn;
    private float cpo;
    private ImageView eXa;
    private ImageView eXb;
    private final RectF eXc;
    private OnResizeListener eXd;
    public static int hq;

    static {
    }

    public AreaRoiView(Context context0, AttributeSet attributeSet0) {
    }

    private boolean Kkkkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v, int v1) {
    }

    static OnResizeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaRoiView areaRoiView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v, int v1) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaRoiView areaRoiView0) {
    }

    public void Xxxxx(int v, int v1) {
    }

    public final RectF getLocalRect() {
    }

    public void hy(boolean z) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setCloseListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setExpandListener(View.OnClickListener view$OnClickListener0) {
        this.eXa.setOnClickListener(view$OnClickListener0);
    }

    public void setMaxLocalX(float f) {
        this.cpn = f;
    }

    public void setMaxLocalY(float f) {
    }

    public void setResizeListener(OnResizeListener areaRoiView$OnResizeListener0) {

        class com.dji.industry.pilot.manualflight.camera.AreaRoiView.1 implements View.OnTouchListener {
            final AreaRoiView eXe;

            com.dji.industry.pilot.manualflight.camera.AreaRoiView.1(AreaRoiView areaRoiView0) {
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        }

    }
}

