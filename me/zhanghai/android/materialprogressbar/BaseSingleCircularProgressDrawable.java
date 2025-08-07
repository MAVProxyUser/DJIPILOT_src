package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

abstract class BaseSingleCircularProgressDrawable extends BaseProgressDrawable {
    private static final RectF RECT_BOUND;
    private static final RectF RECT_PADDED_BOUND;
    private static final RectF RECT_PROGRESS;

    static {
    }

    protected void drawRing(Canvas canvas0, Paint paint0, float f, float f1) {
        canvas0.drawArc(BaseSingleCircularProgressDrawable.RECT_PROGRESS, f - 90.0f, f1, false, paint0);
    }

    @Override  // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onDraw(Canvas canvas0, int v, int v1, Paint paint0) {
    }

    protected abstract void onDrawRing(Canvas arg1, Paint arg2);

    @Override  // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onPreparePaint(Paint paint0) {
    }
}

