package com.dji.industry.pilot.flightbase.setting.flyc;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlycMenuFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;
    private final Provider dtI;

    public FlycMenuFragment_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlycMenuFragment)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0, FlyZoneRepository flyZoneRepository0) {
        flycMenuFragment0.dtk = flyZoneRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0, Presenter flycMenuContract$Presenter0) {
        flycMenuFragment0.dTn = flycMenuContract$Presenter0;
    }
}

