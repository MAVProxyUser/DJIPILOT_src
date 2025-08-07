package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;

public class GifDrawable extends GlideDrawable implements FrameCallback {
    static class GifState extends Drawable.ConstantState {
        BitmapPool bqs;
        BitmapProvider bsr;
        private static final int byo;
        GifHeader bza;
        Transformation bzb;
        int bzc;
        int bzd;
        Bitmap bze;
        Context context;
        byte[] data;

        public GifState(GifHeader gifHeader0, byte[] arr_b, Context context0, Transformation transformation0, int v, int v1, BitmapProvider gifDecoder$BitmapProvider0, BitmapPool bitmapPool0, Bitmap bitmap0) {
        }

        public GifState(GifState gifDrawable$GifState0) {
            if(gifDrawable$GifState0 != null) {
                this.bza = gifDrawable$GifState0.bza;
                this.data = gifDrawable$GifState0.data;
                this.context = gifDrawable$GifState0.context;
                this.bzb = gifDrawable$GifState0.bzb;
                this.bzc = gifDrawable$GifState0.bzc;
                this.bzd = gifDrawable$GifState0.bzd;
                this.bsr = gifDrawable$GifState0.bsr;
                this.bqs = gifDrawable$GifState0.bqs;
                this.bze = gifDrawable$GifState0.bze;
            }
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
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    private int bsM;
    private final GifState byV;
    private final GifDecoder byW;
    private final GifFrameLoader byX;
    private boolean byY;
    private int byZ;
    private final Rect byj;
    private boolean byk;
    private boolean isRunning;
    private boolean isVisible;
    private final Paint paint;

    public GifDrawable(Context context0, BitmapProvider gifDecoder$BitmapProvider0, BitmapPool bitmapPool0, Transformation transformation0, int v, int v1, GifHeader gifHeader0, byte[] arr_b, Bitmap bitmap0) {
    }

    GifDrawable(GifDecoder gifDecoder0, GifFrameLoader gifFrameLoader0, Bitmap bitmap0, BitmapPool bitmapPool0, Paint paint0) {
    }

    GifDrawable(GifState gifDrawable$GifState0) {
        this.byj = new Rect();
        this.isVisible = true;
        this.byZ = -1;
        if(gifDrawable$GifState0 != null) {
            this.byV = gifDrawable$GifState0;
            this.byW = new GifDecoder(gifDrawable$GifState0.bsr);
            this.paint = new Paint();
            this.byW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gifDrawable$GifState0.bza, gifDrawable$GifState0.data);
            this.byX = new GifFrameLoader(gifDrawable$GifState0.context, this, this.byW, gifDrawable$GifState0.bzc, gifDrawable$GifState0.bzd);
            this.byX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gifDrawable$GifState0.bzb);
            return;
        }
        throw new NullPointerException("GifState must not be null");
    }

    public GifDrawable(GifDrawable gifDrawable0, Bitmap bitmap0, Transformation transformation0) {
    }

    public Bitmap CP() {
        return this.byV.bze;
    }

    public GifDecoder CQ() {
    }

    public Transformation CR() {
    }

    private void CS() {
    }

    private void CT() {
        if(this.byW.getFrameCount() == 1) {
            this.invalidateSelf();
            return;
        }
        if(!this.isRunning) {
            this.isRunning = true;
            this.byX.start();
            this.invalidateSelf();
        }
    }

    private void CU() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation transformation0, Bitmap bitmap0) {
    }

    void Zzzzzzz(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // com.bumptech.glide.load.resource.drawable.GlideDrawable
    public void ec(int v) {
        if(v <= 0) {
            switch(v) {
                case -1: 
                case 0: {
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
                }
            }
        }
        if(v == 0) {
            this.byZ = this.byW.AU();
            return;
        }
        this.byZ = v;
    }

    @Override  // com.bumptech.glide.load.resource.gif.GifFrameLoader$FrameCallback
    public void ei(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
    }

    public byte[] getData() {
        return this.byV.data;
    }

    public int getFrameCount() {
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

    boolean isRecycled() {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    public void recycle() {
    }

    private void reset() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        this.paint.setAlpha(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
    }
}

