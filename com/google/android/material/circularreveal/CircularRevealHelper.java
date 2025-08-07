package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path.Direction;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.math.MathUtils;

public class CircularRevealHelper {
    public interface Delegate {
        void actualDraw(Canvas arg1);

        boolean actualIsOpaque();
    }

    public @interface Strategy {
    }

    public static final int BITMAP_SHADER;
    public static final int CLIP_PATH;
    private static final boolean DEBUG;
    public static final int REVEAL_ANIMATOR;
    public static final int STRATEGY;
    private boolean buildingCircularRevealCache;
    private Paint debugPaint;
    private final Delegate delegate;
    private boolean hasCircularRevealCache;
    private Drawable overlayDrawable;
    private RevealInfo revealInfo;
    private final Paint revealPaint;
    private final Path revealPath;
    private final Paint scrimPaint;
    private final View view;

    static {
    }

    public CircularRevealHelper(Delegate circularRevealHelper$Delegate0) {
    }

    public void buildCircularRevealCache() {
    }

    public void destroyCircularRevealCache() {
    }

    public void draw(Canvas canvas0) {
    }

    private void drawDebugCircle(Canvas canvas0, int v, float f) {
    }

    private void drawDebugMode(Canvas canvas0) {
    }

    private void drawOverlayDrawable(Canvas canvas0) {
        if(this.shouldDrawOverlayDrawable()) {
            Rect rect0 = this.overlayDrawable.getBounds();
            float f = this.revealInfo.centerX - ((float)rect0.width()) / 2.0f;
            float f1 = this.revealInfo.centerY - ((float)rect0.height()) / 2.0f;
            canvas0.translate(f, f1);
            this.overlayDrawable.draw(canvas0);
            canvas0.translate(-f, -f1);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
    }

    public int getCircularRevealScrimColor() {
    }

    private float getDistanceToFurthestCorner(RevealInfo circularRevealWidget$RevealInfo0) {
    }

    public RevealInfo getRevealInfo() {
    }

    private void invalidateRevealInfo() {
        if(CircularRevealHelper.STRATEGY == 1) {
            this.revealPath.rewind();
            RevealInfo circularRevealWidget$RevealInfo0 = this.revealInfo;
            if(circularRevealWidget$RevealInfo0 != null) {
                this.revealPath.addCircle(circularRevealWidget$RevealInfo0.centerX, this.revealInfo.centerY, this.revealInfo.radius, Path.Direction.CW);
            }
        }
        this.view.invalidate();
    }

    public boolean isOpaque() {
        return (this.delegate.actualIsOpaque()) && !this.shouldDrawCircularReveal();
    }

    public void setCircularRevealOverlayDrawable(Drawable drawable0) {
    }

    public void setCircularRevealScrimColor(int v) {
    }

    public void setRevealInfo(RevealInfo circularRevealWidget$RevealInfo0) {
        if(circularRevealWidget$RevealInfo0 == null) {
            this.revealInfo = null;
        }
        else {
            RevealInfo circularRevealWidget$RevealInfo1 = this.revealInfo;
            if(circularRevealWidget$RevealInfo1 == null) {
                this.revealInfo = new RevealInfo(circularRevealWidget$RevealInfo0);
            }
            else {
                circularRevealWidget$RevealInfo1.set(circularRevealWidget$RevealInfo0);
            }
            if(MathUtils.geq(circularRevealWidget$RevealInfo0.radius, this.getDistanceToFurthestCorner(circularRevealWidget$RevealInfo0), 0.0001f)) {
                this.revealInfo.radius = 3.402823E+38f;
            }
        }
        this.invalidateRevealInfo();
    }

    private boolean shouldDrawCircularReveal() {
    }

    private boolean shouldDrawOverlayDrawable() {
    }

    private boolean shouldDrawScrim() {
    }
}

