package com.dji.industry.pilot.playback.data.model;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.schedulers.Schedulers;
import java.io.File;

public class LocalMedia implements Media {
    private Bitmap geV;
    private float geW;
    private File mFile;
    private String mMimeType;

    public LocalMedia(File file0) {
    }

    private void QQOO(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void QQOOO(ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean canDownload() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean canEdit() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable download(File file0) {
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
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.mFile.getAbsolutePath(), bitmapFactory$Options0);
        return bitmapFactory$Options0.outHeight;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getIndex() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public MediaEncodeType getMediaEncodeType() {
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
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable getOrigin() {
        return Observable.create(new -..Lambda.LocalMedia.ThRjn-vcNuDt8aG12uNuU7k83f4(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getOriginName() {
        return this.mFile.getName();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getOriginPath() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public PhotoPanoramaMode getPhotoPanoramaMode() {
        return Media.-CC.$default$getPhotoPanoramaMode(this);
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
        return this.mFile.getAbsolutePath();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public long getTimeCreated() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getWidth() {
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.mFile.getAbsolutePath(), bitmapFactory$Options0);
        return bitmapFactory$Options0.outWidth;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean is4KResolution() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isDownloadSupported() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isGroupMedia() {
        return false;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isImage() {
        return this.mMimeType.contains("image");
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isLastFile() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isOriginExist() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isPreviewExist() {
        return this.geV != null;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isThumbnailExist() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isVideo() {
    }

    public static void lambda$9XjoGzjHcVnIp5UesKa9lNwVyO8(LocalMedia localMedia0, ObservableEmitter observableEmitter0) {
        localMedia0.QQOO(observableEmitter0);
    }

    public static void lambda$ThRjn-vcNuDt8aG12uNuU7k83f4(LocalMedia localMedia0, ObservableEmitter observableEmitter0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public void setIsLastFile(boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public void setOriginPath(String s) {
    }
}

