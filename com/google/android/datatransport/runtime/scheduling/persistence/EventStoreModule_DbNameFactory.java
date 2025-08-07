package com.google.android.datatransport.runtime.scheduling.persistence;

import dagger.internal.Factory;

public final class EventStoreModule_DbNameFactory implements Factory {
    private static final EventStoreModule_DbNameFactory INSTANCE;

    static {
        EventStoreModule_DbNameFactory.INSTANCE = new EventStoreModule_DbNameFactory();
    }

    public static EventStoreModule_DbNameFactory create() {
        return EventStoreModule_DbNameFactory.INSTANCE;
    }

    public static String dbName() {
        return "com.google.android.datatransport.events";
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    public String get() {
    }
}

