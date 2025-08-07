package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources.Theme;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;

abstract class VectorDrawableCommon extends Drawable implements TintAwareDrawable {
    Drawable aSJ;

    @Override  // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme resources$Theme0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void clearColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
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

    @Override  // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        Drawable drawable0 = this.aSJ;
        if(drawable0 != null) {
            DrawableCompat.Wwwwwwwwwwwwwww(drawable0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(int v, PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f1) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setState(int[] arr_v) {
    }
}

