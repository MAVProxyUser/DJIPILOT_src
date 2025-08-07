package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class DefaultConnectivityMonitor implements ConnectivityMonitor {
    private final BroadcastReceiver bAa;
    private final ConnectivityListener bzY;
    private boolean bzZ;
    private final Context context;
    private boolean isConnected;

    public DefaultConnectivityMonitor(Context context0, ConnectivityListener connectivityMonitor$ConnectivityListener0) {
    }

    private boolean Illllllllllllllllllllll(Context context0) {
    }

    static ConnectivityListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultConnectivityMonitor defaultConnectivityMonitor0) {
        return defaultConnectivityMonitor0.bzY;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultConnectivityMonitor defaultConnectivityMonitor0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultConnectivityMonitor defaultConnectivityMonitor0, Context context0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultConnectivityMonitor defaultConnectivityMonitor0, boolean z) {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override  // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
    }

    private void register() {
    }

    private void unregister() {
    }

    class com.bumptech.glide.manager.DefaultConnectivityMonitor.1 extends BroadcastReceiver {
        final DefaultConnectivityMonitor bAb;

        com.bumptech.glide.manager.DefaultConnectivityMonitor.1(DefaultConnectivityMonitor defaultConnectivityMonitor0) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

}

