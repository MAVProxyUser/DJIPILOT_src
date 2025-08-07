package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection;

final class Uploader..Lambda.5 implements CriticalSection {
    private final Uploader arg$1;
    private final TransportContext arg$2;
    private final int arg$3;

    private Uploader..Lambda.5(Uploader uploader0, TransportContext transportContext0, int v) {
        this.arg$1 = uploader0;
        this.arg$2 = transportContext0;
        this.arg$3 = v;
    }

    @Override  // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard$CriticalSection
    public Object execute() {
    }

    public static CriticalSection lambdaFactory$(Uploader uploader0, TransportContext transportContext0, int v) {
        return new Uploader..Lambda.5(uploader0, transportContext0, v);
    }
}

