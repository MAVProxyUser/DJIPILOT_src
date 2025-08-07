package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class TransportRuntime_Factory implements Factory {
    private final Provider eventClockProvider;
    private final Provider initializerProvider;
    private final Provider schedulerProvider;
    private final Provider uploaderProvider;
    private final Provider uptimeClockProvider;

    public TransportRuntime_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static TransportRuntime_Factory create(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public TransportRuntime get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    public static TransportRuntime newInstance(Clock clock0, Clock clock1, Scheduler scheduler0, Uploader uploader0, WorkInitializer workInitializer0) {
    }
}

