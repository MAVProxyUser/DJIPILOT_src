package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;

class HorizontalProgressBackgroundDrawable extends BaseSingleHorizontalProgressDrawable implements ShowBackgroundDrawable {
    private boolean mShow;

    public HorizontalProgressBackgroundDrawable(Context context0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void draw(Canvas canvas0) {
        if(this.mShow) {
            super.draw(canvas0);
        }
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public void setShowBackground(boolean z) {
    }
}

