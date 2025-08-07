package com.dji.industry.pilot.playback.data.datasource;

import com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback;
import com.dji.industry.pilot.playback.data.fetcher.MediaFetcher.FetchRunnable;
import com.dji.industry.pilot.playback.data.model.WeakCompletableEmitter;

public final class -..Lambda.CameraMediaDataSource.HZrqvY3KDSoxpCICsRme5zMiDIQ implements FetchRunnable {
    private final CameraMediaDataSource f$0;
    private final WeakCompletableEmitter f$1;

    public -..Lambda.CameraMediaDataSource.HZrqvY3KDSoxpCICsRme5zMiDIQ(CameraMediaDataSource cameraMediaDataSource0, WeakCompletableEmitter weakCompletableEmitter0) {
        this.f$0 = cameraMediaDataSource0;
        this.f$1 = weakCompletableEmitter0;
    }

    @Override  // com.dji.industry.pilot.playback.data.fetcher.MediaFetcher$FetchRunnable
    public final void run(FetchCompleteCallback fetchCompleteCallback0) {
        this.f$0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.f$1, fetchCompleteCallback0);
    }
}

