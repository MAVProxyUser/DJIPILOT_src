package com.bumptech.glide;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.provider.ChildLoadProvider;
import com.bumptech.glide.provider.LoadProvider;
import com.bumptech.glide.request.FutureTarget;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestFutureTarget;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import com.bumptech.glide.request.animation.GlideAnimationFactory;
import com.bumptech.glide.request.animation.ViewPropertyAnimation.Animator;
import com.bumptech.glide.request.target.Target;

public class GenericRequestBuilder implements Cloneable {
    private int bch;
    protected final Class bqB;
    protected final Class bqC;
    protected final RequestTracker bqD;
    protected final Lifecycle bqE;
    private ChildLoadProvider bqF;
    private Object bqG;
    private Key bqH;
    private boolean bqI;
    private int bqJ;
    private int bqK;
    private RequestListener bqL;
    private Float bqM;
    private GenericRequestBuilder bqN;
    private Float bqO;
    private Drawable bqP;
    private Drawable bqQ;
    private boolean bqR;
    private GlideAnimationFactory bqS;
    private int bqT;
    private int bqU;
    private DiskCacheStrategy bqV;
    private Transformation bqW;
    private boolean bqX;
    private boolean bqY;
    private Drawable bqZ;
    protected final Glide bqz;
    protected final Context context;
    private Priority priority;

    GenericRequestBuilder(Context context0, Class class0, LoadProvider loadProvider0, Class class1, Glide glide0, RequestTracker requestTracker0, Lifecycle lifecycle0) {
    }

    GenericRequestBuilder(LoadProvider loadProvider0, Class class0, GenericRequestBuilder genericRequestBuilder0) {
    }

    public Target Ag() {
        return this.Lllllllllll(0x80000000, 0x80000000);
    }

    private Priority Ah() {
    }

    public GenericRequestBuilder IIllll(float f) {
        if(f >= 0.0f && f <= 1.0f) {
            this.bqM = f;
            return this;
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public GenericRequestBuilder IIlllll(float f) {
        if(f >= 0.0f && f <= 1.0f) {
            this.bqO = f;
            return this;
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public GenericRequestBuilder Illlllllllllllllllllllllllll(Object object0) {
    }

    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    public Target Lllllllllll(int v, int v1) {
    }

    public FutureTarget Llllllllllll(int v, int v1) {
        FutureTarget futureTarget0 = new RequestFutureTarget(this.bqz.getMainHandler(), v, v1);
        this.bqz.getMainHandler().post(new Runnable(((RequestFutureTarget)futureTarget0)) {
            final RequestFutureTarget bra;
            final GenericRequestBuilder brb;

            @Override
            public void run() {
            }
        });
        return futureTarget0;
    }

    public GenericRequestBuilder Ooooooo(int v, int v1) {
    }

    public Target Wwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0) {
    }

    private Request Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Target target0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericRequestBuilder genericRequestBuilder0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Encoder encoder0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceEncoder resourceEncoder0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskCacheStrategy diskCacheStrategy0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceTranscoder resourceTranscoder0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestListener requestListener0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator viewPropertyAnimation$Animator0) {
    }

    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation[] arr_transformation) {
    }

    public Target Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Target target0) {
    }

    private Request Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Target target0, float f, Priority priority0, RequestCoordinator requestCoordinator0) {
    }

    private Request Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Target target0, ThumbnailRequestCoordinator thumbnailRequestCoordinator0) {
    }

    GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GlideAnimationFactory glideAnimationFactory0) {
    }

    public GenericRequestBuilder Zzzzzzzzzzz(boolean z) {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public GenericRequestBuilder du(int v) {
    }

    public GenericRequestBuilder dv(int v) {
    }

    public GenericRequestBuilder dw(int v) {
    }

    public GenericRequestBuilder dx(int v) {
    }

    void zQ() {
    }

    void zR() {
    }

    public GenericRequestBuilder zS() {
        try {
            GenericRequestBuilder genericRequestBuilder0 = (GenericRequestBuilder)super.clone();
            genericRequestBuilder0.bqF = this.bqF == null ? null : this.bqF.Dp();
            return genericRequestBuilder0;
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            throw new RuntimeException(cloneNotSupportedException0);
        }
    }

    public GenericRequestBuilder zT() {
    }

    public GenericRequestBuilder zU() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Transformation[]{UnitTransformation.Cy()});
    }

    class com.bumptech.glide.GenericRequestBuilder.2 {
        static final int[] aMO;

        static {
            com.bumptech.glide.GenericRequestBuilder.2.aMO = new int[ImageView.ScaleType.values().length];
            try {
                com.bumptech.glide.GenericRequestBuilder.2.aMO[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.bumptech.glide.GenericRequestBuilder.2.aMO[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.bumptech.glide.GenericRequestBuilder.2.aMO[ImageView.ScaleType.FIT_START.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.bumptech.glide.GenericRequestBuilder.2.aMO[ImageView.ScaleType.FIT_END.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

