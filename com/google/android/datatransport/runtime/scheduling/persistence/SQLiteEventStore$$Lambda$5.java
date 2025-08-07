package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

final class SQLiteEventStore..Lambda.5 implements Function {
    private final SQLiteEventStore arg$1;
    private final TransportContext arg$2;
    private final EventInternal arg$3;

    private SQLiteEventStore..Lambda.5(SQLiteEventStore sQLiteEventStore0, TransportContext transportContext0, EventInternal eventInternal0) {
    }

    @Override  // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore$Function
    public Object apply(Object object0) {
    }

    public static Function lambdaFactory$(SQLiteEventStore sQLiteEventStore0, TransportContext transportContext0, EventInternal eventInternal0) {
        return new SQLiteEventStore..Lambda.5(sQLiteEventStore0, transportContext0, eventInternal0);
    }
}

