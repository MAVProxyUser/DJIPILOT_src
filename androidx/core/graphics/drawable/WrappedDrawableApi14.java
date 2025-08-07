package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;

class WrappedDrawableApi14 extends Drawable implements Drawable.Callback, TintAwareDrawable, WrappedDrawable {
    private int SM;
    private PorterDuff.Mode SO;
    private boolean SQ;
    WrappedDrawableState SR;
    static final PorterDuff.Mode Sy;
    private boolean eb;
    Drawable mDrawable;

    static {
    }

    WrappedDrawableApi14(Drawable drawable0) {
    }

    WrappedDrawableApi14(WrappedDrawableState wrappedDrawableState0, Resources resources0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        this.mDrawable.draw(canvas0);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int v = super.getChangingConfigurations();
        WrappedDrawableState wrappedDrawableState0 = this.SR;
        return wrappedDrawableState0 == null ? v | this.mDrawable.getChangingConfigurations() : v | wrappedDrawableState0.getChangingConfigurations() | this.mDrawable.getChangingConfigurations();
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mDrawable.getIntrinsicHeight();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mDrawable.getIntrinsicWidth();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.mDrawable.getMinimumHeight();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.mDrawable.getMinimumWidth();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int[] getState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
    }

    @Override  // androidx.core.graphics.drawable.WrappedDrawable
    public final Drawable getWrappedDrawable() {
    }

    private WrappedDrawableState gt() {
        return new WrappedDrawableState(this.SR);
    }

    protected boolean gu() {
        return true;
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if(!this.eb && super.mutate() == this) {
            this.SR = this.gt();
            Drawable drawable0 = this.mDrawable;
            if(drawable0 != null) {
                drawable0.mutate();
            }
            WrappedDrawableState wrappedDrawableState0 = this.SR;
            if(wrappedDrawableState0 != null) {
                wrappedDrawableState0.SU = this.mDrawable == null ? null : this.mDrawable.getConstantState();
            }
            this.eb = true;
        }
        return this;
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int v) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setState(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int v) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
    }

    @Override  // androidx.core.graphics.drawable.WrappedDrawable
    public final void setWrappedDrawable(Drawable drawable0) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        this.unscheduleSelf(runnable0);
    }
}

