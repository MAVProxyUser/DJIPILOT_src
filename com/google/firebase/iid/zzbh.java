package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzbh implements ServiceConnection {
    private final Context zza;
    private final Intent zzb;
    private final ScheduledExecutorService zzc;
    private final Queue zzd;
    private zzbc zze;
    private boolean zzf;

    public zzbh(Context context0, String s) {
    }

    private zzbh(Context context0, String s, ScheduledExecutorService scheduledExecutorService0) {
        this.zzd = new ArrayDeque();
        this.zzf = false;
        this.zza = context0.getApplicationContext();
        this.zzb = new Intent(s).setPackage("com.dji.industry.pilot");
        this.zzc = scheduledExecutorService0;
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        if(Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "onServiceDisconnected: " + componentName0);
        }
        this.zza();
    }

    private final void zza() {
    }

    public final Task zza(Intent intent0) {
        Task task0;
        synchronized(this) {
            if(Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "new intent queued in the bind-strategy delivery");
            }
            zzbg zzbg0 = new zzbg(intent0);
            zzbj zzbj0 = new zzbj(zzbg0);
            zzbi zzbi0 = new zzbi(this.zzc.schedule(zzbj0, 9000L, TimeUnit.MILLISECONDS));
            zzbg0.zza().addOnCompleteListener(this.zzc, zzbi0);
            this.zzd.add(zzbg0);
            this.zza();
            task0 = zzbg0.zza();
        }
        return task0;
    }

    private final void zzb() {
        while(!this.zzd.isEmpty()) {
            ((zzbg)this.zzd.poll()).zzb();
        }
    }
}

