package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;

public abstract class SchedulingModule {
    abstract Scheduler scheduler(DefaultScheduler arg1);

    static WorkScheduler workScheduler(Context context0, EventStore eventStore0, SchedulerConfig schedulerConfig0, Clock clock0) {
    }
}

