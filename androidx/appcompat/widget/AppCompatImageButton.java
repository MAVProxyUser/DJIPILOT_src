package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableImageSourceView;

public class AppCompatImageButton extends ImageButton implements TintableBackgroundView, TintableImageSourceView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private final AppCompatImageHelper mImageHelper;

    public AppCompatImageButton(Context context0) {
    }

    public AppCompatImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatImageButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.widget.ImageView
    protected void drawableStateChanged() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        return this.mBackgroundTintHelper == null ? null : this.mBackgroundTintHelper.getSupportBackgroundTintList();
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.mBackgroundTintHelper == null ? null : this.mBackgroundTintHelper.getSupportBackgroundTintMode();
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public ColorStateList getSupportImageTintList() {
        return this.mImageHelper == null ? null : this.mImageHelper.getSupportImageTintList();
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public PorterDuff.Mode getSupportImageTintMode() {
    }

    @Override  // android.widget.ImageView
    public boolean hasOverlappingRendering() {
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
    }

    @Override  // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap0) {
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.ImageView
    public void setImageResource(int v) {
    }

    @Override  // android.widget.ImageView
    public void setImageURI(Uri uri0) {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintList(ColorStateList colorStateList0) {
        AppCompatImageHelper appCompatImageHelper0 = this.mImageHelper;
        if(appCompatImageHelper0 != null) {
            appCompatImageHelper0.setSupportImageTintList(colorStateList0);
        }
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

