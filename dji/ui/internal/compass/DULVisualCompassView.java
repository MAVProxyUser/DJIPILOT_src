package dji.ui.internal.compass;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class DULVisualCompassView extends View {
    private final RectF gGY;
    private int mColor;
    private float mDistance;
    private int mInterval;
    private int mJh;
    private static final float mJi;
    private int[] mJj;
    private boolean mJk;
    private final Paint mPaint;
    private int mWidth;

    public DULVisualCompassView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.mInterval = 100;
        this.mDistance = 400.0f;
        this.mJh = 4;
        this.mJj = new int[]{5, 5, 5, 5, 5, 5, 5};
        this.mPaint = new Paint();
        this.mColor = 0x77FFFFFF;
        this.mWidth = 0;
        this.gGY = new RectF();
        this.mJk = false;
        this.init();
    }

    private void Kkkkkkkkkkk(Canvas canvas0) {
    }

    private void Kkkkkkkkkkkk(Canvas canvas0) {
    }

    private void Kkkkkkkkkkkkk(Canvas canvas0) {
    }

    private int US(int v) {
    }

    private float dB(float f) {
    }

    private int dC(float f) {
        return Color.argb(((int)(((float)Color.alpha(this.mColor)) * (1.0f - f))), Color.red(this.mColor), Color.green(this.mColor), Color.blue(this.mColor));
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    public void setDistance(float f) {
    }

    public void setHasVisual(boolean z) {
        this.postInvalidate();
    }

    public void setInterval(int v) {
    }

    public void setLineDistance(int v) {
    }

    public void setLines(int v) {
    }
}

