package com.dji.industry.pilot.playback.ui;

import android.content.Context;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.MediaDownloader.Callback;
import com.dji.industry.pilot.playback.data.MediaDownloader;
import com.dji.industry.pilot.playback.data.model.DataSourceLocation;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.model.album.AlbumConnectionState.State;
import com.dji.industry.pilot.playback.data.model.album.AlbumConnectionState;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import dji.log.DJILog;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

public class BaseMediaControlPresenter extends BaseMediaPresenter implements MediaControlPresenter {
    private MediaControlView ggA;
    private MediaRepository ggB;
    private CameraRepository ggC;
    private MediaDownloader ggz;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    public BaseMediaControlPresenter(Context context0, MediaControlView baseMediaContract$MediaControlView0, MediaRepository mediaRepository0, CameraRepository cameraRepository0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlPresenter
    public void Ow() {
    }

    protected boolean Wwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, List list0) throws Exception {

        class com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter.1 implements Callback {
            final List cPz;
            final BaseMediaControlPresenter ggD;

            com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter.1(BaseMediaControlPresenter baseMediaControlPresenter0, List list0) {
            }

            @Override  // com.dji.industry.pilot.playback.data.MediaDownloader$Callback
            public void R(float f) {
            }

            @Override  // com.dji.industry.pilot.playback.data.MediaDownloader$Callback
            public void bzH() {
            }

            @Override  // com.dji.industry.pilot.playback.data.MediaDownloader$Callback
            public void kl(boolean z) {
            }

            @Override  // com.dji.industry.pilot.playback.data.MediaDownloader$Callback
            public void onDownloadFail(String s) {
            }

            @Override  // com.dji.industry.pilot.playback.data.MediaDownloader$Callback
            public void uT(int v) {
                BaseMediaControlPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ggD).Uuuuuuuuuuu(((long)v));
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, List list0) {
        DataSourceLocation dataSourceLocation0 = album0.bAh();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.ggB.Wwwwwwwwwwwwwwwwwwwwwwwww(dataSourceLocation0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseMediaControlPresenter.SY-Cf4a3roP6rm1M22nf76gouoA(this, album0, list0)));
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlPresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlPresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, List list0) {
    }

    static MediaControlView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMediaControlPresenter baseMediaControlPresenter0) {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Boolean boolean0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMediaControlPresenter baseMediaControlPresenter0, List list0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlPresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, Media media0) {
        if(media0 != null) {
            ArrayList arrayList0 = new ArrayList();
            arrayList0.add(media0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(album0, arrayList0);
        }
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlPresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, List list0) {
        Disposable disposable0 = Single.fE(list0).Kkkkkkkkk(new -..Lambda.BaseMediaControlPresenter.m3hxeTVy9DjDqJtH2fHaXdxuUd4(this)).Kkkkkkkkk(new -..Lambda.BaseMediaControlPresenter.j86fL2K1fCj9WjjFeTmXtMGSi88(this)).Kkkkkkk(-..Lambda.BaseMediaControlPresenter.c0F9uH-o-UoneiH4pRh074yiAmQ.INSTANCE).subscribe(new -..Lambda.BaseMediaControlPresenter.Pw50R-2QCiTHww1mFA7cb0dv4kc(this, album0), new -..Lambda.BaseMediaControlPresenter.RltLpN5dpYvFYkTHrKQwcI3Wh-E(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlbumConnectionState albumConnectionState0) {
        if(albumConnectionState0.bAt() == State.CONNECTION_BROKEN) {
            this.Ow();
        }
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(albumConnectionState0);
    }

    private void b(Throwable throwable0) throws Exception {
    }

    private void bV(List list0) {
    }

    private static List bW(List list0) throws Exception {
    }

    private SingleSource bX(List list0) throws Exception {
    }

    private SingleSource bY(List list0) throws Exception {
    }

    private void c(Throwable throwable0) throws Exception {
        DJILog.e(throwable0.getMessage(), new Object[0]);
        this.ggA.onDownloadFail(this.mContext.getResources().getString(string.playback_download_fail));
    }

    private static SingleSource cw(Boolean boolean0) throws Exception {
    }

    public static SingleSource lambda$4ZOB_65jwDzITNzcel66GpUh3VM(Boolean boolean0) {
    }

    public static void lambda$Pw50R-2QCiTHww1mFA7cb0dv4kc(BaseMediaControlPresenter baseMediaControlPresenter0, Album album0, List list0) {
    }

    public static void lambda$RltLpN5dpYvFYkTHrKQwcI3Wh-E(BaseMediaControlPresenter baseMediaControlPresenter0, Throwable throwable0) {
    }

    public static void lambda$SY-Cf4a3roP6rm1M22nf76gouoA(BaseMediaControlPresenter baseMediaControlPresenter0, Album album0, List list0) {
    }

    public static List lambda$c0F9uH-o-UoneiH4pRh074yiAmQ(List list0) {
        return BaseMediaControlPresenter.bW(list0);
    }

    public static void lambda$c8lG9QIVHDvPvUfwtv_SZ4oDLdA(BaseMediaControlPresenter baseMediaControlPresenter0, Album album0) {
    }

    public static SingleSource lambda$kabD6IzSuISaOSuDhpmldpnS-68(BaseMediaControlPresenter baseMediaControlPresenter0, List list0, Boolean boolean0) {
    }

    public static SingleSource lambda$m3hxeTVy9DjDqJtH2fHaXdxuUd4(BaseMediaControlPresenter baseMediaControlPresenter0, List list0) {
    }

    public static void lambda$vl9Ca4kBeNA1oMF5nnE42AWTX1Q(BaseMediaControlPresenter baseMediaControlPresenter0, Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStop() {
        this.mCompositeDisposable.dispose();
        super.onStop();
    }
}

