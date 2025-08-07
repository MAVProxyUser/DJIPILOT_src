package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R.styleable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.widget.ImageViewCompat;

public class AppCompatImageHelper {
    private final ImageView mV;
    private TintInfo mW;
    private TintInfo mX;
    private TintInfo mx;

    public AppCompatImageHelper(ImageView imageView0) {
    }

    private boolean Ccccc() {
    }

    void Mmmmmmmmmmm() {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v) {
        TintTypedArray tintTypedArray0 = TintTypedArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mV.getContext(), attributeSet0, styleable.AppCompatImageView, v, 0);
        try {
            Drawable drawable0 = this.mV.getDrawable();
            if(drawable0 == null) {
                int v1 = tintTypedArray0.getResourceId(styleable.AppCompatImageView_srcCompat, -1);
                if(v1 != -1) {
                    drawable0 = AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mV.getContext(), v1);
                    if(drawable0 != null) {
                        this.mV.setImageDrawable(drawable0);
                    }
                }
            }
            if(drawable0 != null) {
                DrawableUtils.Wwwwwwwwwwwwwwwwwwww(drawable0);
            }
            if(tintTypedArray0.hasValue(styleable.AppCompatImageView_tint)) {
                ColorStateList colorStateList0 = tintTypedArray0.getColorStateList(styleable.AppCompatImageView_tint);
                ImageViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mV, colorStateList0);
            }
            if(tintTypedArray0.hasValue(styleable.AppCompatImageView_tintMode)) {
                PorterDuff.Mode porterDuff$Mode0 = DrawableUtils.parseTintMode(tintTypedArray0.getInt(styleable.AppCompatImageView_tintMode, -1), null);
                ImageViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mV, porterDuff$Mode0);
            }
        }
        catch(Throwable throwable0) {
            tintTypedArray0.recycle();
            throw throwable0;
        }
        tintTypedArray0.recycle();
    }

    ColorStateList getSupportImageTintList() {
        return this.mX == null ? null : this.mX.mTintList;
    }

    PorterDuff.Mode getSupportImageTintMode() {
    }

    boolean hasOverlappingRendering() {
        Drawable drawable0 = this.mV.getBackground();
        return Build.VERSION.SDK_INT < 21 || !(drawable0 instanceof RippleDrawable);
    }

    public void setImageResource(int v) {
    }

    void setSupportImageTintList(ColorStateList colorStateList0) {
    }

    void setSupportImageTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

