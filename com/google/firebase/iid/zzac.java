package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.firebase_messaging.zze;
import java.util.ArrayDeque;
import java.util.Queue;

final class zzac implements ServiceConnection {
    int zza;
    final Messenger zzb;
    zzal zzc;
    final Queue zzd;
    final SparseArray zze;
    final zzab zzf;

    private zzac(zzab zzab0) {
        this.zzf = zzab0;
        super();
        this.zza = 0;
        this.zzb = new Messenger(new zze(Looper.getMainLooper(), new zzaf(this)));
        this.zzd = new ArrayDeque();
        this.zze = new SparseArray();
    }

    zzac(zzab zzab0, zzad zzad0) {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
    }

    final void zza() {
    }

    final void zza(int v) {
    }

    final void zza(int v, String s) {
    }

    final boolean zza(Message message0) {
    }

    final boolean zza(zzan zzan0) {
    }

    final void zzb() {
        synchronized(this) {
            if(this.zza == 2 && (this.zzd.isEmpty()) && this.zze.size() == 0) {
                if(Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.zza = 3;
                ConnectionTracker.getInstance().unbindService(zzab.zza(this.zzf), this);
            }
        }
    }

    final void zzc() {
    }
}

