package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

class BaseSingleHorizontalProgressDrawable extends BaseProgressDrawable {
    private static final int PADDED_INTRINSIC_HEIGHT_DP;
    private static final int PROGRESS_INTRINSIC_HEIGHT_DP;
    protected static final RectF RECT_BOUND;
    private static final RectF RECT_PADDED_BOUND;
    private int mPaddedIntrinsicHeight;
    private int mProgressIntrinsicHeight;

    static {
    }

    public BaseSingleHorizontalProgressDrawable(Context context0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onDraw(Canvas canvas0, int v, int v1, Paint paint0) {
    }

    protected void onDrawRect(Canvas canvas0, Paint paint0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onPreparePaint(Paint paint0) {
    }
}

