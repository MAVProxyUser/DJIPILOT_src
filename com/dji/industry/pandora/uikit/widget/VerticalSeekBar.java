package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatSeekBar;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class VerticalSeekBar extends AppCompatSeekBar {
    public static final int cpc;
    public static final int cpd;
    private Drawable cpe;
    private Method cpf;
    private int cpg;
    private boolean mIsDragging;

    public VerticalSeekBar(Context context0) {
        super(context0);
        this.cpg = 90;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, null, 0, 0);
    }

    public VerticalSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public VerticalSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Tk() {
    }

    private void Tl() {
    }

    private void Tm() {
    }

    boolean Tn() {
    }

    private void Wwwwwwwww(int v, boolean z) {
        synchronized(this) {
            if(this.cpf == null) {
                try {
                    Method method0 = this.getClass().getMethod("setProgress", Integer.TYPE, Boolean.TYPE);
                    method0.setAccessible(true);
                    this.cpf = method0;
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            if(this.cpf == null) {
                super.setProgress(v);
            }
            else {
                try {
                    this.cpf.invoke(this, v, Boolean.valueOf(z));
                }
                catch(IllegalArgumentException | IllegalAccessException | InvocationTargetException unused_ex) {
                }
            }
            this.Tm();
        }
    }

    private void Wwwwwwwwww(MotionEvent motionEvent0) {
    }

    private boolean Wwwwwwwwwww(MotionEvent motionEvent0) {
        switch(motionEvent0.getAction()) {
            case 0: {
                this.ax(true);
                return super.onTouchEvent(motionEvent0);
            }
            case 1: {
                this.ax(false);
                return super.onTouchEvent(motionEvent0);
            }
            default: {
                return super.onTouchEvent(motionEvent0);
            }
        }
    }

    private boolean Wwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void ax(boolean z) {
        ViewParent viewParent0 = this.getParent();
        if(viewParent0 != null) {
            viewParent0.requestDisallowInterceptTouchEvent(z);
        }
    }

    public int getRotationAngle() {
    }

    private VerticalSeekBarWrapper getWrapper() {
    }

    private static boolean iV(int v) {
    }

    @Override  // androidx.appcompat.widget.AppCompatSeekBar
    public void onDraw(Canvas canvas0) {
        synchronized(this) {
            if(!this.Tn()) {
                switch(this.cpg) {
                    case 90: {
                        canvas0.rotate(90.0f);
                        canvas0.translate(0.0f, ((float)(-super.getWidth())));
                        break;
                    }
                    case 270: {
                        canvas0.rotate(-90.0f);
                        canvas0.translate(((float)(-super.getHeight())), 0.0f);
                    }
                }
            }
            super.onDraw(canvas0);
        }
    }

    @Override  // android.widget.AbsSeekBar
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.widget.AbsSeekBar
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.widget.AbsSeekBar
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.AbsSeekBar
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return this.Tn() ? this.Wwwwwwwwwww(motionEvent0) : this.Wwwwwwwwwwww(motionEvent0);
    }

    @Override  // android.widget.ProgressBar
    public void setProgress(int v) {
    }

    public void setRotationAngle(int v) {
    }

    @Override  // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable0) {
    }
}

