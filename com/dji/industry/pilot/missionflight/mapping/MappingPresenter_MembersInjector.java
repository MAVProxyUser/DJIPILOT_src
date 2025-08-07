package com.dji.industry.pilot.missionflight.mapping;

import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MappingPresenter_MembersInjector implements MembersInjector {
    private final Provider dzy;
    private final Provider eGl;
    private final Provider efa;

    public MappingPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
        MappingPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingPresenter0, ((MissionFlightInteractor)this.eGl.get()));
        MappingPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingPresenter0, ((CameraInteractor)this.dzy.get()));
        MappingPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingPresenter0, ((MappingSettingManager)this.efa.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0, MissionFlightInteractor missionFlightInteractor0) {
        mappingPresenter0.eFM = missionFlightInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0, MappingSettingManager mappingSettingManager0) {
    }
}

