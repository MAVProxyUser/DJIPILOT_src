package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;

abstract class BasePaintDrawable extends BaseDrawable {
    private Paint mPaint;

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    protected final void onDraw(Canvas canvas0, int v, int v1) {
    }

    protected abstract void onDraw(Canvas arg1, int arg2, int arg3, Paint arg4);

    protected abstract void onPreparePaint(Paint arg1);
}

