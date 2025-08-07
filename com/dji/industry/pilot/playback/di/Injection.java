package com.dji.industry.pilot.playback.di;

import android.content.Context;
import com.dji.industry.pilot.playback.data.AlbumManager;
import com.dji.industry.pilot.playback.data.repository.AirLinkRepository;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.data.repository.ProductRepository;
import com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticContract.Presenter;
import com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticContract.View;
import com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticPresenter;
import com.dji.industry.pilot.playback.ui.video.VideoPlayPresenter;

public class Injection {
    private static MediaRepository gfO;
    private static CameraRepository gfP;
    private static AirLinkRepository gfQ;
    private static ProductRepository gfR;
    private static AlbumManager gfS;

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View hyperAnalyticContract$View0) {
        return new HyperAnalyticPresenter(context0, hyperAnalyticContract$View0, Injection.Xxxxxxx(context0), Injection.bAL());
    }

    public static com.dji.industry.pilot.playback.ui.list.MediaListContract.Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, com.dji.industry.pilot.playback.ui.list.MediaListContract.View mediaListContract$View0) {
    }

    public static com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupContract.Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupContract.View photoGroupContract$View0) {
    }

    public static com.dji.industry.pilot.playback.ui.preview.MediaPreviewContract.Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, com.dji.industry.pilot.playback.ui.preview.MediaPreviewContract.View mediaPreviewContract$View0) {
    }

    public static com.dji.industry.pilot.playback.ui.video.VideoPlayContract.Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, com.dji.industry.pilot.playback.ui.video.VideoPlayContract.View videoPlayContract$View0) {
        return new VideoPlayPresenter(context0, videoPlayContract$View0, Injection.Xxxxxxx(context0), Injection.bAL(), Injection.bAN());
    }

    private static void Xxxxx(Context context0) {
    }

    public static AlbumManager Xxxxxx(Context context0) {
    }

    public static MediaRepository Xxxxxxx(Context context0) {
    }

    public static CameraRepository bAL() {
    }

    public static AirLinkRepository bAM() {
    }

    public static ProductRepository bAN() {
    }
}

