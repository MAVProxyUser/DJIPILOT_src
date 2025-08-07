package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection;

final class DefaultScheduler..Lambda.2 implements CriticalSection {
    private final DefaultScheduler arg$1;
    private final TransportContext arg$2;
    private final EventInternal arg$3;

    private DefaultScheduler..Lambda.2(DefaultScheduler defaultScheduler0, TransportContext transportContext0, EventInternal eventInternal0) {
    }

    @Override  // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard$CriticalSection
    public Object execute() {
    }

    public static CriticalSection lambdaFactory$(DefaultScheduler defaultScheduler0, TransportContext transportContext0, EventInternal eventInternal0) {
    }
}

