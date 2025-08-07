package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

final class DefaultScheduler..Lambda.1 implements Runnable {
    private final DefaultScheduler arg$1;
    private final TransportContext arg$2;
    private final TransportScheduleCallback arg$3;
    private final EventInternal arg$4;

    private DefaultScheduler..Lambda.1(DefaultScheduler defaultScheduler0, TransportContext transportContext0, TransportScheduleCallback transportScheduleCallback0, EventInternal eventInternal0) {
    }

    public static Runnable lambdaFactory$(DefaultScheduler defaultScheduler0, TransportContext transportContext0, TransportScheduleCallback transportScheduleCallback0, EventInternal eventInternal0) {
    }

    @Override
    public void run() {
        DefaultScheduler.lambda$schedule$1(this.arg$1, this.arg$2, this.arg$3, this.arg$4);
    }
}

