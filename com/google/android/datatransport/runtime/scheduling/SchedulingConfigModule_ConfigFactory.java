package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SchedulingConfigModule_ConfigFactory implements Factory {
    private final Provider clockProvider;

    public SchedulingConfigModule_ConfigFactory(Provider provider0) {
    }

    public static SchedulerConfig config(Clock clock0) {
    }

    public static SchedulingConfigModule_ConfigFactory create(Provider provider0) {
    }

    public SchedulerConfig get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

