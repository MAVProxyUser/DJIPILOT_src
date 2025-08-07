package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import android.content.Context;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class RCButtonsPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider dBH;
    private final Provider dzX;

    public RCButtonsPresenter_Factory(Provider provider0, Provider provider1, Provider provider2) {
        this.csT = provider0;
        this.dBH = provider1;
        this.dzX = provider2;
    }

    public static RCButtonsPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public RCButtonsPresenter aKg() {
        RCButtonsPresenter rCButtonsPresenter0 = RCButtonsPresenter_Factory.aKh();
        RCButtonsPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCButtonsPresenter0, this.csT.get());
        RCButtonsPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCButtonsPresenter0, ((Context)this.dBH.get()));
        RCButtonsPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCButtonsPresenter0, ((RemoteControllerInteractor)this.dzX.get()));
        return rCButtonsPresenter0;
    }

    public static RCButtonsPresenter aKh() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

