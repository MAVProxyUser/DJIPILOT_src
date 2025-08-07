package com.bumptech.glide.manager;

import android.content.Context;

public class ConnectivityMonitorFactory {
    public ConnectivityMonitor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ConnectivityListener connectivityMonitor$ConnectivityListener0) {
        return context0.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 ? new DefaultConnectivityMonitor(context0, connectivityMonitor$ConnectivityListener0) : new NullConnectivityMonitor();
    }
}

