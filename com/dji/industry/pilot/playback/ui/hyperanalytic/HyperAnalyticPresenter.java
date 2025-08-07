package com.dji.industry.pilot.playback.ui.hyperanalytic;

import android.content.Context;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class HyperAnalyticPresenter extends BaseMediaControlPresenter implements Presenter {
    private View ghL;
    private Disposable ghM;
    private Album ghd;

    public HyperAnalyticPresenter(Context context0, View hyperAnalyticContract$View0, MediaRepository mediaRepository0, CameraRepository cameraRepository0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) throws Exception {
    }

    public static void lambda$8E0HguIyePllYvU-vdVIRCd-TA8(HyperAnalyticPresenter hyperAnalyticPresenter0, int v, List list0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStart() {
        super.onStart();
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaControlPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaPresenter, com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void uJ(int v) {
        super.uJ(v);
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghM);
        if(this.ggF.bzB().size() == 0) {
            this.ghM = this.bAV().Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HyperAnalyticPresenter.8E0HguIyePllYvU-vdVIRCd-TA8(this, v));
            return;
        }
        if(v >= 0 && v < this.ggF.bzB().size()) {
            this.ghd = (Album)this.ggF.bzB().get(v);
            this.ghL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghd);
            return;
        }
        PlaybackUtils.LOGD(("PhotoGroupPresenter index " + v + " out of album list range"));
    }
}

