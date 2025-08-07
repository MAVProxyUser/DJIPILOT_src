package at.markushi.ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ImageView;

public class CircleButton extends ImageView {
    private static final int aWI;
    private static final int aWJ;
    private static final int aWK;
    private static final int aWL;
    private int aWM;
    private Paint aWN;
    private Paint aWO;
    private float aWP;
    private int aWQ;
    private int aWR;
    private int aWS;
    private ObjectAnimator aWT;
    private int centerX;
    private int centerY;
    private int outerRadius;

    public CircleButton(Context context0) {
    }

    public CircleButton(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.aWR = 0xFF000000;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0);
    }

    public CircleButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private int Oooooooooo(int v, int v1) {
        return Color.argb(Math.min(0xFF, Color.alpha(v)), Math.min(0xFF, Color.red(v) + v1), Math.min(0xFF, Color.green(v) + v1), Math.min(0xFF, Color.blue(v) + v1));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    public float getAnimationProgress() {
    }

    @Override  // android.widget.ImageView
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.centerX = v / 2;
        this.centerY = v1 / 2;
        this.outerRadius = Math.min(v, v1) / 2;
        this.aWM = this.outerRadius - this.aWQ - this.aWQ / 2;
    }

    private void rC() {
    }

    private void rD() {
    }

    public void setAnimationProgress(float f) {
    }

    public void setColor(int v) {
        this.aWR = v;
        this.aWS = this.Oooooooooo(v, 10);
        this.aWN.setColor(this.aWR);
        this.aWO.setColor(this.aWR);
        this.aWO.setAlpha(75);
        this.invalidate();
    }

    @Override  // android.view.View
    public void setPressed(boolean z) {
    }
}

