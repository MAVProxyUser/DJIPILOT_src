package com.wx.wheelview.graphics;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.wx.wheelview.widget.WheelView.WheelViewStyle;

public class WheelDrawable extends Drawable {
    private Paint ekI;
    protected WheelViewStyle iLX;
    protected int mHeight;
    protected int mWidth;

    public WheelDrawable(int v, int v1, WheelViewStyle wheelView$WheelViewStyle0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        canvas0.drawRect(0.0f, 0.0f, ((float)this.mWidth), ((float)this.mHeight), this.ekI);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    private void init() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }
}

