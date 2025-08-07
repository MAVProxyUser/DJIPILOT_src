package com.dji.industry.pilot.flightbase.setting.onboard;

import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.impl.SettingDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UserInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class OnBoardConfigPresenter_Factory implements Factory {
    private final Provider csw;
    private final Provider dBA;
    private final Provider dsW;
    private final Provider eeX;
    private final Provider eeY;
    private final Provider eeZ;
    private final Provider efa;

    public OnBoardConfigPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public static OnBoardConfigPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public static OnBoardConfigPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View onBoardConfigContract$View0) {
    }

    public OnBoardConfigPresenter aIe() {
        OnBoardConfigPresenter onBoardConfigPresenter0 = OnBoardConfigPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.dsW.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((FlightControllerInteractor)this.eeX.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((RemoteControllerInteractor)this.csw.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((SettingDataRepository)this.eeY.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((UserInteractor)this.eeZ.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((FlightControllerDataRepository)this.dBA.get()));
        OnBoardConfigPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0, ((SettingDataRepository)this.efa.get()));
        return onBoardConfigPresenter0;
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

