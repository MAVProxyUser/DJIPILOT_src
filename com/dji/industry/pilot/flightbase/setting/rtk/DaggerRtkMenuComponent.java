package com.dji.industry.pilot.flightbase.setting.rtk;

import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkAdvancedFragment;
import com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkCommonCoordinateFragment;
import com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkOriginalCoordinateFragment;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;

public final class DaggerRtkMenuComponent implements RtkMenuComponent {
    public static final class Builder {
        private AppComponent csZ;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.rtk.DaggerRtkMenuComponent.1 daggerRtkMenuComponent$10) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkk(AppComponent appComponent0) {
        }

        public RtkMenuComponent aLE() {
        }
    }

    private final AppComponent csZ;

    private DaggerRtkMenuComponent(AppComponent appComponent0) {
    }

    DaggerRtkMenuComponent(AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.rtk.DaggerRtkMenuComponent.1 daggerRtkMenuComponent$10) {
        this(appComponent0);
    }

    private RemoteControllerInteractor Ux() {
        return new RemoteControllerInteractor(((RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method")));
    }

    private RtkAdvancedFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkAdvancedFragment rtkAdvancedFragment0) {
    }

    private RtkCommonCoordinateFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateFragment rtkCommonCoordinateFragment0) {
    }

    private RtkOriginalCoordinateFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkOriginalCoordinateFragment rtkOriginalCoordinateFragment0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.RtkMenuComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkAdvancedFragment rtkAdvancedFragment0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.RtkMenuComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateFragment rtkCommonCoordinateFragment0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.RtkMenuComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkOriginalCoordinateFragment rtkOriginalCoordinateFragment0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkOriginalCoordinateFragment0);
    }

    public static Builder aLC() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.RtkMenuComponent
    public RtkCommonCoordinateRepository aLD() {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.DaggerRtkMenuComponent.1 {
    }

}

