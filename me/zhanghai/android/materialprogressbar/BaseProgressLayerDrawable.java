package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import me.zhanghai.android.materialprogressbar.internal.ThemeUtils;

class BaseProgressLayerDrawable extends LayerDrawable implements IntrinsicPaddingDrawable, MaterialProgressDrawable, ShowBackgroundDrawable, TintableDrawable {
    private float mBackgroundAlpha;
    private IntrinsicPaddingDrawable mBackgroundDrawable;
    private IntrinsicPaddingDrawable mProgressDrawable;
    private IntrinsicPaddingDrawable mSecondaryProgressDrawable;

    public BaseProgressLayerDrawable(Drawable[] arr_drawable, Context context0) {
        super(arr_drawable);
        this.mBackgroundAlpha = ThemeUtils.getFloatFromAttrRes(0x1010033, 0.0f, context0);
        this.setId(0, 0x1020000);
        this.mBackgroundDrawable = (IntrinsicPaddingDrawable)this.getDrawable(0);
        this.setId(1, 0x102000F);
        this.mSecondaryProgressDrawable = (IntrinsicPaddingDrawable)this.getDrawable(1);
        this.setId(2, 0x102000D);
        this.mProgressDrawable = (IntrinsicPaddingDrawable)this.getDrawable(2);
        this.setTint(ThemeUtils.getColorFromAttrRes(attr.colorControlActivated, 0xFF000000, context0));
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.IntrinsicPaddingDrawable
    public boolean getUseIntrinsicPadding() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public void setShowBackground(boolean z) {
        if(((ShowBackgroundDrawable)this.mBackgroundDrawable).getShowBackground() != ((int)z)) {
            ((ShowBackgroundDrawable)this.mBackgroundDrawable).setShowBackground(((boolean)(((int)z))));
            ((ShowBackgroundDrawable)this.mSecondaryProgressDrawable).setShowBackground(((boolean)(((int)z) ^ 1)));
        }
    }

    @Override  // me.zhanghai.android.materialprogressbar.TintableDrawable, android.graphics.drawable.Drawable
    public void setTint(int v) {
    }

    @Override  // android.graphics.drawable.LayerDrawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.TintableDrawable, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.IntrinsicPaddingDrawable
    public void setUseIntrinsicPadding(boolean z) {
    }
}

