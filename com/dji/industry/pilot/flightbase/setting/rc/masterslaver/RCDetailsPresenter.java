package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import android.content.Context;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;

public class RCDetailsPresenter implements Presenter {
    private Disposable disposable;
    View enM;
    Context mContext;
    RemoteControllerInteractor mRcInteractor;

    private static void IIllllll(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState rcMasterSlaverState0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCDetailsContract$Presenter
    public Observable Zs() {
    }

    public static void lambda$HhX4uW477WiMvfO4Nz0Vg2OLYto(Throwable throwable0) {
    }

    public static void lambda$JdaOsvwkcl_qlcjLbt4MYAsg3_g(RCDetailsPresenter rCDetailsPresenter0, RcMasterSlaverState rcMasterSlaverState0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        if(this.disposable != null && !this.disposable.isDisposed()) {
            this.disposable.dispose();
        }
        this.disposable = null;
    }
}

