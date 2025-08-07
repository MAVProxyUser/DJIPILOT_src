package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SQLiteEventStore_Factory implements Factory {
    private final Provider clockProvider;
    private final Provider configProvider;
    private final Provider schemaManagerProvider;
    private final Provider wallClockProvider;

    public SQLiteEventStore_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static SQLiteEventStore_Factory create(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public SQLiteEventStore get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    public static SQLiteEventStore newInstance(Clock clock0, Clock clock1, Object object0, Object object1) {
    }
}

