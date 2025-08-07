package com.dji.industry.pilot.playback.ui.list;

import android.content.Context;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.model.DataSourceLocation;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.model.album.FilterSortBy;
import com.dji.industry.pilot.playback.data.model.album.FilterSortOrder;
import com.dji.industry.pilot.playback.data.model.album.FilterType;
import com.dji.industry.pilot.playback.data.repository.AirLinkRepository;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.data.repository.ProductRepository;
import com.dji.industry.pilot.playback.events.ExitPlaybackEvent;
import com.dji.industry.pilot.playback.events.RefreshAlbumEvent;
import com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import io.reactivex.CompletableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

public class MediaListPresenter extends BaseMediaControlPresenter implements Presenter {
    private MediaRepository ggB;
    private CameraRepository ggC;
    private Album ggG;
    private List gig;
    private View gis;
    private AirLinkRepository git;
    private ProductRepository giu;
    private float giv;
    private boolean giw;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    public MediaListPresenter(Context context0, View mediaListContract$View0, MediaRepository mediaRepository0, CameraRepository cameraRepository0, AirLinkRepository airLinkRepository0, ProductRepository productRepository0) {
    }

    private void Kkkk(Float float0) throws Exception {
    }

    private void Kkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Ss(Integer integer0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public Album Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, StorageLocation settingsDefinitions$StorageLocation0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, FilterSortBy filterSortBy0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, FilterSortOrder filterSortOrder0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, FilterType filterType0, CompletableEmitter completableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy filterSortBy0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterType filterType0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public void bAn() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public void bBA() {
    }

    private void bBB() {
    }

    private boolean bBC() {
        return this.giu.isPM430() ^ 1;
    }

    private void bBD() {
        if(this.ggC.bAH() > 1) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.git.bAF().subscribe(new -..Lambda.MediaListPresenter.pINpG0XwrNaPtuNOPAGypDJvpYg(this)));
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.git.bAE().subscribe(new -..Lambda.MediaListPresenter.6V5nE4Vh0midy-8-R3o4eAVtYCs(this)));
    }

    private void bBE() {
    }

    private void bBF() {
    }

    private void bBG() throws Exception {
    }

    private void bBH() throws Exception {
    }

    private void bBI() throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public void bBz() {
    }

    private void cg(List list0) throws Exception {
    }

    private void ch(List list0) throws Exception {
        PlaybackUtils.LOGD(("fetchAlbums size=" + list0.size()));
        this.gig = list0;
        this.gis.ce(list0);
        this.giw = false;
    }

    private void cy(Boolean boolean0) throws Exception {
        this.bBz();
        PlaybackUtils.LOGD("album list changed. ");
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public StorageLocation getStorageLocation(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public boolean kB(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public boolean kC(int v) {
        return this.ggC.kC(v);
    }

    private static void l(Throwable throwable0) throws Exception {
        RxBus.aWN().post(new ExitPlaybackEvent());
    }

    public static void lambda$6V5nE4Vh0midy-8-R3o4eAVtYCs(MediaListPresenter mediaListPresenter0, Float float0) {
    }

    public static void lambda$An3T0M-SoD5Rje_58vfUWHD_6Vk(Album album0, FilterSortOrder filterSortOrder0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$BG7zNf3ZUC54FnFK59qoJEbQXhg(MediaListPresenter mediaListPresenter0, Boolean boolean0) {
    }

    public static void lambda$FjWpMnQ9Z-3ElGYuGQiRNkfqC_A(Throwable throwable0) {
    }

    public static Integer lambda$Fl_JL96Mah6T8rWkYyPWfWXeyXg(DataSourceLocation dataSourceLocation0) {
    }

    public static void lambda$G41tOJYx9-bxH32wSOpN-KW3dpI(MediaListPresenter mediaListPresenter0, Album album0) {
    }

    public static void lambda$JBflnePQqWCu7ZR7SwYIXjOnJtI(MediaListPresenter mediaListPresenter0, List list0) {
    }

    public static void lambda$JeGh5QJkuvW8t2cTotbNsceg-I4(MediaListPresenter mediaListPresenter0, Integer integer0) {
    }

    public static void lambda$Jr87P8WEhSZIzNTIAyuUIpOpFGU(MediaListPresenter mediaListPresenter0, Throwable throwable0) {
    }

    public static void lambda$R0KhCEZdhvoxnFmQkF-ZVgl_uGs(MediaListPresenter mediaListPresenter0) {
        mediaListPresenter0.bBG();
    }

    public static void lambda$UkN8vX6MhzrHj6PGLeI3BxgXlEU(MediaListPresenter mediaListPresenter0) {
        mediaListPresenter0.bBH();
    }

    public static void lambda$eDWg7TTHiZAU2CY5AeC7PKays7s(MediaListPresenter mediaListPresenter0, Throwable throwable0) {
    }

    public static void lambda$jNbIyzMn5IwUX37vLmYZyfr9ocQ(MediaListPresenter mediaListPresenter0, List list0) {
    }

    public static void lambda$jZabIu0Pt2aj1-ThkmiirhBF9-s(MediaListPresenter mediaListPresenter0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$pINpG0XwrNaPtuNOPAGypDJvpYg(MediaListPresenter mediaListPresenter0, Float float0) {
    }

    public static void lambda$rMShrgJ6lbqOw5X7qHcXo7opjwM(MediaListPresenter mediaListPresenter0) {
    }

    public static void lambda$sZM40H_PRIUfu2-tZRTVPfrZjTk(Album album0, FilterType filterType0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$zYc8g27PJt-oti73bd65MLP1MBQ(Album album0, FilterSortBy filterSortBy0, CompletableEmitter completableEmitter0) {
    }

    private void m(Throwable throwable0) throws Exception {
    }

    private void n(Throwable throwable0) throws Exception {
        this.gis.kM(this.getString(string.playback_error_sd_card_unavailable));
        PlaybackUtils.LOGE(("fetchAlbums error=" + throwable0));
        this.giw = false;
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventRefreshAlbum(RefreshAlbumEvent refreshAlbumEvent0) {
        PlaybackUtils.LOGD("onEventRefreshAlbum");
        this.gis.ce(new ArrayList());
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.bAV().Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.MediaListPresenter.JBflnePQqWCu7ZR7SwYIXjOnJtI(this), -..Lambda.MediaListPresenter.FjWpMnQ9Z-3ElGYuGQiRNkfqC_A.INSTANCE));
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void uJ(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$Presenter
    public boolean vb(int v) {
    }
}

