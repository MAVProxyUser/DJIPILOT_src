package com.dji.industry.pilot.playback.data.repository.impl;

import android.content.Context;
import com.dji.industry.pilot.playback.data.datasource.MediaDataSource;
import com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback;
import com.dji.industry.pilot.playback.data.fetcher.MediaFetcher;
import com.dji.industry.pilot.playback.data.model.DataSourceLocation;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.sdk.accessory.speaker.Speaker;
import dji.sdk.camera.Camera;
import dji.sdk.media.MediaManager.FileListState;
import dji.sdk.media.MediaManager.FileListStateListener;
import dji.sdk.media.order.MediaRequest;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import java.util.List;

public class MediaRepositoryImpl extends ComponentRepository implements MediaRepository {
    private MediaDataSource gfI;
    private MediaDataSource gfJ;
    private MediaDataSource gfK;
    private MediaDataSource gfL;
    private Context mContext;
    private MediaFetcher mMediaFetcher;

    public MediaRepositoryImpl(Context context0, MediaDataSource mediaDataSource0) {
    }

    private void Ll(long v) throws Exception {
    }

    private Camera Wwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    private Single Wwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MediaRepositoryImpl.kF4vnq3Q9Gye48a-N5CvBjicBbQ(this, dataSourceLocation0));
    }

    private MediaDataSource Wwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
        return this.Wwwwwwwwwwwwwwwwwwww(dataSourceLocation0).flatMapCompletable(-..Lambda.1qngQ8ErMzSQcuzg3qHS2Sn1h14.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
        return this.Wwwwwwwwwwwwwwwwwwww(dataSourceLocation0).flatMapCompletable(-..Lambda.YgB6L5cnPE8vNrEaCKhSq9DpVmo.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
        return this.Wwwwwwwwwwwwwwwwwwww(dataSourceLocation0).Kkkkkkkkk(-..Lambda.IhONf4ELZOb7342EubsHGfq1nmM.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, MediaDataSource mediaDataSource0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MediaDataSource mediaDataSource0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.playback.data.repository.impl.MediaRepositoryImpl.1 implements FileListStateListener {
            final CompletableEmitter cQv;
            final FetchCompleteCallback geN;
            final Speaker gfM;
            final MediaRepositoryImpl gfN;

            com.dji.industry.pilot.playback.data.repository.impl.MediaRepositoryImpl.1(MediaRepositoryImpl mediaRepositoryImpl0, Speaker speaker0, FetchCompleteCallback fetchCompleteCallback0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.sdk.media.MediaManager$FileListStateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListState mediaManager$FileListState0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0, MediaRequest mediaRequest0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.repository.MediaRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0, List list0) {
    }

    private StorageLocation getStorageLocation(int v) {
    }

    public static void lambda$-6F_sWu4ZBmtbl3NG_Xr_uCEvvk(MediaRepositoryImpl mediaRepositoryImpl0, CompletableEmitter completableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static SingleSource lambda$YTc_LmDjxrAQb_Za0S2ldR6kQzw(MediaRequest mediaRequest0, MediaDataSource mediaDataSource0) {
    }

    public static void lambda$hzDlx84Ug1KhRcW2kcfrN2mUSU4(MediaRepositoryImpl mediaRepositoryImpl0, long v) {
    }

    public static void lambda$kF4vnq3Q9Gye48a-N5CvBjicBbQ(MediaRepositoryImpl mediaRepositoryImpl0, DataSourceLocation dataSourceLocation0, SingleEmitter singleEmitter0) {
        mediaRepositoryImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSourceLocation0, singleEmitter0);
    }

    public static SingleSource lambda$vjAcJW8nE8NIaF4cxtq9n2Fk2pE(List list0, MediaDataSource mediaDataSource0) {
    }
}

