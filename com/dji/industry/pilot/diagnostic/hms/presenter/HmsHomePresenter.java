package com.dji.industry.pilot.diagnostic.hms.presenter;

import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.Presenter;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.View;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleStatusViewObject;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;

public class HmsHomePresenter implements Presenter {
    View deu;
    AircraftRepository dev;
    KeyManagerDataRepository dew;
    UpgradeCheckStateController dex;
    UpgradeSelfRepository dey;
    private DJIKey dez;
    private CompositeDisposable mCompositeDisposable;

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract$Presenter
    public Observable ach() {
    }

    private static Boolean ak(Object object0) throws Exception {
        return (Boolean)object0;
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract$Presenter
    public HmsModuleStatusViewObject[] alk() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract$Presenter
    public Observable all() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract$Presenter
    public Observable alm() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract$Presenter
    public Observable aln() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract$Presenter
    public Observable alo() {
    }

    public static Boolean lambda$gQe4dcaAxUeGX9xn5weBnXVqsHU(Object object0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCompositeDisposable);
    }
}

