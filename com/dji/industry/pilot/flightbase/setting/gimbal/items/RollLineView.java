package com.dji.industry.pilot.flightbase.setting.gimbal.items;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class RollLineView extends View implements KeyView {
    private static final int Hw;
    private static final int Hx;
    private static final int dXG;
    private float dXH;
    private float dXI;
    private float dXJ;
    private Path fr;
    private int mHeight;
    private Paint mPaint;
    private int mRadius;
    private int mWidth;

    public RollLineView(Context context0) {
    }

    public RollLineView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public RollLineView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mPaint = new Paint();
        this.dXH = 0.0f;
        this.dXI = 3.0f;
        this.dXJ = 130.0f;
        this.anG();
    }

    private void anG() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        canvas0.save();
        this.fr.reset();
        canvas0.translate(((float)this.mWidth) / this.dXI, ((float)this.mHeight) * (this.dXJ - 21.0f) / this.dXJ);
        this.fr.lineTo(((float)Math.cos(this.dXH)) * ((float)this.mRadius), ((float)(Math.sin(this.dXH) * ((double)this.mRadius))));
        canvas0.drawPath(this.fr, this.mPaint);
        canvas0.restore();
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setDegree(float f) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

