package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.data.repository.impl.SettingDataRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class ActivityModule_ProvideSettingDataRepositoryFactory implements Factory {
    private final ActivityModule eNp;

    public ActivityModule_ProvideSettingDataRepositoryFactory(ActivityModule activityModule0) {
    }

    public static SettingDataRepository Kkkkkk(ActivityModule activityModule0) {
        return (SettingDataRepository)Preconditions.checkNotNull(activityModule0.aVI(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static ActivityModule_ProvideSettingDataRepositoryFactory Kkkkkkk(ActivityModule activityModule0) {
    }

    public SettingDataRepository aVX() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

