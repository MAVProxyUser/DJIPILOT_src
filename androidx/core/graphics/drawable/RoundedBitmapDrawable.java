package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;

public abstract class RoundedBitmapDrawable extends Drawable {
    private static final int SA;
    private int SC;
    private final BitmapShader SD;
    private final Matrix SF;
    final Rect SG;
    private final RectF SH;
    private boolean SI;
    private boolean SJ;
    private int SK;
    private int SL;
    final Bitmap mBitmap;
    private int mGravity;
    private final Paint mPaint;
    private float vt;

    RoundedBitmapDrawable(Resources resources0, Bitmap bitmap0) {
        this.SC = 0xA0;
        this.mGravity = 0x77;
        this.mPaint = new Paint(3);
        this.SF = new Matrix();
        this.SG = new Rect();
        this.SH = new RectF();
        this.SI = true;
        if(resources0 != null) {
            this.SC = resources0.getDisplayMetrics().densityDpi;
        }
        this.mBitmap = bitmap0;
        if(this.mBitmap != null) {
            this.gp();
            this.SD = new BitmapShader(this.mBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            return;
        }
        this.SL = -1;
        this.SK = -1;
        this.SD = null;
    }

    public void Illllll(boolean z) {
        this.SJ = z;
        this.SI = true;
        if(z) {
            this.gr();
            this.mPaint.setShader(this.SD);
            this.invalidateSelf();
            return;
        }
        this.setCornerRadius(0.0f);
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwww(float f) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Rect rect0, Rect rect1) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mPaint.getAlpha();
    }

    public final Bitmap getBitmap() {
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.mPaint.getColorFilter();
    }

    public float getCornerRadius() {
    }

    public int getGravity() {
        return this.mGravity;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.SL;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mGravity != 0x77 || (this.SJ) || (this.mBitmap == null || (this.mBitmap.hasAlpha()) || this.mPaint.getAlpha() < 0xFF || (RoundedBitmapDrawable.Wwwwwwwwwwwwwwwwwwwww(this.vt))) ? -3 : -1;
    }

    public final Paint getPaint() {
    }

    private void gp() {
        this.SK = this.mBitmap.getScaledWidth(this.SC);
        this.SL = this.mBitmap.getScaledHeight(this.SC);
    }

    void gq() {
        if(this.SI) {
            if(this.SJ) {
                int v = Math.min(this.SK, this.SL);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGravity, v, v, this.getBounds(), this.SG);
                int v1 = Math.min(this.SG.width(), this.SG.height());
                int v2 = Math.max(0, (this.SG.width() - v1) / 2);
                int v3 = Math.max(0, (this.SG.height() - v1) / 2);
                this.SG.inset(v2, v3);
                this.vt = ((float)v1) * 0.5f;
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGravity, this.SK, this.SL, this.getBounds(), this.SG);
            }
            this.SH.set(this.SG);
            if(this.SD != null) {
                this.SF.setTranslate(this.SH.left, this.SH.top);
                float f = this.SH.width() / ((float)this.mBitmap.getWidth());
                float f1 = this.SH.height() / ((float)this.mBitmap.getHeight());
                this.SF.preScale(f, f1);
                this.SD.setLocalMatrix(this.SF);
                this.mPaint.setShader(this.SD);
            }
            this.SI = false;
        }
    }

    private void gr() {
    }

    public boolean gs() {
    }

    public boolean hasAntiAlias() {
    }

    public boolean hasMipMap() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    public void setAntiAlias(boolean z) {
        this.mPaint.setAntiAlias(z);
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    public void setCornerRadius(float f) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
    }

    public void setGravity(int v) {
    }

    public void setMipMap(boolean z) {
        throw new UnsupportedOperationException();
    }

    public void setTargetDensity(int v) {
        if(this.SC != v) {
            if(v == 0) {
                v = 0xA0;
            }
            this.SC = v;
            if(this.mBitmap != null) {
                this.gp();
            }
            this.invalidateSelf();
        }
    }

    public void setTargetDensity(Canvas canvas0) {
    }

    public void setTargetDensity(DisplayMetrics displayMetrics0) {
    }
}

