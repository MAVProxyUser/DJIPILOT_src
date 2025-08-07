package com.dji.mapkit.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class NetworkStateReceiver extends BroadcastReceiver {
    public interface OnNetworkStateChangeListener {
        void lJ(boolean arg1);
    }

    private static final String TAG;
    private OnNetworkStateChangeListener gTY;

    public NetworkStateReceiver(OnNetworkStateChangeListener networkStateReceiver$OnNetworkStateChangeListener0) {
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
    }
}

