package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

class RoundRectDrawable extends Drawable {
    private final Paint mPaint;
    private PorterDuffColorFilter mTintFilter;
    private PorterDuff.Mode mTintMode;
    private float vf;
    private final RectF vg;
    private final Rect vh;
    private float vj;
    private boolean vk;
    private boolean vl;
    private ColorStateList vm;
    private ColorStateList vn;

    RoundRectDrawable(ColorStateList colorStateList0, float f) {
        this.vk = false;
        this.vl = true;
        this.mTintMode = PorterDuff.Mode.SRC_IN;
        this.vf = f;
        this.mPaint = new Paint(5);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(colorStateList0);
        this.vg = new RectF();
        this.vh = new Rect();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
        if(rect0 == null) {
            rect0 = this.getBounds();
        }
        this.vg.set(((float)rect0.left), ((float)rect0.top), ((float)rect0.right), ((float)rect0.bottom));
        this.vh.set(rect0);
        if(this.vk) {
            this.vh.inset(((int)Math.ceil(RoundRectDrawableWithShadow.calculateHorizontalPadding(this.vj, this.vf, this.vl))), ((int)Math.ceil(RoundRectDrawableWithShadow.calculateVerticalPadding(this.vj, this.vf, this.vl))));
            this.vg.set(this.vh);
        }
    }

    private PorterDuffColorFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z, boolean z1) {
    }

    float aQ() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    public ColorStateList getColor() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override  // android.graphics.drawable.Drawable
    public void getOutline(Outline outline0) {
    }

    public float getRadius() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.vn != null && (this.vn.isStateful()) || (this.vm != null && (this.vm.isStateful()) || (super.isStateful()));
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    public void setColor(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    void setRadius(float f) {
        if(f == this.vf) {
            return;
        }
        this.vf = f;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

