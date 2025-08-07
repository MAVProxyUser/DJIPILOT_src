package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import java.util.concurrent.Executor;
import javax.inject.Provider;

public final class Uploader_Factory implements Factory {
    private final Provider backendRegistryProvider;
    private final Provider clockProvider;
    private final Provider contextProvider;
    private final Provider eventStoreProvider;
    private final Provider executorProvider;
    private final Provider guardProvider;
    private final Provider workSchedulerProvider;

    public Uploader_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public static Uploader_Factory create(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public Uploader get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.get();
    }

    public static Uploader newInstance(Context context0, BackendRegistry backendRegistry0, EventStore eventStore0, WorkScheduler workScheduler0, Executor executor0, SynchronizationGuard synchronizationGuard0, Clock clock0) {
    }
}

