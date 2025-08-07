package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection;

final class Uploader..Lambda.2 implements CriticalSection {
    private final Uploader arg$1;
    private final TransportContext arg$2;

    private Uploader..Lambda.2(Uploader uploader0, TransportContext transportContext0) {
        this.arg$1 = uploader0;
        this.arg$2 = transportContext0;
    }

    @Override  // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard$CriticalSection
    public Object execute() {
    }

    public static CriticalSection lambdaFactory$(Uploader uploader0, TransportContext transportContext0) {
    }
}

