package com.dji.industry.pilot.flightbase.liveshare.videoinfo;

import android.content.Context;
import com.dji.industry.pilot.domain.model.LiveVideoInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class LiveVideoInfoPresenter implements Presenter {
    private static final String TAG;
    private Disposable csu;
    private View dCB;
    private Observable dCD;
    private Context mContext;

    public LiveVideoInfoPresenter(Context context0, View liveVideoInfoContract$View0) {
    }

    private void Kkkkkkkk(Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoInfo liveVideoInfo0) throws Exception {
    }

    private void avv() {
    }

    private void avw() {
        if(this.dCD == null) {
            this.dCD = Observable.interval(2L, TimeUnit.SECONDS);
        }
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        this.csu = this.dCD.subscribe(new -..Lambda.LiveVideoInfoPresenter.xI21oHZHl-z4WxTRqTCM5D6-3s4(this));
    }

    private void avx() {
    }

    public static void lambda$Q6oK8r-MQ-0YcXhsYecBniV5pq8(LiveVideoInfoPresenter liveVideoInfoPresenter0, LiveVideoInfo liveVideoInfo0) {
    }

    public static void lambda$xI21oHZHl-z4WxTRqTCM5D6-3s4(LiveVideoInfoPresenter liveVideoInfoPresenter0, Long long0) {
    }

    private String nl(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

