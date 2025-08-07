package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.R.color;
import com.yalantis.ucrop.model.AspectRatio;

public class AspectRatioTextView extends TextView {
    private Paint fjl;
    private String iOd;
    private float iOe;
    private float iOf;
    private final Rect iQq;
    private int iQr;
    private float iQs;

    public AspectRatioTextView(Context context0) {
    }

    public AspectRatioTextView(Context context0, AttributeSet attributeSet0) {
    }

    public AspectRatioTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AspectRatioTextView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void EX(int v) {
        Paint paint0 = this.fjl;
        if(paint0 != null) {
            paint0.setColor(v);
        }
        this.setTextColor(new ColorStateList(new int[][]{new int[]{0x10100A1}, new int[]{0}}, new int[]{v, ContextCompat.Wwwwwwwwwwwwwwwww(this.getContext(), color.ucrop_color_widget)}));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
    }

    private void cMs() {
        if(this.iQs != 0.0f) {
            float f = this.iOe;
            this.iOe = this.iOf;
            this.iOf = f;
            this.iQs = this.iOe / this.iOf;
        }
    }

    private void cMt() {
    }

    @Override  // android.widget.TextView
    protected void onDraw(Canvas canvas0) {
    }

    public float pk(boolean z) {
    }

    public void setActiveColor(int v) {
        this.EX(v);
        this.invalidate();
    }

    public void setAspectRatio(AspectRatio aspectRatio0) {
    }
}

