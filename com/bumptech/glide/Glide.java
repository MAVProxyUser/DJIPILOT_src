package com.bumptech.glide;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.prefill.BitmapPreFiller;
import com.bumptech.glide.load.engine.prefill.PreFillType.Builder;
import com.bumptech.glide.load.model.GenericLoaderFactory;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.gifbitmap.GifBitmapWrapperTransformation;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.load.resource.transcode.TranscoderRegistry;
import com.bumptech.glide.provider.DataLoadProvider;
import com.bumptech.glide.provider.DataLoadProviderRegistry;
import com.bumptech.glide.request.FutureTarget;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.util.Util;
import java.io.File;

public class Glide {
    static class ClearTarget extends ViewTarget {
        public ClearTarget(View view0) {
        }

        @Override  // com.bumptech.glide.request.target.BaseTarget
        public void Kkkkkkkkkkkkkkk(Drawable drawable0) {
        }

        @Override  // com.bumptech.glide.request.target.BaseTarget
        public void Kkkkkkkkkkkkkkkk(Drawable drawable0) {
        }

        @Override  // com.bumptech.glide.request.target.BaseTarget
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, Drawable drawable0) {
        }

        @Override  // com.bumptech.glide.request.target.Target
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
        }
    }

    private static final String TAG;
    private final BitmapPool bqs;
    private final DecodeFormat bqu;
    private static volatile Glide bqz;
    private final GenericLoaderFactory brf;
    private final Engine brg;
    private final MemoryCache brh;
    private final ImageViewTargetFactory bri;
    private final TranscoderRegistry brj;
    private final DataLoadProviderRegistry brk;
    private final CenterCrop brl;
    private final GifBitmapWrapperTransformation brm;
    private final FitCenter brn;
    private final GifBitmapWrapperTransformation bro;
    private final BitmapPreFiller brp;
    private final Handler mainHandler;

    Glide(Engine engine0, MemoryCache memoryCache0, BitmapPool bitmapPool0, Context context0, DecodeFormat decodeFormat0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Deprecated
    public static boolean Aq() {
        return Glide.bqz != null;
    }

    public BitmapPool Ar() {
    }

    Engine As() {
    }

    CenterCrop At() {
    }

    FitCenter Au() {
    }

    GifBitmapWrapperTransformation Av() {
    }

    GifBitmapWrapperTransformation Aw() {
    }

    DecodeFormat Ax() {
    }

    private GenericLoaderFactory Ay() {
    }

    public void Az() {
    }

    public static RequestManager Illlllllllllllllllllllll(Context context0) {
    }

    public static Glide Illllllllllllllllllllllll(Context context0) {
    }

    public static File Illlllllllllllllllllllllll(Context context0) {
    }

    public static RequestManager Wwwwww(Fragment fragment0) {
    }

    public static RequestManager Wwwwwwwwwwww(Activity activity0) {
    }

    public static File Wwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Target target0) {
    }

    public static RequestManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentActivity fragmentActivity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1) {
    }

    public static ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Context context0) {
    }

    public static ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Context context0) {
    }

    DataLoadProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1) {
    }

    public static RequestManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.app.Fragment fragment0) {
    }

    public static ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Context context0) {
    }

    public static ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1, Context context0) {
        if(class0 == null) {
            if(Log.isLoggable("Glide", 3)) {
                Log.d("Glide", "Unable to load null model, setting placeholder only");
            }
            return null;
        }
        return Glide.Illllllllllllllllllllllll(context0).Ay().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, class1);
    }

    public static ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Context context0) {
    }

    public static ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Class class0, Context context0) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GlideBuilder glideBuilder0) {
        Glide.bqz = glideBuilder0.AA();
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FutureTarget futureTarget0) {
    }

    ResourceTranscoder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1) {
    }

    Target Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, Class class0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MemoryCategory memoryCategory0) {
        Util.DS();
        float f = memoryCategory0.getMultiplier();
        this.brh.O00000000(f);
        float f1 = memoryCategory0.getMultiplier();
        this.bqs.O00000000(f1);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1, ModelLoaderFactory modelLoaderFactory0) {
        ModelLoaderFactory modelLoaderFactory1 = this.brf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, class1, modelLoaderFactory0);
        if(modelLoaderFactory1 != null) {
            modelLoaderFactory1.Cu();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder[] arr_preFillType$Builder) {
    }

    public void clearDiskCache() {
    }

    public void dJ(int v) {
        Util.DS();
        this.brh.dJ(v);
        this.bqs.dJ(v);
    }

    Handler getMainHandler() {
        return this.mainHandler;
    }

    public static void t(View view0) {
    }

    static void tearDown() {
    }
}

