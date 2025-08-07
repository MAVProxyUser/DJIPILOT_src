package dji.publics.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import dji.frame.widget.R.styleable;

public class DJIVSeekBar extends View {
    public interface OnVSBChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar arg1, int arg2, boolean arg3);
    }

    protected int LC;
    protected int dPb;
    private static final int eBU;
    protected int ffx;
    private float fjR;
    protected Drawable gIQ;
    private int hUz;
    protected Drawable lBf;
    protected int lBg;
    protected Drawable lBh;
    private float lBi;
    private OnVSBChangeListener lBj;
    protected int mGravity;
    private boolean mIsDragging;

    public DJIVSeekBar(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.gIQ = null;
        this.ffx = 0;
        this.lBf = null;
        this.dPb = 1;
        this.LC = 0;
        this.lBg = 0;
        this.lBh = null;
        this.mGravity = 80;
        this.hUz = 0;
        this.fjR = 0.0f;
        this.mIsDragging = false;
        this.lBi = 0.0f;
        this.lBj = null;
        this.Mmmmmmmmmm(context0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.VerticalSB, 0, 0);
        this.ffx = typedArray0.getDimensionPixelSize(styleable.VerticalSB_progressHeight, this.ffx);
        Drawable drawable0 = typedArray0.getDrawable(styleable.VerticalSB_progressDrawable);
        if(drawable0 != null) {
            this.setProgressDrawable(drawable0);
        }
        this.setMax(typedArray0.getInt(styleable.VerticalSB_max, this.dPb));
        this.setProgress(typedArray0.getInt(styleable.VerticalSB_progress, this.LC));
        this.setSecondaryProgress(typedArray0.getInt(styleable.VerticalSB_secondaryProgress, this.lBg));
        Drawable drawable1 = typedArray0.getDrawable(styleable.VerticalSB_thumb);
        if(drawable1 != null) {
            this.setThumb(drawable1);
        }
        Drawable drawable2 = typedArray0.getDrawable(styleable.VerticalSB_secondaryThumb);
        if(drawable2 != null) {
            this.setSecondaryThumb(drawable2);
        }
        typedArray0.recycle();
    }

    protected void Mmmmmmmmmm(Context context0) {
    }

    void Tk() {
    }

    void Tl() {
        this.mIsDragging = false;
        OnVSBChangeListener dJIVSeekBar$OnVSBChangeListener0 = this.lBj;
        if(dJIVSeekBar$OnVSBChangeListener0 != null) {
            dJIVSeekBar$OnVSBChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    private void Wwwwwwwwww(MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, boolean z1) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, boolean z, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Drawable drawable0, float f) {
    }

    protected void ay(int v, int v1) {
    }

    private void dMB() {
    }

    protected boolean dMC() {
    }

    private Shape getDrawableShape() {
    }

    public int getMax() {
    }

    public int getProgress() {
        return this.LC;
    }

    public int getSecondaryProgress() {
    }

    public Drawable getThumb() {
    }

    @Override  // android.view.View
    public void invalidateDrawable(Drawable drawable0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setMax(int v) {
        if(v < 0) {
            v = 0;
        }
        if(v != this.dPb) {
            this.dPb = v;
            if(this.LC > v) {
                this.LC = v;
            }
            if(this.lBf != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getWidth(), this.getHeight(), this.lBf, (this.dPb == 0 ? 0.0f : ((float)this.LC) / ((float)this.dPb)));
            }
            this.postInvalidate();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x102000D, this.LC, false, false);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x102000F, this.lBg, false, false);
        }
    }

    public void setOnChangeListener(OnVSBChangeListener dJIVSeekBar$OnVSBChangeListener0) {
    }

    private void setProgress(int v, boolean z) {
    }

    public void setProgress(int v) {
        this.setProgress(v, false);
    }

    public void setProgressDrawable(Drawable drawable0) {
    }

    public void setSecondaryProgress(int v) {
    }

    public void setSecondaryThumb(Drawable drawable0) {
    }

    public void setThumb(Drawable drawable0) {
    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }
}

