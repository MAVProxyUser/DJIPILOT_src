package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SchedulingModule_WorkSchedulerFactory implements Factory {
    private final Provider clockProvider;
    private final Provider configProvider;
    private final Provider contextProvider;
    private final Provider eventStoreProvider;

    public SchedulingModule_WorkSchedulerFactory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        this.contextProvider = provider0;
        this.eventStoreProvider = provider1;
        this.configProvider = provider2;
        this.clockProvider = provider3;
    }

    public static SchedulingModule_WorkSchedulerFactory create(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public WorkScheduler get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    public static WorkScheduler workScheduler(Context context0, EventStore eventStore0, SchedulerConfig schedulerConfig0, Clock clock0) {
    }
}

