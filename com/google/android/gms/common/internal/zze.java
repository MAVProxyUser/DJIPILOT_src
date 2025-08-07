package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;

final class zze extends GmsClientSupervisor implements Handler.Callback {
    private final Handler mHandler;
    private final HashMap zzdu;
    private final Context zzdv;
    private final ConnectionTracker zzdw;
    private final long zzdx;
    private final long zzdy;

    zze(Context context0) {
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
    }

    @Override  // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final boolean zza(zza gmsClientSupervisor$zza0, ServiceConnection serviceConnection0, String s) {
    }

    @Override  // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final void zzb(zza gmsClientSupervisor$zza0, ServiceConnection serviceConnection0, String s) {
    }

    static Context zzc(zze zze0) {
    }

    static ConnectionTracker zzd(zze zze0) {
    }

    static long zze(zze zze0) {
    }
}

