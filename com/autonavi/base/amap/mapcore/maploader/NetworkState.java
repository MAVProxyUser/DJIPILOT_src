package com.autonavi.base.amap.mapcore.maploader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.lang.ref.WeakReference;

public class NetworkState {
    static class MyBroadcastReceiver extends BroadcastReceiver {
        WeakReference reference;

        public MyBroadcastReceiver(NetworkChangeListener networkState$NetworkChangeListener0) {
            this.reference = null;
            this.reference = new WeakReference(networkState$NetworkChangeListener0);
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
            if(this.reference != null && this.reference.get() != null) {
                ((NetworkChangeListener)this.reference.get()).networkStateChanged(context0);
            }
        }
    }

    public interface NetworkChangeListener {
        void networkStateChanged(Context arg1);
    }

    private boolean isNetReceiverRegistered;
    private NetworkChangeListener mNetworkListener;
    private MyBroadcastReceiver netChangeReceiver;

    public NetworkState() {
        this.isNetReceiverRegistered = false;
        this.netChangeReceiver = null;
    }

    public static NetworkInfo getActiveNetworkInfo(Context context0) {
        int v;
        try {
            ConnectivityManager connectivityManager0 = (ConnectivityManager)context0.getSystemService("connectivity");
            if(connectivityManager0 == null) {
                return null;
            }
            NetworkInfo networkInfo0 = connectivityManager0.getActiveNetworkInfo();
            if(networkInfo0 != null && (networkInfo0.isConnected())) {
                return networkInfo0;
            }
            NetworkInfo[] arr_networkInfo = connectivityManager0.getAllNetworkInfo();
            if(arr_networkInfo == null) {
                return null;
            }
            v = 0;
            while(true) {
            label_10:
                if(v >= arr_networkInfo.length) {
                    return networkInfo0;
                }
                if(arr_networkInfo[v] != null && (arr_networkInfo[v].isConnected())) {
                    return arr_networkInfo[v];
                }
                break;
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return null;
        }
        ++v;
        goto label_10;
    }

    public static boolean isNetworkConnected(Context context0) {
    }

    public void registerNetChangeReceiver(Context context0, boolean z) {
    }

    public void setNetworkListener(NetworkChangeListener networkState$NetworkChangeListener0) {
    }
}

