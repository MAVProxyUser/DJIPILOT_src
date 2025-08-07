package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobScheduler;
import android.content.Context;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

public class JobInfoScheduler implements WorkScheduler {
    static final String ATTEMPT_NUMBER;
    static final String BACKEND_NAME;
    static final String EVENT_PRIORITY;
    static final String EXTRAS;
    private static final String LOG_TAG;
    private final SchedulerConfig config;
    private final Context context;
    private final EventStore eventStore;

    public JobInfoScheduler(Context context0, EventStore eventStore0, SchedulerConfig schedulerConfig0) {
    }

    int getJobId(TransportContext transportContext0) {
        Adler32 adler320 = new Adler32();
        adler320.update("com.dji.industry.pilot".getBytes(Charset.forName("UTF-8")));
        adler320.update(transportContext0.getBackendName().getBytes(Charset.forName("UTF-8")));
        adler320.update(ByteBuffer.allocate(4).putInt(PriorityMapping.toInt(transportContext0.getPriority())).array());
        if(transportContext0.getExtras() != null) {
            adler320.update(transportContext0.getExtras());
        }
        return (int)adler320.getValue();
    }

    private boolean isJobServiceOn(JobScheduler jobScheduler0, int v, int v1) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    public void schedule(TransportContext transportContext0, int v) {
    }
}

