package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.lang.reflect.Method;

class WrappedDrawableApi21 extends WrappedDrawableApi14 {
    private static Method SS;
    private static final String TAG;

    WrappedDrawableApi21(Drawable drawable0) {
        super(drawable0);
        this.gv();
    }

    WrappedDrawableApi21(WrappedDrawableState wrappedDrawableState0, Resources resources0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void getOutline(Outline outline0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override  // androidx.core.graphics.drawable.WrappedDrawableApi14
    protected boolean gu() {
    }

    private void gv() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isProjected() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f1) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.core.graphics.drawable.WrappedDrawableApi14
    public boolean setState(int[] arr_v) {
    }

    @Override  // androidx.core.graphics.drawable.WrappedDrawableApi14
    public void setTint(int v) {
        if(this.gu()) {
            super.setTint(v);
            return;
        }
        this.mDrawable.setTint(v);
    }

    @Override  // androidx.core.graphics.drawable.WrappedDrawableApi14
    public void setTintList(ColorStateList colorStateList0) {
        this.mDrawable.setTintList(colorStateList0);
    }

    @Override  // androidx.core.graphics.drawable.WrappedDrawableApi14
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

