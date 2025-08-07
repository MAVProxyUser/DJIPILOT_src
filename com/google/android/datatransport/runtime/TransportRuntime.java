package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.Set;
import java.util.concurrent.Callable;

public class TransportRuntime implements TransportInternal {
    private final Clock eventClock;
    private static volatile TransportRuntimeComponent instance;
    private final Scheduler scheduler;
    private final Uploader uploader;
    private final Clock uptimeClock;

    static {
    }

    TransportRuntime(Clock clock0, Clock clock1, Scheduler scheduler0, Uploader uploader0, WorkInitializer workInitializer0) {
    }

    private EventInternal convert(SendRequest sendRequest0) {
    }

    public static TransportRuntime getInstance() {
    }

    private static Set getSupportedEncodings(Destination destination0) {
    }

    public Uploader getUploader() {
    }

    public static void initialize(Context context0) {
    }

    public TransportFactory newFactory(Destination destination0) {
    }

    public TransportFactory newFactory(String s) {
    }

    @Override  // com.google.android.datatransport.runtime.TransportInternal
    public void send(SendRequest sendRequest0, TransportScheduleCallback transportScheduleCallback0) {
    }

    static void withInstance(TransportRuntimeComponent transportRuntimeComponent0, Callable callable0) throws Throwable {
    }
}

