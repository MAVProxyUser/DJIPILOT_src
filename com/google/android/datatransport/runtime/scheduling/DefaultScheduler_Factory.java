package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import dagger.internal.Factory;
import java.util.concurrent.Executor;
import javax.inject.Provider;

public final class DefaultScheduler_Factory implements Factory {
    private final Provider backendRegistryProvider;
    private final Provider eventStoreProvider;
    private final Provider executorProvider;
    private final Provider guardProvider;
    private final Provider workSchedulerProvider;

    public DefaultScheduler_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
        this.executorProvider = provider0;
        this.backendRegistryProvider = provider1;
        this.workSchedulerProvider = provider2;
        this.eventStoreProvider = provider3;
        this.guardProvider = provider4;
    }

    public static DefaultScheduler_Factory create(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public DefaultScheduler get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    public static DefaultScheduler newInstance(Executor executor0, BackendRegistry backendRegistry0, WorkScheduler workScheduler0, EventStore eventStore0, SynchronizationGuard synchronizationGuard0) {
    }
}

