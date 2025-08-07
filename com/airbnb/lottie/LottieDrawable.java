package com.airbnb.lottie;

import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.widget.ImageView.ScaleType;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LottieDrawable extends Drawable implements Animatable, Drawable.Callback {
    static class ColorFilterData {
        final String bdG;
        final String bdH;
        final ColorFilter colorFilter;

        ColorFilterData(String s, String s1, ColorFilter colorFilter0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    interface LazyCompositionTask {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition arg1);
    }

    public @interface RepeatMode {
    }

    public static final int INFINITE;
    public static final int RESTART;
    public static final int REVERSE;
    private static final String TAG;
    private int alpha;
    private LottieComposition bct;
    private String bcz;
    private final LottieValueAnimator bda;
    private boolean bdb;
    private boolean bdc;
    private final Set bdd;
    private final ArrayList bde;
    private final ValueAnimator.AnimatorUpdateListener bdf;
    private ImageView.ScaleType bdg;
    private ImageAssetManager bdh;
    private ImageAssetDelegate bdi;
    private FontAssetManager bdj;
    FontAssetDelegate bdk;
    TextDelegate bdl;
    private boolean bdm;
    private CompositionLayer bdn;
    private boolean bdo;
    private boolean bdp;
    private boolean bdq;
    private boolean bdr;
    private final Matrix matrix;
    private float scale;

    static {
    }

    public void Ooooooooo(int v, int v1) {
        if(this.bct == null) {
            com.airbnb.lottie.LottieDrawable.12 lottieDrawable$120 = new LazyCompositionTask(v, v1) {
                final LottieDrawable bds;
                final int bdx;
                final int bdy;

                @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
                }
            };
            this.bde.add(lottieDrawable$120);
            return;
        }
        this.bda.Kkkkkkkkkkkkkkkkkkkkkkkkkk(((float)v), ((float)v1) + 0.99f);
    }

    public Bitmap QQOOOOOOO(String s) {
    }

    public void QQOOOOOOOO(String s) {
    }

    public void Uuuu(boolean z) {
    }

    public void Uuuuu(boolean z) {
        if(this.bdm == z) {
            return;
        }
        if(Build.VERSION.SDK_INT < 19) {
            Logger.warning("Merge paths are not supported pre-Kit Kat.");
            return;
        }
        this.bdm = z;
        if(this.bct != null) {
            this.uh();
        }
    }

    public Typeface Wwwwwww(String s, String s1) {
        FontAssetManager fontAssetManager0 = this.un();
        return fontAssetManager0 == null ? null : fontAssetManager0.Wwwwwww(s, s1);
    }

    public void Wwwwwww(float f, float f1) {

        class com.airbnb.lottie.LottieDrawable.13 implements LazyCompositionTask {
            final float bdA;
            final LottieDrawable bds;
            final float bdz;

            com.airbnb.lottie.LottieDrawable.13(LottieDrawable lottieDrawable0, float f, float f1) {
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
        float f3;
        if(this.bdn == null) {
            return;
        }
        int v = -1;
        Rect rect0 = this.getBounds();
        float f = ((float)rect0.width()) / ((float)this.bct.getBounds().width());
        float f1 = ((float)rect0.height()) / ((float)this.bct.getBounds().height());
        if(this.bdq) {
            float f2 = Math.min(f, f1);
            if((f2 < 1.0f)) {
                f3 = 1.0f / f2;
                f /= f3;
                f1 /= f3;
            }
            else {
                f3 = 1.0f;
            }
            if((f3 > 1.0f)) {
                v = canvas0.save();
                float f4 = ((float)rect0.width()) / 2.0f;
                float f5 = ((float)rect0.height()) / 2.0f;
                float f6 = f4 * f2;
                float f7 = f2 * f5;
                canvas0.translate(f4 - f6, f5 - f7);
                canvas0.scale(f3, f3, f6, f7);
            }
        }
        this.matrix.reset();
        this.matrix.preScale(f, f1);
        this.bdn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, this.matrix, this.alpha);
        if(v > 0) {
            canvas0.restoreToCount(v);
        }
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
        if(ImageView.ScaleType.FIT_XY == this.bdg) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0);
    }

    static LottieValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0) {
    }

    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
        ImageAssetManager imageAssetManager0 = this.um();
        if(imageAssetManager0 == null) {
            Logger.warning("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmap1 = imageAssetManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bitmap0);
        this.invalidateSelf();
        return bitmap1;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {

        class com.airbnb.lottie.LottieDrawable.11 implements LazyCompositionTask {
            final LottieDrawable bds;
            final String bdu;
            final String bdv;
            final boolean bdw;

            com.airbnb.lottie.LottieDrawable.11(String s, String s1, boolean z) {
                LottieDrawable.this = lottieDrawable0;
                this.bdu = s;
                this.bdv = s1;
                this.bdw = z;
                super();
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
    }

    static CompositionLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, Object object0, LottieValueCallback lottieValueCallback0) {

        class com.airbnb.lottie.LottieDrawable.16 implements LazyCompositionTask {
            final KeyPath bdD;
            final Object bdE;
            final LottieValueCallback bdF;
            final LottieDrawable bds;

            com.airbnb.lottie.LottieDrawable.16(LottieDrawable lottieDrawable0, KeyPath keyPath0, Object object0, LottieValueCallback lottieValueCallback0) {
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, Object object0, SimpleLottieValueCallback simpleLottieValueCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyPath0, object0, new LottieValueCallback(simpleLottieValueCallback0) {
            final SimpleLottieValueCallback bcv;
            final LottieDrawable bds;

            @Override  // com.airbnb.lottie.value.LottieValueCallback
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieFrameInfo lottieFrameInfo0) {
            }
        });
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
        this.bdb = boolean0.booleanValue();
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
    }

    public LottieComposition getComposition() {
    }

    private Context getContext() {
    }

    public int getFrame() {
    }

    public String getImageAssetsFolder() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    public float getMaxFrame() {
    }

    public float getMinFrame() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    public PerformanceTracker getPerformanceTracker() {
    }

    public float getProgress() {
    }

    public int getRepeatCount() {
    }

    public int getRepeatMode() {
    }

    public float getScale() {
    }

    public float getSpeed() {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void invalidateSelf() {
    }

    public boolean isAnimating() {
    }

    public boolean isLooping() {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
    }

    public void removeAllUpdateListeners() {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.bdp = z;
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate0) {
    }

    public void setFrame(int v) {

        class com.airbnb.lottie.LottieDrawable.14 implements LazyCompositionTask {
            final int bdB;
            final LottieDrawable bds;

            com.airbnb.lottie.LottieDrawable.14(LottieDrawable lottieDrawable0, int v) {
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate0) {
    }

    public void setMaxFrame(int v) {

        class com.airbnb.lottie.LottieDrawable.6 implements LazyCompositionTask {
            final LottieDrawable bds;
            final int bdy;

            com.airbnb.lottie.LottieDrawable.6(LottieDrawable lottieDrawable0, int v) {
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void setMaxFrame(String s) {

        class com.airbnb.lottie.LottieDrawable.9 implements LazyCompositionTask {
            final LottieDrawable bds;
            final String bdt;

            com.airbnb.lottie.LottieDrawable.9(LottieDrawable lottieDrawable0, String s) {
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void setMaxProgress(float f) {

        class com.airbnb.lottie.LottieDrawable.7 implements LazyCompositionTask {
            final float bdA;
            final LottieDrawable bds;

            com.airbnb.lottie.LottieDrawable.7(LottieDrawable lottieDrawable0, float f) {
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void setMinAndMaxFrame(String s) {

        class com.airbnb.lottie.LottieDrawable.10 implements LazyCompositionTask {
            final LottieDrawable bds;
            final String bdt;

            com.airbnb.lottie.LottieDrawable.10(String s) {
                LottieDrawable.this = lottieDrawable0;
                this.bdt = s;
                super();
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void setMinFrame(int v) {

        class com.airbnb.lottie.LottieDrawable.4 implements LazyCompositionTask {
            final LottieDrawable bds;
            final int bdx;

            com.airbnb.lottie.LottieDrawable.4(int v) {
                LottieDrawable.this = lottieDrawable0;
                this.bdx = v;
                super();
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void setMinFrame(String s) {
        LottieComposition lottieComposition0 = this.bct;
        if(lottieComposition0 == null) {
            com.airbnb.lottie.LottieDrawable.8 lottieDrawable$80 = new LazyCompositionTask(s) {
                final LottieDrawable bds;
                final String bdt;

                @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
                }
            };
            this.bde.add(lottieDrawable$80);
            return;
        }
        Marker marker0 = lottieComposition0.OO0(s);
        if(marker0 != null) {
            this.setMinFrame(((int)marker0.bcJ));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + s + ".");
    }

    public void setMinProgress(float f) {
        LottieComposition lottieComposition0 = this.bct;
        if(lottieComposition0 == null) {
            com.airbnb.lottie.LottieDrawable.5 lottieDrawable$50 = new LazyCompositionTask(f) {
                final LottieDrawable bds;
                final float bdz;

                @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
                }
            };
            this.bde.add(lottieDrawable$50);
            return;
        }
        this.setMinFrame(((int)MiscUtils.lerp(lottieComposition0.tV(), this.bct.tW(), f)));
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.bdo = z;
        LottieComposition lottieComposition0 = this.bct;
        if(lottieComposition0 != null) {
            lottieComposition0.setPerformanceTrackingEnabled(z);
        }
    }

    public void setProgress(float f) {
        if(this.bct == null) {
            com.airbnb.lottie.LottieDrawable.15 lottieDrawable$150 = new LazyCompositionTask(f) {
                final float bdC;
                final LottieDrawable bds;

                @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
                    this.bds.setProgress(this.bdC);
                }
            };
            this.bde.add(lottieDrawable$150);
            return;
        }
        L.beginSection("Drawable#setProgress");
        this.bda.Ill(MiscUtils.lerp(this.bct.tV(), this.bct.tW(), f));
        L.OO0000("Drawable#setProgress");
    }

    public void setRepeatCount(int v) {
    }

    public void setRepeatMode(int v) {
    }

    public void setSafeMode(boolean z) {
    }

    public void setScale(float f) {
    }

    void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
    }

    public void setSpeed(float f) {
    }

    public void setTextDelegate(TextDelegate textDelegate0) {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
    }

    public boolean tD() {
    }

    public boolean tF() {
    }

    public boolean tG() {
    }

    public void tH() {

        class com.airbnb.lottie.LottieDrawable.2 implements LazyCompositionTask {
            final LottieDrawable bds;

            com.airbnb.lottie.LottieDrawable.2(LottieDrawable lottieDrawable0) {
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void tI() {

        class com.airbnb.lottie.LottieDrawable.3 implements LazyCompositionTask {
            final LottieDrawable bds;

            com.airbnb.lottie.LottieDrawable.3() {
                LottieDrawable.this = lottieDrawable0;
                super();
            }

            @Override  // com.airbnb.lottie.LottieDrawable$LazyCompositionTask
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }
        }

    }

    public void tJ() {
    }

    public void tK() {
        this.bda.removeAllListeners();
    }

    public void tL() {
        this.bde.clear();
        this.bda.cancel();
    }

    public void tM() {
        this.bde.clear();
        this.bda.tM();
    }

    public void tN() {
        if(this.bda.isRunning()) {
            this.bda.cancel();
        }
        this.bct = null;
        this.bdn = null;
        this.bdh = null;
        this.bda.tN();
        this.invalidateSelf();
    }

    public void tO() {
    }

    public boolean uf() {
        return this.bdm;
    }

    public boolean ug() {
    }

    private void uh() {
        this.bdn = new CompositionLayer(this, LayerParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bct), this.bct.tX(), this.bct);
    }

    public void ui() {
        this.bde.clear();
        this.bda.ui();
    }

    public TextDelegate uj() {
    }

    public boolean uk() {
    }

    private void ul() {
    }

    private ImageAssetManager um() {
    }

    private FontAssetManager un() {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        Drawable.Callback drawable$Callback0 = this.getCallback();
        if(drawable$Callback0 == null) {
            return;
        }
        drawable$Callback0.unscheduleDrawable(this, runnable0);
    }

    class com.airbnb.lottie.LottieDrawable.1 implements ValueAnimator.AnimatorUpdateListener {
        final LottieDrawable bds;

        com.airbnb.lottie.LottieDrawable.1(LottieDrawable lottieDrawable0) {
        }

        @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        }
    }

}

