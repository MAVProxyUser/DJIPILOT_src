package com.dji.industry.pilot.injection.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.disposables.CompositeDisposable;

public final class ActivityModule_ProvideCompositeDisposableFactory implements Factory {
    private final ActivityModule eNp;

    public ActivityModule_ProvideCompositeDisposableFactory(ActivityModule activityModule0) {
    }

    public static CompositeDisposable Kkkkkkkkkkkkkkkkkk(ActivityModule activityModule0) {
        return (CompositeDisposable)Preconditions.checkNotNull(activityModule0.aVH(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static ActivityModule_ProvideCompositeDisposableFactory Kkkkkkkkkkkkkkkkkkk(ActivityModule activityModule0) {
    }

    public CompositeDisposable aVR() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

