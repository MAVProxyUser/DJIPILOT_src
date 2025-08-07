package com.dji.industry.pilot.playback.data.model;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import com.dji.industry.pilot.playback.data.error.DJIErrorException;
import com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback;
import com.dji.industry.pilot.playback.data.fetcher.MediaFetcher;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import dji.common.error.DJIError;
import dji.sdk.media.DownloadListener;
import dji.sdk.media.MediaFile.MediaType;
import dji.sdk.media.MediaFile;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;

public class DroneMedia implements Media, Serializable {
    private CustomCameraType mCustomCameraType;
    private float mFrameRate;
    private int mHeight;
    private boolean mHighQualityPreviewDownload;
    private MediaFetcher mMediaFetcher;
    private MediaFile mMediaFile;
    private String mMimeType;
    private WeakReference mOrigin;
    private String mOriginPath;
    private WeakReference mPreview;
    private ShootPhotoMode mShootPhotoMode;
    private WeakReference mThumbnail;
    private int mWidth;

    public DroneMedia(MediaFile mediaFile0, MediaFetcher mediaFetcher0) {
    }

    private void Lllll(long v) throws Exception {
        this.mMediaFetcher.remove(v);
    }

    private void Llllll(long v) throws Exception {
    }

    private void Lllllll(long v) throws Exception {
    }

    private void QQOOOOOOO(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void QQOOOOOOOO(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void QQOOOOOOOOO(ObservableEmitter observableEmitter0) throws Exception {
        if(this.mOrigin != null && this.mOrigin.get() != null && !((Bitmap)this.mOrigin.get()).isRecycled()) {
            observableEmitter0.onNext(this.mOrigin.get());
            observableEmitter0.onComplete();
            return;
        }
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmap0 = BitmapFactory.decodeFile(this.mOriginPath, bitmapFactory$Options0);
        this.mOrigin = new WeakReference(bitmap0);
        observableEmitter0.onNext(bitmap0);
        observableEmitter0.onComplete();
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {

        class com.dji.industry.pilot.playback.data.model.DroneMedia.2 implements Function {
            private int geH;
            final DroneMedia geO;

            com.dji.industry.pilot.playback.data.model.DroneMedia.2(DroneMedia droneMedia0) {
            }

            public ObservableSource Wwwwwwwwwww(Throwable throwable0) throws Exception {
                --this.geH;
                if((throwable0 instanceof DJIErrorException)) {
                    if(((DJIErrorException)throwable0).getError() == DJIError.COMMON_TIMEOUT && this.geH > 0) {
                        PlaybackUtils.LOGE(("download timeout error retry=" + this.geH));
                        return Observable.just(Boolean.valueOf(true));
                    }
                    PlaybackUtils.LOGE(("download other error=" + throwable0));
                    return Observable.error(throwable0);
                }
                return Observable.error(throwable0);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneMedia droneMedia0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, ObservableEmitter observableEmitter0) throws Exception {
    }

    static MediaFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneMedia droneMedia0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneMedia droneMedia0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, DJIError dJIError0) {
        if(dJIError0 == null) {
            Bitmap bitmap0 = BitmapFactory.decodeFile(this.mMediaFile.getPreviewImageCachePath());
            this.mPreview = new WeakReference(bitmap0);
            weakObservableEmitter0.onNext(bitmap0);
            weakObservableEmitter0.onComplete();
        }
        else {
            weakObservableEmitter0.onError(new DJIErrorException(dJIError0));
        }
        fetchCompleteCallback0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, File file0, ProgressModel progressModel0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, ProgressModel progressModel0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, ProgressModel progressModel0, WeakObservableEmitter weakObservableEmitter0, String s, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.playback.data.model.DroneMedia.1 implements DownloadListener {
            final File geK;
            final ProgressModel geL;
            final WeakObservableEmitter geM;
            final FetchCompleteCallback geN;
            final DroneMedia geO;

            com.dji.industry.pilot.playback.data.model.DroneMedia.1(File file0, ProgressModel progressModel0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
                DroneMedia.this = droneMedia0;
                this.geK = file0;
                this.geL = progressModel0;
                this.geM = weakObservableEmitter0;
                this.geN = fetchCompleteCallback0;
                super();
            }

            @Override  // dji.sdk.media.DownloadListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
                this.geL.QQOOOOOOO(v1);
                this.geL.QQOOOOOOOO(v);
                ProgressModel progressModel0 = this.geL.bAe();
                this.geM.onNext(progressModel0);
            }

            @Override  // dji.sdk.media.DownloadListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            @Override  // dji.sdk.media.DownloadListener
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdk.media.DownloadListener
            public void onStart() {
                PlaybackUtils.LOGD(("onStart " + DroneMedia.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneMedia.this).getFileName() + " path=" + this.geK.getAbsolutePath()));
                this.geL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.EXECUTING);
                ProgressModel progressModel0 = this.geL.bAe();
                this.geM.onNext(progressModel0);
            }

            @Override  // dji.sdk.media.DownloadListener
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    protected String bzU() {
    }

    protected String bzV() {
        return this.bzU() + "." + this.mMediaFile.getMediaType().getDisplayName();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean canDownload() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean canEdit() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable download(File file0) {
        return Observable.create(new -..Lambda.DroneMedia._G-vKvNOU3KvE2-koZqTcnmOXyo(this, file0)).subscribeOn(Schedulers.ekL()).retryWhen(new -..Lambda.DroneMedia.R_oqYQghTspUrT6TcWa8jnMGi9A(this));
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public CustomCameraType getCustomCameraType() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public float getDurationInSeconds() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public float getFrameRate() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getHeight() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getIndex() {
        return this.mMediaFile.getIndex();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public MediaEncodeType getMediaEncodeType() {
    }

    public MediaFetcher getMediaFetcher() {
    }

    public MediaFile getMediaFile() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getMediaTypeName() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getMimeType() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getName() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Orientation getOrientation() {
        return Orientation.find(this.mMediaFile.getVideoOrientation().value());
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable getOrigin() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getOriginName() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getOriginPath() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public PhotoPanoramaMode getPhotoPanoramaMode() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable getPreview() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getPreviewPath() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public ShootPhotoMode getShootPhotoMode() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public long getSize() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable getThumbnail() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getThumbnailPath() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public long getTimeCreated() {
        return this.mMediaFile.getTimeCreated();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getWidth() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean is4KResolution() {
        return this.mMediaFile.is4KResolution();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isDownloadSupported() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isGroupMedia() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isImage() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isLastFile() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isOriginExist() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isPreviewExist() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isThumbnailExist() {
        return this.mMediaFile.getThumbnailCachePath() != null;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isVideo() {
    }

    public static void lambda$5yEcGpQg5vVreW-YRlkxjBksR0U(DroneMedia droneMedia0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$6Q1d_ZNHwFhIvGHUAqUtOwRsUyQ(DroneMedia droneMedia0, long v) {
    }

    public static void lambda$6bQt6DKEcIXsgiK1nKEdeqq9srU(DroneMedia droneMedia0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$9BOFX4xgGkA627LezGemzGUZU94(DroneMedia droneMedia0, long v) {
    }

    public static void lambda$HbvUYtVCds39qBiA0NGx-5u3DEY(DroneMedia droneMedia0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$MvBCji95ta8HJe6t8X1TGPXZMXQ(DroneMedia droneMedia0, long v) {
    }

    public static ObservableSource lambda$R_oqYQghTspUrT6TcWa8jnMGi9A(DroneMedia droneMedia0, Observable observable0) {
        return droneMedia0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observable0);
    }

    public static void lambda$TMYkhlxH8o-yiftBwTG00bf6dqY(DroneMedia droneMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, DJIError dJIError0) {
    }

    public static void lambda$UlbgTaUhw1idDFQG7zBZUGAEL-o(DroneMedia droneMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$ViaRIdPT4r97ypSXkjnMr8RyPKc(DroneMedia droneMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$_G-vKvNOU3KvE2-koZqTcnmOXyo(DroneMedia droneMedia0, File file0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$cGf6rdHDgYzgzvhZaM9hzXMnu_k(DroneMedia droneMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, DJIError dJIError0) {
    }

    public static void lambda$g58dxcJ4OnPgdMiU2a6mmSNJ6s4(DroneMedia droneMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, File file0, ProgressModel progressModel0, DJIError dJIError0) {
    }

    public static void lambda$stUsNHLxX0-6M29php6Nt7XH_Yg(DroneMedia droneMedia0, File file0, ProgressModel progressModel0, WeakObservableEmitter weakObservableEmitter0, String s, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public void setHighQualityPreviewDownload(boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public void setIsLastFile(boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public void setOriginPath(String s) {
    }

    class com.dji.industry.pilot.playback.data.model.DroneMedia.3 {
        static final int[] cSj;

        static {
            com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj = new int[MediaType.values().length];
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.JPEG.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.RAW_DNG.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.MOV.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.MP4.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.PANORAMA.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.TIFF.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.TIFF_SEQ.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.SEQ.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.model.DroneMedia.3.cSj[MediaType.UNKNOWN.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

