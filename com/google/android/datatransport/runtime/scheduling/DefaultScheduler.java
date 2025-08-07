package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

public class DefaultScheduler implements Scheduler {
    private static final Logger LOGGER;
    private final BackendRegistry backendRegistry;
    private final EventStore eventStore;
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final WorkScheduler workScheduler;

    static {
        DefaultScheduler.LOGGER = Logger.getLogger(TransportRuntime.class.getName());
    }

    public DefaultScheduler(Executor executor0, BackendRegistry backendRegistry0, WorkScheduler workScheduler0, EventStore eventStore0, SynchronizationGuard synchronizationGuard0) {
    }

    static Object lambda$schedule$0(DefaultScheduler defaultScheduler0, TransportContext transportContext0, EventInternal eventInternal0) {
    }

    static void lambda$schedule$1(DefaultScheduler defaultScheduler0, TransportContext transportContext0, TransportScheduleCallback transportScheduleCallback0, EventInternal eventInternal0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.Scheduler
    public void schedule(TransportContext transportContext0, EventInternal eventInternal0, TransportScheduleCallback transportScheduleCallback0) {
    }
}

