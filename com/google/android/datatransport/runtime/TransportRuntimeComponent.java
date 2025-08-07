package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import java.io.Closeable;
import java.io.IOException;

abstract class TransportRuntimeComponent implements Closeable {
    interface Builder {
        TransportRuntimeComponent build();

        Builder setApplicationContext(Context arg1);
    }

    @Override
    public void close() throws IOException {
    }

    abstract EventStore getEventStore();

    abstract TransportRuntime getTransportRuntime();
}

