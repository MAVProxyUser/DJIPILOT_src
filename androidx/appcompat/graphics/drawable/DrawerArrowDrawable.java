package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

public class DrawerArrowDrawable extends Drawable {
    public @interface ArrowDirection {
    }

    public static final int fh;
    public static final int fi;
    public static final int fj;
    public static final int fk;
    private static final float fl;
    private float fm;
    private float fn;
    private float fo;
    private float fp;
    private boolean fq;
    private final Path fr;
    private boolean fs;
    private float ft;
    private float fu;
    private int fw;
    private final Paint mPaint;
    private final int mSize;

    static {
        DrawerArrowDrawable.fl = 0.785398f;
    }

    public DrawerArrowDrawable(Context context0) {
    }

    public float IIl() {
    }

    public float IIll() {
        return this.fo;
    }

    public float IIlll() {
    }

    public boolean O00000000() {
    }

    public float O000000000() {
    }

    public float O0000000000() {
        return this.mPaint.getStrokeWidth();
    }

    public void Wwwwwwwwwwwwwww(boolean z) {
    }

    public void Wwwwwwwwwwwwwwww(boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
        if(f != this.fp) {
            this.fp = f;
            this.invalidateSelf();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    public int getColor() {
        return this.mPaint.getColor();
    }

    public int getDirection() {
        return this.fw;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint getPaint() {
    }

    public float getProgress() {
    }

    private static float lerp(float f, float f1, float f2) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        if(v != this.mPaint.getAlpha()) {
            this.mPaint.setAlpha(v);
            this.invalidateSelf();
        }
    }

    public void setColor(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    public void setDirection(int v) {
    }

    public void setProgress(float f) {
    }
}

