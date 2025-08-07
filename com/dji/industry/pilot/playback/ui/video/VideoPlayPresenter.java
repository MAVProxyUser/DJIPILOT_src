package com.dji.industry.pilot.playback.ui.video;

import android.content.Context;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.data.repository.ProductRepository;
import com.dji.industry.pilot.playback.ui.BaseMediaPresenter;
import com.dji.industry.pilot.playback.ui.video.model.VideoPlayer;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class VideoPlayPresenter extends BaseMediaPresenter implements Presenter {
    private static final String TAG;
    private MediaRepository ggB;
    private CameraRepository ggC;
    private Disposable ghM;
    private int ghb;
    private Album ghd;
    private ProductRepository giu;
    private View gks;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    static {
    }

    public VideoPlayPresenter(Context context0, View videoPlayContract$View0, MediaRepository mediaRepository0, CameraRepository cameraRepository0, ProductRepository productRepository0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) throws Exception {
        if(list0.size() > 0) {
            this.uJ(v);
        }
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.VideoPlayContract$Presenter
    public VideoPlayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, Media media0) {
    }

    private void bCf() throws Exception {
    }

    public static void lambda$26r9BD4H45UyLALOKgLkS3M_IrI(VideoPlayPresenter videoPlayPresenter0, int v, List list0) {
    }

    public static void lambda$72b04PyM6D11OXVEtPdHinb4Gd0(Throwable throwable0) {
    }

    public static void lambda$uP8WNWnzrvdMUFHCcnFqQ0q0SoA(VideoPlayPresenter videoPlayPresenter0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStop() {
    }

    private static void r(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void uJ(int v) {
    }

    public VideoStreamSource vB(int v) {
    }
}

