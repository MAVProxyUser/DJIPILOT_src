package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.concurrent.Executor;

public class Uploader {
    private static final String LOG_TAG;
    private final BackendRegistry backendRegistry;
    private final Clock clock;
    private final Context context;
    private final EventStore eventStore;
    private final Executor executor;
    private final SynchronizationGuard guard;
    private final WorkScheduler workScheduler;

    public Uploader(Context context0, BackendRegistry backendRegistry0, EventStore eventStore0, WorkScheduler workScheduler0, Executor executor0, SynchronizationGuard synchronizationGuard0, Clock clock0) {
    }

    boolean isNetworkAvailable() {
    }

    static Iterable lambda$logAndUpdateState$2(Uploader uploader0, TransportContext transportContext0) {
    }

    static Object lambda$logAndUpdateState$3(Uploader uploader0, BackendResponse backendResponse0, Iterable iterable0, TransportContext transportContext0, int v) {
    }

    static Object lambda$upload$0(Uploader uploader0, TransportContext transportContext0, int v) {
    }

    static void lambda$upload$1(Uploader uploader0, TransportContext transportContext0, int v, Runnable runnable0) {
        try {
            try {
                uploader0.eventStore.getClass();
                CriticalSection synchronizationGuard$CriticalSection0 = Uploader..Lambda.4.lambdaFactory$(uploader0.eventStore);
                uploader0.guard.runCriticalSection(synchronizationGuard$CriticalSection0);
                if(uploader0.isNetworkAvailable()) {
                    uploader0.logAndUpdateState(transportContext0, v);
                }
                else {
                    CriticalSection synchronizationGuard$CriticalSection1 = Uploader..Lambda.5.lambdaFactory$(uploader0, transportContext0, v);
                    uploader0.guard.runCriticalSection(synchronizationGuard$CriticalSection1);
                }
            }
            catch(SynchronizationException unused_ex) {
                uploader0.workScheduler.schedule(transportContext0, v + 1);
                goto label_15;
            label_12:
                runnable0.run();
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_12;
        }
    label_15:
        runnable0.run();
    }

    void logAndUpdateState(TransportContext transportContext0, int v) {
    }

    public void upload(TransportContext transportContext0, int v, Runnable runnable0) {
    }
}

