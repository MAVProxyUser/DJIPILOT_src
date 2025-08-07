package com.google.android.datatransport.cct;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.datatransport.cct.a.zzo;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.firebase.encoders.DataEncoder;
import java.io.IOException;
import java.net.URL;

final class zzc implements TransportBackend {
    static final class zza {
        final URL zza;
        final zzo zzb;
        final String zzc;

        zza(URL uRL0, zzo zzo0, String s) {
        }

        zza zza(URL uRL0) {
        }
    }

    static final class zzb {
        final int zza;
        final URL zzb;
        final long zzc;

        zzb(int v, URL uRL0, long v1) {
        }
    }

    private final DataEncoder zza;
    private final ConnectivityManager zzb;
    final URL zzc;
    private final Clock zzd;
    private final Clock zze;
    private final int zzf;

    zzc(Context context0, Clock clock0, Clock clock1) {
    }

    @Override  // com.google.android.datatransport.runtime.backends.TransportBackend
    public EventInternal decorate(EventInternal eventInternal0) {
    }

    @Override  // com.google.android.datatransport.runtime.backends.TransportBackend
    public BackendResponse send(BackendRequest backendRequest0) {
    }

    static zza zza(zza zzc$zza0, zzb zzc$zzb0) {
        URL uRL0 = zzc$zzb0.zzb;
        if(uRL0 != null) {
            Logging.d("CctTransportBackend", "Following redirect to: %s", uRL0);
            return zzc$zza0.zza(zzc$zzb0.zzb);
        }
        return null;
    }

    private zzb zza(zza zzc$zza0) throws IOException {
    }

    static zzb zza(zzc zzc0, zza zzc$zza0) {
    }

    private static URL zza(String s) {
    }
}

