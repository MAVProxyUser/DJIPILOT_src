package com.google.android.datatransport.runtime.time;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class TimeModule_EventClockFactory implements Factory {
    private static final TimeModule_EventClockFactory INSTANCE;

    static {
    }

    public static TimeModule_EventClockFactory create() {
        return TimeModule_EventClockFactory.INSTANCE;
    }

    public static Clock eventClock() {
        return (Clock)Preconditions.checkNotNull(TimeModule.eventClock(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public Clock get() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

