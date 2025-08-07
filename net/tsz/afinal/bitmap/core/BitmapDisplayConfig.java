package net.tsz.afinal.bitmap.core;

import android.graphics.Bitmap;
import android.view.animation.Animation;

public class BitmapDisplayConfig {
    public class AnimationType {
        public static final int fadeIn;
        final BitmapDisplayConfig nJD;
        public static final int userDefined;

        public AnimationType(BitmapDisplayConfig bitmapDisplayConfig0) {
        }
    }

    private Animation animation;
    private int animationType;
    private int bitmapHeight;
    private int bitmapWidth;
    private Bitmap loadfailBitmap;
    private Bitmap loadingBitmap;

    public Animation getAnimation() {
    }

    public int getAnimationType() {
    }

    public int getBitmapHeight() {
    }

    public int getBitmapWidth() {
        return this.bitmapWidth;
    }

    public Bitmap getLoadfailBitmap() {
    }

    public Bitmap getLoadingBitmap() {
    }

    public void setAnimation(Animation animation0) {
    }

    public void setAnimationType(int v) {
    }

    public void setBitmapHeight(int v) {
        this.bitmapHeight = v;
    }

    public void setBitmapWidth(int v) {
    }

    public void setLoadfailBitmap(Bitmap bitmap0) {
    }

    public void setLoadingBitmap(Bitmap bitmap0) {
    }
}

