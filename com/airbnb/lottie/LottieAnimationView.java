package com.airbnb.lottie;

import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View.BaseSavedState;
import android.view.View;
import android.widget.ImageView.ScaleType;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.io.InputStream;
import java.util.List;
import java.util.Set;

public class LottieAnimationView extends AppCompatImageView {
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        String bcj;
        int bck;
        float bcx;
        boolean bcy;
        String bcz;
        int repeatCount;
        int repeatMode;

        static {
        }

        private SavedState(Parcel parcel0) {
        }

        SavedState(Parcel parcel0, com.airbnb.lottie.LottieAnimationView.1 lottieAnimationView$10) {
        }

        SavedState(Parcelable parcelable0) {
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        class com.airbnb.lottie.LottieAnimationView.SavedState.1 implements Parcelable.Creator {
            com.airbnb.lottie.LottieAnimationView.SavedState.1() {
                super();
            }

            public SavedState Wwwwwwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public SavedState[] df(int v) {
                return new SavedState[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final String TAG;
    private static final LottieListener bcd;
    private final LottieListener bce;
    private final LottieListener bcf;
    private LottieListener bcg;
    private int bch;
    private final LottieDrawable bci;
    private String bcj;
    private int bck;
    private boolean bcl;
    private boolean bcm;
    private boolean bcn;
    private boolean bco;
    private RenderMode bcp;
    private Set bcq;
    private int bcr;
    private LottieTask bcs;
    private LottieComposition bct;
    private boolean isInitialized;

    static {
        LottieAnimationView.TAG = "LottieAnimationView";
        LottieAnimationView.bcd = new LottieListener() {
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // com.airbnb.lottie.LottieListener
            public void onResult(Object object0) {
            }
        };
    }

    public LottieAnimationView(Context context0) {
    }

    public LottieAnimationView(Context context0, AttributeSet attributeSet0) {
    }

    public LottieAnimationView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Ooooooooo(int v, int v1) {
    }

    @Deprecated
    public void Uuuu(boolean z) {
        this.bci.setRepeatCount((z ? -1 : 0));
    }

    public void Uuuuu(boolean z) {
    }

    public void Wwwwwww(float f, float f1) {
        this.bci.Wwwwwww(f, f1);
    }

    public void Wwwwwwwwww(String s, String s1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    static LottieListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieAnimationView lottieAnimationView0) {
    }

    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
        this.bci.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, z);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieOnCompositionLoadedListener lottieOnCompositionLoadedListener0) {
        return this.bcq.remove(lottieOnCompositionLoadedListener0);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieAnimationView lottieAnimationView0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, Object object0, LottieValueCallback lottieValueCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, Object object0, SimpleLottieValueCallback simpleLottieValueCallback0) {

        class com.airbnb.lottie.LottieAnimationView.4 extends LottieValueCallback {
            final LottieAnimationView bcu;
            final SimpleLottieValueCallback bcv;

            com.airbnb.lottie.LottieAnimationView.4(LottieAnimationView lottieAnimationView0, SimpleLottieValueCallback simpleLottieValueCallback0) {
            }

            @Override  // com.airbnb.lottie.value.LottieValueCallback
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieFrameInfo lottieFrameInfo0) {
                return this.bcv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieFrameInfo0);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, String s) {
        this.setCompositionTask(LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, s));
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieOnCompositionLoadedListener lottieOnCompositionLoadedListener0) {
    }

    @Override  // android.view.View
    public void buildDrawingCache(boolean z) {
    }

    public LottieComposition getComposition() {
    }

    public long getDuration() {
    }

    public int getFrame() {
        return this.bci.getFrame();
    }

    public String getImageAssetsFolder() {
    }

    public float getMaxFrame() {
    }

    public float getMinFrame() {
        return this.bci.getMinFrame();
    }

    public PerformanceTracker getPerformanceTracker() {
    }

    public float getProgress() {
    }

    public int getRepeatCount() {
    }

    public int getRepeatMode() {
        return this.bci.getRepeatMode();
    }

    public float getScale() {
    }

    public float getSpeed() {
    }

    @Override  // android.widget.ImageView
    public void invalidateDrawable(Drawable drawable0) {
    }

    public boolean isAnimating() {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    public void removeAllUpdateListeners() {
        this.bci.removeAllUpdateListeners();
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
    }

    public void setAnimation(int v) {
    }

    public void setAnimation(String s) {
    }

    public void setAnimationFromJson(String s) {
    }

    public void setAnimationFromUrl(String s) {
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.bci.setApplyingOpacityToLayersEnabled(z);
    }

    public void setCacheComposition(boolean z) {
        this.bco = z;
    }

    public void setComposition(LottieComposition lottieComposition0) {
    }

    private void setCompositionTask(LottieTask lottieTask0) {
    }

    public void setFailureListener(LottieListener lottieListener0) {
        this.bcg = lottieListener0;
    }

    public void setFallbackResource(int v) {
        this.bch = v;
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate0) {
        this.bci.setFontAssetDelegate(fontAssetDelegate0);
    }

    public void setFrame(int v) {
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate0) {
        this.bci.setImageAssetDelegate(imageAssetDelegate0);
    }

    public void setImageAssetsFolder(String s) {
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageBitmap(Bitmap bitmap0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageDrawable(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageResource(int v) {
    }

    public void setMaxFrame(int v) {
        this.bci.setMaxFrame(v);
    }

    public void setMaxFrame(String s) {
    }

    public void setMaxProgress(float f) {
    }

    public void setMinAndMaxFrame(String s) {
    }

    public void setMinFrame(int v) {
    }

    public void setMinFrame(String s) {
    }

    public void setMinProgress(float f) {
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.bci.setPerformanceTrackingEnabled(z);
    }

    public void setProgress(float f) {
        this.bci.setProgress(f);
    }

    public void setRenderMode(RenderMode renderMode0) {
    }

    public void setRepeatCount(int v) {
    }

    public void setRepeatMode(int v) {
    }

    public void setSafeMode(boolean z) {
        this.bci.setSafeMode(z);
    }

    public void setScale(float f) {
    }

    @Override  // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
        super.setScaleType(imageView$ScaleType0);
        LottieDrawable lottieDrawable0 = this.bci;
        if(lottieDrawable0 != null) {
            lottieDrawable0.setScaleType(imageView$ScaleType0);
        }
    }

    public void setSpeed(float f) {
    }

    public void setTextDelegate(TextDelegate textDelegate0) {
        this.bci.setTextDelegate(textDelegate0);
    }

    public boolean tD() {
    }

    private void tE() {
    }

    public boolean tF() {
    }

    public boolean tG() {
    }

    public void tH() {
    }

    public void tI() {
    }

    public void tJ() {
    }

    public void tK() {
    }

    public void tL() {
        this.bcl = false;
        this.bci.tL();
        this.tP();
    }

    public void tM() {
    }

    private void tN() {
    }

    public void tO() {
        this.bci.tO();
    }

    private void tP() {
    }

    public void tQ() {
    }

    static LottieListener tR() {
    }

    class com.airbnb.lottie.LottieAnimationView.5 {
        static final int[] bcw;

        static {
        }
    }


    class com.airbnb.lottie.LottieAnimationView.2 implements LottieListener {
        final LottieAnimationView bcu;

        com.airbnb.lottie.LottieAnimationView.2(LottieAnimationView lottieAnimationView0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
        }

        @Override  // com.airbnb.lottie.LottieListener
        public void onResult(Object object0) {
        }
    }


    class com.airbnb.lottie.LottieAnimationView.3 implements LottieListener {
        final LottieAnimationView bcu;

        com.airbnb.lottie.LottieAnimationView.3(LottieAnimationView lottieAnimationView0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        @Override  // com.airbnb.lottie.LottieListener
        public void onResult(Object object0) {
        }
    }

}

