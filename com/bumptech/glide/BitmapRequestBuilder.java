package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ImageVideoBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.StreamBitmapDecoder;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.provider.LoadProvider;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.animation.ViewPropertyAnimation.Animator;
import com.bumptech.glide.request.target.Target;

public class BitmapRequestBuilder extends GenericRequestBuilder implements BitmapOptions {
    private final BitmapPool bqs;
    private Downsampler bqt;
    private DecodeFormat bqu;
    private ResourceDecoder bqv;
    private ResourceDecoder bqw;

    BitmapRequestBuilder(LoadProvider loadProvider0, Class class0, GenericRequestBuilder genericRequestBuilder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder IIllll(float f) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder IIlllll(float f) {
    }

    public BitmapRequestBuilder IIllllll(float f) {
    }

    public BitmapRequestBuilder IIlllllll(float f) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Illlllllllllllllllllllllllll(Object object0) {
    }

    public BitmapRequestBuilder Illllllllllllllllllllllllllll(Object object0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
        return this.Wwww(drawable0);
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    public BitmapRequestBuilder Kkkkkkkkkkkkkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Ooooooo(int v, int v1) {
    }

    public BitmapRequestBuilder Oooooooo(int v, int v1) {
    }

    public BitmapRequestBuilder Www(Drawable drawable0) {
        super.Kkkkkkkkkkkkkkkkkkkkkkkk(drawable0);
        return this;
    }

    public BitmapRequestBuilder Wwww(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public Target Wwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resourceDecoder0);
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
        this.bqw = resourceDecoder0;
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ImageVideoBitmapDecoder(this.bqv, resourceDecoder0));
        return this;
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
        this.bqv = resourceDecoder0;
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ImageVideoBitmapDecoder(resourceDecoder0, this.bqw));
        return this;
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericRequestBuilder genericRequestBuilder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Encoder encoder0) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(key0);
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

    private BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Downsampler downsampler0) {
        this.bqt = downsampler0;
        this.bqv = new StreamBitmapDecoder(downsampler0, this.bqs, this.bqu);
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ImageVideoBitmapDecoder(this.bqv, this.bqw));
        return this;
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapRequestBuilder bitmapRequestBuilder0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenericRequestBuilder genericRequestBuilder0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(genericRequestBuilder0);
        return this;
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(priority0);
        return this;
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecodeFormat decodeFormat0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Encoder encoder0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(key0);
        return this;
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceDecoder resourceDecoder0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceEncoder resourceEncoder0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskCacheStrategy diskCacheStrategy0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceTranscoder resourceTranscoder0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestListener requestListener0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator viewPropertyAnimation$Animator0) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation[] arr_transformation) {
    }

    public BitmapRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapTransformation[] arr_bitmapTransformation) {
    }

    public BitmapRequestBuilder Xx(boolean z) {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder Zzzzzzzzzzz(boolean z) {
        return this.Xx(z);
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public Object clone() throws CloneNotSupportedException {
    }

    public BitmapRequestBuilder dq(int v) {
        super.dx(v);
        return this;
    }

    public BitmapRequestBuilder dr(int v) {
    }

    public BitmapRequestBuilder ds(int v) {
        super.dv(v);
        return this;
    }

    public BitmapRequestBuilder dt(int v) {
        super.du(v);
        return this;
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

    @Override  // com.bumptech.glide.BitmapOptions
    public GenericRequestBuilder zG() {
    }

    @Override  // com.bumptech.glide.BitmapOptions
    public GenericRequestBuilder zH() {
    }

    public BitmapRequestBuilder zI() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Downsampler.byc);
    }

    public BitmapRequestBuilder zJ() {
    }

    public BitmapRequestBuilder zK() {
    }

    public BitmapRequestBuilder zL() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new BitmapTransformation[]{this.bqz.At()});
    }

    public BitmapRequestBuilder zM() {
    }

    public BitmapRequestBuilder zN() {
        super.zT();
        return this;
    }

    public BitmapRequestBuilder zO() {
    }

    public BitmapRequestBuilder zP() {
        return (BitmapRequestBuilder)super.zS();
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    void zQ() {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    void zR() {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder zS() {
        return this.zP();
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder zT() {
    }

    @Override  // com.bumptech.glide.GenericRequestBuilder
    public GenericRequestBuilder zU() {
    }
}

