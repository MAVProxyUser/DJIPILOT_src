package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import android.content.Context;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class RCButtonsPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dBH;
    private final Provider dzX;

    public RCButtonsPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
        this.csT = provider0;
        this.dBH = provider1;
        this.dzX = provider2;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsPresenter rCButtonsPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsPresenter rCButtonsPresenter0, Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsPresenter rCButtonsPresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
        rCButtonsPresenter0.dsQ = remoteControllerInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCButtonsPresenter rCButtonsPresenter0, Object object0) {
    }
}

