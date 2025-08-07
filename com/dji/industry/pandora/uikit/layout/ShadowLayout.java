package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.dji.industry.pandora.R.color;
import com.dji.industry.pandora.R.dimen;
import com.dji.industry.pandora.R.styleable;

public class ShadowLayout extends FrameLayout {
    private float aDK;
    private float aDL;
    private int chC;
    private float chD;
    private boolean chE;
    private boolean chF;
    private float vt;

    public ShadowLayout(Context context0) {
    }

    public ShadowLayout(Context context0, AttributeSet attributeSet0) {
    }

    public ShadowLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Rz() {
    }

    private void Uuuu(int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, styleable.ShadowLayout);
        if(typedArray0 == null) {
            return;
        }
        try {
            float f = this.getResources().getDimension(dimen.dic_radius_default_corner);
            this.vt = typedArray0.getDimension(styleable.ShadowLayout_sl_cornerRadius, f);
            float f1 = this.getResources().getDimension(dimen.dic_radius_default_shadow);
            this.chD = typedArray0.getDimension(styleable.ShadowLayout_sl_shadowRadius, f1);
            this.aDK = typedArray0.getDimension(styleable.ShadowLayout_sl_dx, 0.0f);
            this.aDL = typedArray0.getDimension(styleable.ShadowLayout_sl_dy, 0.0f);
            int v = this.getResources().getColor(color.dic_color_c30_default_shadow);
            this.chC = typedArray0.getColor(styleable.ShadowLayout_sl_shadowColor, v);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    private TypedArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int[] arr_v) {
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f, float f1, float f2, float f3, int v2, int v3) {
        Bitmap bitmap0 = Bitmap.createBitmap(v, v1, Bitmap.Config.ALPHA_8);
        Canvas canvas0 = new Canvas(bitmap0);
        RectF rectF0 = new RectF(f1, f1, ((float)v) - f1, ((float)v1) - f1);
        if((f3 > 0.0f)) {
            rectF0.top += f3;
            rectF0.bottom -= f3;
        }
        else if((f3 < 0.0f)) {
            rectF0.top += Math.abs(f3);
            rectF0.bottom -= Math.abs(f3);
        }
        if((f2 > 0.0f)) {
            rectF0.left += f2;
            rectF0.right -= f2;
        }
        else if((f2 < 0.0f)) {
            rectF0.left += Math.abs(f2);
            rectF0.right -= Math.abs(f2);
        }
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        paint0.setColor(v3);
        paint0.setStyle(Paint.Style.FILL);
        if(!this.isInEditMode()) {
            paint0.setShadowLayer(f1, f2, f3, v2);
        }
        canvas0.drawRoundRect(rectF0, f, f, paint0);
        return bitmap0;
    }

    @Override  // android.view.View
    protected int getSuggestedMinimumHeight() {
    }

    @Override  // android.view.View
    protected int getSuggestedMinimumWidth() {
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setInvalidateShadowOnSizeChanged(boolean z) {
    }
}

