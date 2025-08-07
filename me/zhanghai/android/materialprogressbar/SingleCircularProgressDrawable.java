package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;

class SingleCircularProgressDrawable extends BaseSingleCircularProgressDrawable implements ShowBackgroundDrawable {
    private static final int LEVEL_MAX;
    private static final float START_ANGLE_MAX_DYNAMIC;
    private static final float START_ANGLE_MAX_NORMAL;
    private static final float SWEEP_ANGLE_MAX;
    private boolean mShowBackground;
    private final float mStartAngleMax;

    SingleCircularProgressDrawable(int v) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseSingleCircularProgressDrawable
    protected void onDrawRing(Canvas canvas0, Paint paint0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int v) {
        this.invalidateSelf();
        return true;
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public void setShowBackground(boolean z) {
    }
}

