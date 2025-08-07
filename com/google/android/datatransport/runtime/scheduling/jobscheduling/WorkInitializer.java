package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import javax.inject.Inject;

public class WorkInitializer {
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final WorkScheduler scheduler;
    private final EventStore store;

    @Inject
    WorkInitializer(Executor executor0, EventStore eventStore0, WorkScheduler workScheduler0, SynchronizationGuard synchronizationGuard0) {
        this.executor = executor0;
        this.store = eventStore0;
        this.scheduler = workScheduler0;
        this.guard = synchronizationGuard0;
    }

    public void ensureContextsScheduled() {
    }

    static Object lambda$ensureContextsScheduled$0(WorkInitializer workInitializer0) {
    }

    static void lambda$ensureContextsScheduled$1(WorkInitializer workInitializer0) {
    }
}

