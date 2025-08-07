package com.google.firebase.analytics.connector;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;

final class zza implements EventHandler {
    static final EventHandler zza;

    static {
        zza.zza = new zza();
    }

    @Override  // com.google.firebase.events.EventHandler
    public final void handle(Event event0) {
        AnalyticsConnectorImpl.zza(event0);
    }
}

