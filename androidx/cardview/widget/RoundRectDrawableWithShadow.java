package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

class RoundRectDrawableWithShadow extends Drawable {
    interface RoundRectHelper {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas arg1, RectF arg2, float arg3, Paint arg4);
    }

    private static final double COS_45;
    private static final float SHADOW_MULTIPLIER;
    private boolean mDirty;
    private Paint mPaint;
    private boolean vA;
    private boolean vB;
    private ColorStateList vm;
    private final int vo;
    static RoundRectHelper vp;
    private Paint vq;
    private Paint vr;
    private final RectF vs;
    private float vt;
    private Path vu;
    private float vv;
    private float vw;
    private float vx;
    private final int vy;
    private final int vz;

    static {
        RoundRectDrawableWithShadow.COS_45 = 0.707107;
    }

    RoundRectDrawableWithShadow(Resources resources0, ColorStateList colorStateList0, float f, float f1, float f2) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        if(colorStateList0 == null) {
            colorStateList0 = ColorStateList.valueOf(0);
        }
        this.vm = colorStateList0;
        this.mPaint.setColor(this.vm.getColorForState(this.getState(), this.vm.getDefaultColor()));
    }

    private void buildComponents(Rect rect0) {
        this.vs.set(((float)rect0.left) + this.vv, ((float)rect0.top) + this.vv * 1.5f, ((float)rect0.right) - this.vv, ((float)rect0.bottom) - this.vv * 1.5f);
        this.buildShadowCorners();
    }

    private void buildShadowCorners() {
    }

    static float calculateHorizontalPadding(float f, float f1, boolean z) {
    }

    static float calculateVerticalPadding(float f, float f1, boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    private void drawShadow(Canvas canvas0) {
    }

    ColorStateList getColor() {
    }

    float getCornerRadius() {
        return this.vt;
    }

    float getMaxShadowSize() {
    }

    float getMinHeight() {
    }

    float getMinWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect0) {
    }

    float getShadowSize() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
        int v = this.vm.getColorForState(arr_v, this.vm.getDefaultColor());
        if(this.mPaint.getColor() == v) {
            return false;
        }
        this.mPaint.setColor(v);
        this.mDirty = true;
        this.invalidateSelf();
        return true;
    }

    void setAddPaddingForCorners(boolean z) {
        this.vA = z;
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        this.mPaint.setAlpha(v);
        this.vq.setAlpha(v);
        this.vr.setAlpha(v);
    }

    void setColor(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    void setCornerRadius(float f) {
    }

    void setMaxShadowSize(float f) {
    }

    private void setShadowSize(float f, float f1) {
    }

    void setShadowSize(float f) {
    }

    private int toEven(float f) {
    }
}

