package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;

class CircularProgressBackgroundDrawable extends BaseSingleCircularProgressDrawable implements ShowBackgroundDrawable {
    private boolean mShow;

    CircularProgressBackgroundDrawable() {
        this.mShow = true;
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void draw(Canvas canvas0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
        return this.mShow;
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseSingleCircularProgressDrawable
    protected void onDrawRing(Canvas canvas0, Paint paint0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public void setShowBackground(boolean z) {
        if(this.mShow != z) {
            this.mShow = z;
            this.invalidateSelf();
        }
    }
}

