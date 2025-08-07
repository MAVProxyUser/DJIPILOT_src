package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import java.util.List;

public class ConnectionTracker {
    private static final Object zzdp;
    private static volatile ConnectionTracker zzfa;
    private static boolean zzfb;
    private final List zzfc;
    private final List zzfd;
    private final List zzfe;
    private final List zzff;

    static {
        ConnectionTracker.zzdp = new Object();
        ConnectionTracker.zzfb = false;
    }

    public boolean bindService(Context context0, Intent intent0, ServiceConnection serviceConnection0, int v) {
    }

    public static ConnectionTracker getInstance() {
    }

    public void unbindService(Context context0, ServiceConnection serviceConnection0) {
    }

    public final boolean zza(Context context0, String s, Intent intent0, ServiceConnection serviceConnection0, int v) {
    }
}

