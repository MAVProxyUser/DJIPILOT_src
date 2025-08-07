package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ProgressBar;

public class MaterialProgressBar extends ProgressBar {
    static class TintInfo {
        public boolean mHasIndeterminateTint;
        public boolean mHasIndeterminateTintMode;
        public boolean mHasProgressBackgroundTint;
        public boolean mHasProgressBackgroundTintMode;
        public boolean mHasProgressTint;
        public boolean mHasProgressTintMode;
        public boolean mHasSecondaryProgressTint;
        public boolean mHasSecondaryProgressTintMode;
        public ColorStateList mIndeterminateTint;
        public PorterDuff.Mode mIndeterminateTintMode;
        public ColorStateList mProgressBackgroundTint;
        public PorterDuff.Mode mProgressBackgroundTintMode;
        public ColorStateList mProgressTint;
        public PorterDuff.Mode mProgressTintMode;
        public ColorStateList mSecondaryProgressTint;
        public PorterDuff.Mode mSecondaryProgressTintMode;

        private TintInfo() {
        }

        TintInfo(me.zhanghai.android.materialprogressbar.MaterialProgressBar.1 materialProgressBar$10) {
        }
    }

    public static final int DETERMINATE_CIRCULAR_PROGRESS_STYLE_DYNAMIC;
    public static final int DETERMINATE_CIRCULAR_PROGRESS_STYLE_NORMAL;
    public static final int PROGRESS_STYLE_CIRCULAR;
    public static final int PROGRESS_STYLE_HORIZONTAL;
    private static final String TAG;
    private int mProgressStyle;
    private TintInfo mProgressTintInfo;
    private boolean mSuperInitialized;

    static {
    }

    public MaterialProgressBar(Context context0) {
    }

    public MaterialProgressBar(Context context0, AttributeSet attributeSet0) {
    }

    public MaterialProgressBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MaterialProgressBar(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void applyIndeterminateTint() {
        Drawable drawable0 = this.getIndeterminateDrawable();
        if(drawable0 == null) {
            return;
        }
        if((this.mProgressTintInfo.mHasIndeterminateTint) || (this.mProgressTintInfo.mHasIndeterminateTintMode)) {
            drawable0.mutate();
            this.applyTintForDrawable(drawable0, this.mProgressTintInfo.mIndeterminateTint, this.mProgressTintInfo.mHasIndeterminateTint, this.mProgressTintInfo.mIndeterminateTintMode, this.mProgressTintInfo.mHasIndeterminateTintMode);
        }
    }

    private void applyPrimaryProgressTint() {
    }

    private void applyProgressBackgroundTint() {
    }

    private void applyProgressTints() {
    }

    private void applySecondaryProgressTint() {
    }

    private void applyTintForDrawable(Drawable drawable0, ColorStateList colorStateList0, boolean z, PorterDuff.Mode porterDuff$Mode0, boolean z1) {
        if((z) || (z1)) {
            if(z) {
                if((drawable0 instanceof TintableDrawable)) {
                    ((TintableDrawable)drawable0).setTintList(colorStateList0);
                }
                else {
                    Log.w(MaterialProgressBar.TAG, "Drawable did not implement TintableDrawable, it won\'t be tinted below Lollipop");
                    if(Build.VERSION.SDK_INT >= 21) {
                        drawable0.setTintList(colorStateList0);
                    }
                }
            }
            if(z1) {
                if((drawable0 instanceof TintableDrawable)) {
                    ((TintableDrawable)drawable0).setTintMode(porterDuff$Mode0);
                }
                else {
                    Log.w(MaterialProgressBar.TAG, "Drawable did not implement TintableDrawable, it won\'t be tinted below Lollipop");
                    if(Build.VERSION.SDK_INT >= 21) {
                        drawable0.setTintMode(porterDuff$Mode0);
                    }
                }
            }
            if(drawable0.isStateful()) {
                drawable0.setState(this.getDrawableState());
            }
        }
    }

    private void fixCanvasScalingAndColorFilterWhenHardwareAccelerated() {
    }

    @Override  // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return this.isIndeterminate() ? this.getIndeterminateDrawable() : this.getProgressDrawable();
    }

    @Override  // android.widget.ProgressBar
    public ColorStateList getIndeterminateTintList() {
    }

    @Override  // android.widget.ProgressBar
    public PorterDuff.Mode getIndeterminateTintMode() {
    }

    @Override  // android.widget.ProgressBar
    public ColorStateList getProgressBackgroundTintList() {
    }

    @Override  // android.widget.ProgressBar
    public PorterDuff.Mode getProgressBackgroundTintMode() {
        return this.mProgressTintInfo.mProgressBackgroundTintMode;
    }

    public int getProgressStyle() {
    }

    @Override  // android.widget.ProgressBar
    public ColorStateList getProgressTintList() {
    }

    @Override  // android.widget.ProgressBar
    public PorterDuff.Mode getProgressTintMode() {
    }

    @Override  // android.widget.ProgressBar
    public ColorStateList getSecondaryProgressTintList() {
    }

    @Override  // android.widget.ProgressBar
    public PorterDuff.Mode getSecondaryProgressTintMode() {
    }

    public boolean getShowProgressBackground() {
        Drawable drawable0 = this.getCurrentDrawable();
        return (drawable0 instanceof ShowBackgroundDrawable) ? ((ShowBackgroundDrawable)drawable0).getShowBackground() : false;
    }

    private Drawable getTintTargetFromProgressDrawable(int v, boolean z) {
    }

    public boolean getUseIntrinsicPadding() {
        Drawable drawable0 = this.getCurrentDrawable();
        if((drawable0 instanceof IntrinsicPaddingDrawable)) {
            return ((IntrinsicPaddingDrawable)drawable0).getUseIntrinsicPadding();
        }
        throw new IllegalStateException("Drawable does not implement IntrinsicPaddingDrawable");
    }

    private void init(AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // android.widget.ProgressBar
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ProgressBar
    public void setIndeterminate(boolean z) {
    }

    @Override  // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.ProgressBar
    public void setIndeterminateTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.widget.ProgressBar
    public void setIndeterminateTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.widget.ProgressBar
    public void setProgressBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.widget.ProgressBar
    public void setProgressBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.ProgressBar
    public void setProgressTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.widget.ProgressBar
    public void setProgressTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.widget.ProgressBar
    public void setSecondaryProgressTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.widget.ProgressBar
    public void setSecondaryProgressTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.mProgressTintInfo.mSecondaryProgressTintMode = porterDuff$Mode0;
        this.mProgressTintInfo.mHasSecondaryProgressTintMode = true;
        this.applySecondaryProgressTint();
    }

    public void setShowProgressBackground(boolean z) {
    }

    public void setUseIntrinsicPadding(boolean z) {
    }

    class me.zhanghai.android.materialprogressbar.MaterialProgressBar.1 {
    }

}

