package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;

public class AreaView extends FrameLayout {
    public interface OnResizeListener {
        void onStartResize(View arg1, int arg2);
    }

    public static int Ar;
    private ImageView cpj;
    private ImageView cpk;
    private final RectF cpl;
    private OnResizeListener cpm;
    private float cpn;
    private float cpo;
    protected int cpp;
    protected int cpq;
    protected boolean cpr;
    private Path fr;
    public static int hq;
    private Paint mPaint;

    static {
    }

    public AreaView(Context context0, AttributeSet attributeSet0) {
    }

    private boolean Kkkkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    private void Tp() {
    }

    public boolean Tq() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
        float f = rectF0.left;
        float f1 = rectF0.top;
        float f2 = rectF0.right;
        float f3 = rectF0.bottom;
        this.setVisibility(0);
        int v = (int)Math.abs(f - f2);
        if((f > f2)) {
            f = f2;
        }
        int v1 = (int)Math.abs(f1 - f3);
        if(f1 <= f3) {
            f3 = f1;
        }
        this.setLeft(0);
        this.setTop(0);
        this.setX(f);
        this.setY(f3);
        int v2 = v < AreaView.hq ? AreaView.hq : v;
        int v3 = v1 < AreaView.Ar ? AreaView.Ar : v1;
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)this.getLayoutParams();
        if(frameLayout$LayoutParams0.width != v2 || frameLayout$LayoutParams0.height != v3) {
            frameLayout$LayoutParams0.width = v2;
            frameLayout$LayoutParams0.height = v3;
            frameLayout$LayoutParams0.gravity = 0x800033;
            this.setLayoutParams(frameLayout$LayoutParams0);
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int v, int v1) {
    }

    static OnResizeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaView areaView0) {
    }

    public void Xxxxx(int v, int v1) {
    }

    public int getAreaBackground() {
    }

    public boolean getBisectrixEnable() {
    }

    public int getColNum() {
    }

    public final RectF getLocalRect() {
    }

    public int getResizeRes() {
    }

    public int getRowNum() {
    }

    public int getTopLeftResizeRes() {
    }

    public static boolean lambda$GYMmqqdUQYFzkS0j2KOasoSZ8bg(AreaView areaView0, View view0, MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setColNum(int v) {
    }

    public void setMaxLocalX(float f) {
        this.cpn = f;
    }

    public void setMaxLocalY(float f) {
        this.cpo = f;
    }

    public void setResizeListener(OnResizeListener areaView$OnResizeListener0) {

        class com.dji.industry.pandora.uikit.widget.cell.AreaView.1 implements View.OnTouchListener {
            final AreaView cps;

            com.dji.industry.pandora.uikit.widget.cell.AreaView.1(AreaView areaView0) {
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
                if(motionEvent0.getAction() == 0 && AreaView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cps) != null) {
                    AreaView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cps).onStartResize(this.cps, 1);
                }
                return false;
            }
        }

    }

    public void setRowNum(int v) {
    }
}

