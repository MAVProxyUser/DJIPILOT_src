package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class AppModule_ProvideBatteryBoxVersionHelperFactory implements Factory {
    private final AppModule eNs;
    private final Provider eNt;

    public AppModule_ProvideBatteryBoxVersionHelperFactory(AppModule appModule0, Provider provider0) {
    }

    public static AppModule_ProvideBatteryBoxVersionHelperFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0) {
    }

    public static BatteryBoxVersionHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, KeyManagerDataRepository keyManagerDataRepository0) {
        return (BatteryBoxVersionHelper)Preconditions.checkNotNull(appModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(keyManagerDataRepository0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public BatteryBoxVersionHelper alb() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.alb();
    }
}

