package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class AppModule_ProvideFlightRecordRepositoryFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideFlightRecordRepositoryFactory(AppModule appModule0) {
    }

    public static FlightRecordRepository Wwwwwwwwwwwwwww(AppModule appModule0) {
        return (FlightRecordRepository)Preconditions.checkNotNull(appModule0.aWq(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AppModule_ProvideFlightRecordRepositoryFactory Wwwwwwwwwwwwwwww(AppModule appModule0) {
    }

    public FlightRecordRepository aPr() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

