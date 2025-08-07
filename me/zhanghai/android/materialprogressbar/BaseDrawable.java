package me.zhanghai.android.materialprogressbar;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;

abstract class BaseDrawable extends Drawable implements TintableDrawable {
    class DummyConstantState extends Drawable.ConstantState {
        private DummyConstantState(BaseDrawable baseDrawable0) {
        }

        DummyConstantState(BaseDrawable baseDrawable0, me.zhanghai.android.materialprogressbar.BaseDrawable.1 baseDrawable$10) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
            return BaseDrawable.this;
        }
    }

    protected int mAlpha;
    protected ColorFilter mColorFilter;
    private DummyConstantState mConstantState;
    protected PorterDuffColorFilter mTintFilter;
    protected ColorStateList mTintList;
    protected PorterDuff.Mode mTintMode;

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
    }

    protected ColorFilter getColorFilterForDrawing() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    protected abstract void onDraw(Canvas arg1, int arg2, int arg3);

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public void setTint(int v) {
    }

    @Override  // android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public void setTintList(ColorStateList colorStateList0) {
        this.mTintList = colorStateList0;
        if(this.updateTintFilter()) {
            this.invalidateSelf();
        }
    }

    @Override  // android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    private boolean updateTintFilter() {
    }

    class me.zhanghai.android.materialprogressbar.BaseDrawable.1 {
    }

}

