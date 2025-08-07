package com.dji.industry.pilot.playback.ui.preview;

import android.content.Context;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class MediaPreviewPresenter extends BaseMediaControlPresenter implements Presenter {
    private MediaRepository ggB;
    private CameraRepository ggC;
    private Disposable ghM;
    private Album ghd;
    private View gjU;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    public MediaPreviewPresenter(Context context0, View mediaPreviewContract$View0, MediaRepository mediaRepository0, CameraRepository cameraRepository0) {
        super(context0, mediaPreviewContract$View0, mediaRepository0, cameraRepository0);
        this.mContext = context0;
        this.gjU = mediaPreviewContract$View0;
        this.ggB = mediaRepository0;
        this.ggC = cameraRepository0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) throws Exception {
        if(list0.size() > 0) {
            this.uJ(v);
        }
    }

    @Override  // com.dji.industry.pilot.playback.ui.preview.MediaPreviewContract$Presenter
    public boolean byF() {
    }

    public static void lambda$ylM7qktJEY_pPSdMkb1wSkypbPI(MediaPreviewPresenter mediaPreviewPresenter0, int v, List list0) {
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
}

