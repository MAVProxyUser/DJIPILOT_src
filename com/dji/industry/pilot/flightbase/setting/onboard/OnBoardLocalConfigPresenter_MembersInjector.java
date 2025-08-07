package com.dji.industry.pilot.flightbase.setting.onboard;

import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.data.repository.impl.SettingDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UserInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class OnBoardLocalConfigPresenter_MembersInjector implements MembersInjector {
    private final Provider dBA;
    private final Provider eeX;
    private final Provider eeY;
    private final Provider eeZ;
    private final Provider efe;

    public OnBoardLocalConfigPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, FlightControllerDataRepository flightControllerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, RemoteControllerDataRepository remoteControllerDataRepository0) {
        onBoardLocalConfigPresenter0.efd = remoteControllerDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, SettingDataRepository settingDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, FlightControllerInteractor flightControllerInteractor0) {
        onBoardLocalConfigPresenter0.eeT = flightControllerInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, UserInteractor userInteractor0) {
    }
}

