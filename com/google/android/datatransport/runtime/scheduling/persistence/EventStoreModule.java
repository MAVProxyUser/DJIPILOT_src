package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public abstract class EventStoreModule {
    static String dbName() {
    }

    abstract EventStore eventStore(SQLiteEventStore arg1);

    static int schemaVersion() {
    }

    static EventStoreConfig storeConfig() {
    }

    abstract SynchronizationGuard synchronizationGuard(SQLiteEventStore arg1);
}

