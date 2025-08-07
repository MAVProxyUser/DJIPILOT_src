package com.mapbox.mapboxsdk.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.List;

public class ConnectivityReceiver extends BroadcastReceiver {
    private static final String TAG;
    private Context context;
    private static final String imc;
    private static final String imd;
    private static ConnectivityReceiver ime;
    private int imf;
    private Boolean img;
    private List listeners;

    private ConnectivityReceiver(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectivityListener connectivityListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectivityListener connectivityListener0) {
    }

    public void activate() {
    }

    public static ConnectivityReceiver bO(Context context0) {
    }

    private boolean cwR() {
    }

    public void deactivate() {
        --this.imf;
        if(this.imf == 0) {
            this.context.unregisterReceiver(ConnectivityReceiver.ime);
        }
    }

    public boolean isConnected() {
        Boolean boolean0 = this.img;
        return boolean0 == null ? this.cwR() : boolean0.booleanValue();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
    }

    private void ov(boolean z) {
    }

    public void setConnected(Boolean boolean0) {
    }
}

