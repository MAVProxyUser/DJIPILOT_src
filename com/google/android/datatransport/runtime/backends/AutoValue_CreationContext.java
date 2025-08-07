package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;

final class AutoValue_CreationContext extends CreationContext {
    private final Context applicationContext;
    private final String backendName;
    private final Clock monotonicClock;
    private final Clock wallClock;

    AutoValue_CreationContext(Context context0, Clock clock0, Clock clock1, String s) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.android.datatransport.runtime.backends.CreationContext
    public Context getApplicationContext() {
    }

    @Override  // com.google.android.datatransport.runtime.backends.CreationContext
    public String getBackendName() {
        return this.backendName;
    }

    @Override  // com.google.android.datatransport.runtime.backends.CreationContext
    public Clock getMonotonicClock() {
    }

    @Override  // com.google.android.datatransport.runtime.backends.CreationContext
    public Clock getWallClock() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

