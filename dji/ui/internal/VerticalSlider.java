package dji.ui.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import dji.ui.base.OldFrameLayoutWidget;

public abstract class VerticalSlider extends OldFrameLayoutWidget implements View.OnTouchListener {
    private static final int ALPHA;
    private float HU;
    private int maxX;
    private int maxY;
    private static final int mxG;
    private Bitmap mxH;
    private Bitmap mxI;
    private Bitmap mxJ;
    private Bitmap mxK;
    private int mxL;
    private int mxM;
    private float mxN;
    private final int mxO;
    private boolean mxP;
    private int mxQ;
    private final Paint mxR;
    private Paint mxS;
    private Paint mxT;
    private int offsetX;
    private int offsetY;
    private float scale;
    private float startY;

    public VerticalSlider(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, float f) {
    }

    protected void dYL() {
        this.mxS = this.mxR;
        this.mxT = null;
        this.HU = 0.0f;
        this.mxN = 0.0f;
    }

    protected void dYM() {
    }

    protected void dx(float f) {
    }

    protected abstract void dy(float arg1);

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        this.setOnTouchListener(this);
        this.setWillNotDraw(false);
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        canvas0.save();
        canvas0.clipRect(this.offsetX, this.offsetY, this.maxX + this.offsetX, this.maxY + this.offsetY);
        canvas0.drawBitmap(this.mxI, ((float)this.offsetX), ((float)this.offsetY) - ((float)this.maxY) / 2.0f + this.HU + this.mxN, null);
        canvas0.restore();
        canvas0.drawBitmap(this.mxH, 0.0f, 0.0f, null);
        canvas0.drawBitmap(this.mxJ, ((float)this.mxL), ((float)this.mxM), this.mxS);
        canvas0.drawBitmap(this.mxK, ((float)this.mxL), ((float)(this.mxQ - this.mxM * 2)), this.mxT);
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        float f = motionEvent0.getY();
        switch(motionEvent0.getAction()) {
            case 0: {
                this.startY = f;
                this.mxP = false;
                return true;
            }
            case 1: {
                if(!this.mxP) {
                    float f1 = this.startY;
                    int v = this.offsetY;
                    if((f1 <= ((float)v))) {
                        this.dYL();
                        this.invalidate();
                    }
                    else if((f1 >= ((float)(v + this.maxY)))) {
                        this.dYM();
                        this.invalidate();
                    }
                }
                this.mxN += this.HU;
                this.HU = 0.0f;
                this.dy(this.mxN / ((float)this.maxY));
                return true;
            }
            case 2: {
                break;
            }
            default: {
                return false;
            }
        }
        if((Math.abs(this.startY - f) > ((float)this.mxO))) {
            int v1 = this.maxY;
            this.HU = this.scale * (f - this.startY) / ((float)v1);
            this.mxP = true;
            float f2 = this.HU;
            float f3 = this.mxN;
            if((f2 + f3 < 0.0f)) {
                this.dYL();
            }
            else if((f2 + f3 > ((float)v1))) {
                this.dYM();
            }
            else {
                this.mxS = null;
                this.mxT = null;
            }
            this.invalidate();
        }
        return true;
    }
}

