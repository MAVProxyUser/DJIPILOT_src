package com.dji.industry.pilot.playback.data.model.album;

import com.dji.industry.pilot.playback.data.model.DataSourceLocation;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.data.repository.ProductRepository;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.sdk.media.MediaManager.FileListState;
import dji.sdk.media.order.MediaRequest;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import java.util.List;

public class DroneAlbum extends Album {
    public static class Builder {
        private StorageLocation gcg;
        private CameraRepository ged;
        private MediaRepository gee;
        private ProductRepository gef;
        private DataSourceLocation ger;
        private String mName;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraRepository cameraRepository0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRepository mediaRepository0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductRepository productRepository0) {
        }

        public DroneAlbum bAD() {
        }

        public Builder kJ(String s) {
        }
    }

    private StorageLocation gcg;
    private CameraRepository ged;
    private ProductRepository gef;
    private static final int gfy;
    private static final int gfz;

    public DroneAlbum(CameraRepository cameraRepository0, MediaRepository mediaRepository0, ProductRepository productRepository0, DataSourceLocation dataSourceLocation0, StorageLocation settingsDefinitions$StorageLocation0) {
    }

    private void Kkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
        if(this.ged.kC(this.ger.value())) {
            completableEmitter0.onComplete();
            return;
        }
        completableEmitter0.onError(new Throwable("Camera " + this.ger.value() + " connection is broken."));
    }

    private void Kkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
    }

    private AlbumConnectionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1, Boolean boolean2) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListState mediaManager$FileListState0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0, FileListState mediaManager$FileListState0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0, FileListState mediaManager$FileListState0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy filterSortBy0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterType filterType0) {
        if(this.gee.Wwwwwwwwwwwwwwwwwwwwww(this.ger)) {
            this.gfo = filterType0;
            if(this.gfl != null) {
                this.gfl.clear();
            }
            this.gel.clear();
            return;
        }
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(filterType0);
    }

    private MediaRequest bAA() {
        dji.sdk.media.order.MediaRequest.Builder mediaRequest$Builder0 = dji.sdk.media.order.MediaRequest.Builder.dPm();
        mediaRequest$Builder0.SV(this.bAB());
        mediaRequest$Builder0.SW(200);
        mediaRequest$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterType.getMediaFilter(this.bAk()));
        mediaRequest$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gcg);
        mediaRequest$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy.getMediaOrderType(this.bAl()));
        if(this.bAl() == FilterSortBy.SIZE) {
            mediaRequest$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder.getMediaSizeOrder(this.bAm()));
        }
        else {
            mediaRequest$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder.getMediaTimeOrder(this.bAm()));
        }
        PlaybackUtils.LOGE(("getFileListByCount Request:" + mediaRequest$Builder0.toString()));
        return mediaRequest$Builder0.dPn();
    }

    private int bAB() {
    }

    private Completable bAC() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public int bAi() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public int bAj() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public Completable bAq() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public Completable bAr() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public Observable bAs() {
    }

    private Completable bAw() {
    }

    private Single bAx() {
        return Single.fE(this.gcg).Kkkkkkkkk(new -..Lambda.DroneAlbum.OVKU88VNWK18o0T9OH1JPsylhHI(this)).Kkkkkkk(new -..Lambda.DroneAlbum.G509YoMIrGZoVl23GxGYJXG45yc(this));
    }

    private Completable bAy() {
    }

    public Completable bAz() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.album.Album
    public Completable bP(List list0) {
        return this.bAC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gee.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ger, list0)).flatMapCompletable(new -..Lambda.DroneAlbum.zgtZBW06yRH9Tv9eTvkl0b0HhC0(this, list0));
    }

    private CompletableSource bQ(List list0) throws Exception {
    }

    private CompletableSource bR(List list0) throws Exception {
    }

    private CompletableSource bS(List list0) throws Exception {
    }

    private CompletableSource cv(Boolean boolean0) throws Exception {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 != null && this.getClass() == object0.getClass() ? this.gcg == ((DroneAlbum)object0).gcg && this.ger == ((DroneAlbum)object0).ger && this.mName != null && (this.mName.equals(((DroneAlbum)object0).mName)) : false;
    }

    public StorageLocation getStorageLocation() {
    }

    @Override
    public int hashCode() {
    }

    public static CompletableSource lambda$2DQNDWRDYqb46bvPwAHK3v_R9Hw(DroneAlbum droneAlbum0, List list0) {
        return droneAlbum0.bQ(list0);
    }

    public static CompletableSource lambda$AywlCM--Ukhx_tirxVMEs2CkJVQ(DroneAlbum droneAlbum0, Boolean boolean0) {
    }

    public static CompletableSource lambda$EU_M-DoCU4x0NKUrj7Gz-JSseW4(DroneAlbum droneAlbum0, List list0) {
    }

    public static Boolean lambda$G509YoMIrGZoVl23GxGYJXG45yc(DroneAlbum droneAlbum0, FileListState mediaManager$FileListState0) {
    }

    public static AlbumConnectionState lambda$LHZOjdJrKWAa35IsyHJ4T4WGz3c(DroneAlbum droneAlbum0, Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public static CompletableSource lambda$NBpN_mkWO7uI5lxBAUegKSBR-Ss(DroneAlbum droneAlbum0, DataSourceLocation dataSourceLocation0, FileListState mediaManager$FileListState0) {
    }

    public static SingleSource lambda$OVKU88VNWK18o0T9OH1JPsylhHI(DroneAlbum droneAlbum0, StorageLocation settingsDefinitions$StorageLocation0) {
        return droneAlbum0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$StorageLocation0);
    }

    public static void lambda$cVfeaEFkoIZuM3Y-YZlWsxCaWyo(DroneAlbum droneAlbum0, CompletableEmitter completableEmitter0) {
        droneAlbum0.Kkkkkkkkkkkk(completableEmitter0);
    }

    public static CompletableSource lambda$gZTnmrfHwAlgruHTSl0-CVneMKk(DroneAlbum droneAlbum0, Throwable throwable0) {
    }

    public static CompletableSource lambda$gv9lvP7bzJUVNFXEX9oVFgYIiCc(DroneAlbum droneAlbum0, List list0) {
    }

    public static CompletableSource lambda$iHkyD6yAhRFPXFHyK4zIGtODNKg(DroneAlbum droneAlbum0, DataSourceLocation dataSourceLocation0, FileListState mediaManager$FileListState0) {
    }

    public static void lambda$xVlWJBH35UmHaNVEbpxroiyJp6s(DroneAlbum droneAlbum0, CompletableEmitter completableEmitter0) {
    }

    public static CompletableSource lambda$zgtZBW06yRH9Tv9eTvkl0b0HhC0(DroneAlbum droneAlbum0, List list0, List list1) {
    }

    @Override
    public String toString() {
    }

    private CompletableSource tooYoung(Throwable throwable0) throws Exception {
    }
}

