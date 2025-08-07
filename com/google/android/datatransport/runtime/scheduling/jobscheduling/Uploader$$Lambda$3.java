package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection;

final class Uploader..Lambda.3 implements CriticalSection {
    private final Uploader arg$1;
    private final BackendResponse arg$2;
    private final Iterable arg$3;
    private final TransportContext arg$4;
    private final int arg$5;

    private Uploader..Lambda.3(Uploader uploader0, BackendResponse backendResponse0, Iterable iterable0, TransportContext transportContext0, int v) {
        this.arg$1 = uploader0;
        this.arg$2 = backendResponse0;
        this.arg$3 = iterable0;
        this.arg$4 = transportContext0;
        this.arg$5 = v;
    }

    @Override  // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard$CriticalSection
    public Object execute() {
    }

    public static CriticalSection lambdaFactory$(Uploader uploader0, BackendResponse backendResponse0, Iterable iterable0, TransportContext transportContext0, int v) {
    }
}

