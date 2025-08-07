package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;

public class GlideBitmapDrawable extends GlideDrawable {
    static class BitmapState extends Drawable.ConstantState {
        private static final int SA;
        final Bitmap bitmap;
        private static final Paint byn;
        private static final int byo;
        int byp;
        Paint paint;

        static {
        }

        public BitmapState(Bitmap bitmap0) {
        }

        BitmapState(BitmapState glideBitmapDrawable$BitmapState0) {
        }

        void CE() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0) {
        }

        void setAlpha(int v) {
        }

        void setColorFilter(ColorFilter colorFilter0) {
        }
    }

    private final Rect byj;
    private boolean byk;
    private boolean byl;
    private BitmapState bym;
    private int height;
    private int width;

    public GlideBitmapDrawable(Resources resources0, Bitmap bitmap0) {
    }

    GlideBitmapDrawable(Resources resources0, BitmapState glideBitmapDrawable$BitmapState0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        if(this.byk) {
            Gravity.apply(0x77, this.width, this.height, this.getBounds(), this.byj);
            this.byk = false;
        }
        canvas0.drawBitmap(this.bym.bitmap, null, this.byj, this.bym.paint);
    }

    @Override  // com.bumptech.glide.load.resource.drawable.GlideDrawable
    public void ec(int v) {
    }

    public Bitmap getBitmap() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // com.bumptech.glide.load.resource.drawable.GlideDrawable
    public boolean isAnimated() {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
        super.onBoundsChange(rect0);
        this.byk = true;
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        this.bym.setColorFilter(colorFilter0);
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
    }
}

