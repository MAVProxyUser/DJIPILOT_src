package com.dji.industry.pilot.diagnostic.log.presenter;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class LogLocalRecordPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider dbk;
    private final Provider diN;

    public LogLocalRecordPresenter_Factory(Provider provider0, Provider provider1, Provider provider2) {
        this.csT = provider0;
        this.dbk = provider1;
        this.diN = provider2;
    }

    public static LogLocalRecordPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public LogLocalRecordPresenter anr() {
    }

    public static LogLocalRecordPresenter ans() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.anr();
    }
}

