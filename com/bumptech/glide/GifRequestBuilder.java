package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.gif.GifDrawableTransformation;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.provider.LoadProvider;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.animation.ViewPropertyAnimation.Animator;

public class GifRequestBuilder extends GenericRequestBuilder implements BitmapOptions, DrawableOptions {
    GifRequestBuilder(LoadProvider loadProvider0, Class class0, GenericRequestBuilder genericRequestBuilder0) {
    }

    public GifRequestBuilder Aj() {
    }

    public GifRequestBuilder Ak() {
    }

    public GifRequestBuilder Al() {
    }

    public GifRequestBuilder Am() {
    }

    public GifRequestBuilder An() {
    }

    public GifRequestBuilder Ao() {
        return (GifRequestBuilder)super.zS();
    }

    public GifRequestBuilder IIl(float f) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder IIllll(float f) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder IIlllll(float f) {
    }

    public GifRequestBuilder Illlllllllllllllllllllllll(Object object0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Illlllllllllllllllllllllllll(Object object0) {
        return this.Illlllllllllllllllllllllll(object0);
    }

    public GifRequestBuilder Kkkkkkkkkkkkkkkkk(Drawable drawable0) {
        super.Kkkkkkkkkkkkkkkkkkkkkkkkk(drawable0);
        return this;
    }

    public GifRequestBuilder Kkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    public GifRequestBuilder Kkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    public GifRequestBuilder Lllllllll(int v, int v1) {
    }

    public GifRequestBuilder Llllllllll(int v, int v1) {
    }

    public GifRequestBuilder O0000000000(float f) {
    }

    @Override  // com.bumptech.glide.DrawableOptions
    public GenericRequestBuilder Ooooo(int v, int v1) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Ooooooo(int v, int v1) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resourceDecoder0);
        return this;
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation[] arr_transformation) {
    }

    private GifDrawableTransformation[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation[] arr_transformation) {
        GifDrawableTransformation[] arr_gifDrawableTransformation = new GifDrawableTransformation[arr_transformation.length];
        for(int v = 0; v < arr_transformation.length; ++v) {
            BitmapPool bitmapPool0 = this.bqz.Ar();
            arr_gifDrawableTransformation[v] = new GifDrawableTransformation(arr_transformation[v], bitmapPool0);
        }
        return arr_gifDrawableTransformation;
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwww(resourceDecoder0);
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation[] arr_transformation) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericRequestBuilder genericRequestBuilder0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Encoder encoder0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceEncoder resourceEncoder0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskCacheStrategy diskCacheStrategy0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceTranscoder resourceTranscoder0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestListener requestListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestListener0);
        return this;
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator viewPropertyAnimation$Animator0) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0, int v) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapTransformation[] arr_bitmapTransformation) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericRequestBuilder genericRequestBuilder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(priority0);
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Encoder encoder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceEncoder resourceEncoder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskCacheStrategy diskCacheStrategy0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceTranscoder resourceTranscoder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestListener requestListener0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator viewPropertyAnimation$Animator0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation[] arr_transformation) {
    }

    @Override  // com.bumptech.glide.DrawableOptions
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0, int v) {
    }

    public GifRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifRequestBuilder gifRequestBuilder0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gifRequestBuilder0);
        return this;
    }

    public GifRequestBuilder Zzzzzzzzz(boolean z) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Zzzzzzzzzzz(boolean z) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public Object clone() throws CloneNotSupportedException {
    }

    public GifRequestBuilder dE(int v) {
    }

    public GifRequestBuilder dF(int v) {
    }

    public GifRequestBuilder dG(int v) {
    }

    public GifRequestBuilder dH(int v) {
        super.dv(v);
        return this;
    }

    public GifRequestBuilder dI(int v) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder du(int v) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder dv(int v) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder dw(int v) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder dx(int v) {
    }

    @Override  // com.bumptech.glide.DrawableOptions
    public GenericRequestBuilder dy(int v) {
    }

    @Override  // com.bumptech.glide.BitmapOptions
    public GenericRequestBuilder zG() {
    }

    @Override  // com.bumptech.glide.BitmapOptions
    public GenericRequestBuilder zH() {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    void zQ() {
        this.Ak();
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    void zR() {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder zS() {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder zT() {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder zU() {
    }

    @Override  // com.bumptech.glide.DrawableOptions
    public GenericRequestBuilder zW() {
        return this.Al();
    }
}

