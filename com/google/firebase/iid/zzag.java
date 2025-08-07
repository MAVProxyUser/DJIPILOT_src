package com.google.firebase.iid;

import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.TimeUnit;

final class zzag implements Runnable {
    private final zzac zza;

    zzag(zzac zzac0) {
        this.zza = zzac0;
    }

    @Override
    public final void run() {
        zzan zzan0;
        zzac zzac0 = this.zza;
        while(true) {
            synchronized(zzac0) {
                if(zzac0.zza != 2) {
                    return;
                }
                if(zzac0.zzd.isEmpty()) {
                    zzac0.zzb();
                    return;
                }
                zzan0 = (zzan)zzac0.zzd.poll();
                zzac0.zze.put(zzan0.zza, zzan0);
                zzac0.zzf.zzc.schedule(new zzai(zzac0, zzan0), 30L, TimeUnit.SECONDS);
            }
            if(Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Sending " + zzan0);
            }
            Message message0 = Message.obtain();
            message0.what = zzan0.zzc;
            message0.arg1 = zzan0.zza;
            message0.replyTo = zzac0.zzb;
            Bundle bundle0 = new Bundle();
            bundle0.putBoolean("oneWay", zzan0.zza());
            bundle0.putString("pkg", "com.dji.industry.pilot");
            bundle0.putBundle("data", zzan0.zzd);
            message0.setData(bundle0);
            try {
                zzac0.zzc.zza(message0);
            }
            catch(RemoteException remoteException0) {
                zzac0.zza(2, remoteException0.getMessage());
            }
        }
    }
}

