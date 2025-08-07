package dji.midware.broadcastReceivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import dji.log.DJILog;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.NetworkUtils;

public class DJINetWorkReceiver extends BroadcastReceiver {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJINetWorkStatusEvent extends Enum {
        public static final enum DJINetWorkStatusEvent CONNECT_LOSE;
        public static final enum DJINetWorkStatusEvent CONNECT_LOSE_WIFI;
        public static final enum DJINetWorkStatusEvent CONNECT_OK;
        public static final enum DJINetWorkStatusEvent CONNECT_OK_WIFI;
        public static final enum DJINetWorkStatusEvent WIFI_CHANGED;
        private static final DJINetWorkStatusEvent[] kbo;

        static {
        }

        private DJINetWorkStatusEvent(String s, int v) {
        }

        public static DJINetWorkStatusEvent valueOf(String s) {
            return (DJINetWorkStatusEvent)Enum.valueOf(DJINetWorkStatusEvent.class, s);
        }

        public static DJINetWorkStatusEvent[] values() {
            return (DJINetWorkStatusEvent[])DJINetWorkStatusEvent.kbo.clone();
        }
    }

    private static volatile boolean isConnected;
    private static boolean isOnline;
    private static long kbn;

    static {
    }

    public DJINetWorkReceiver() {
    }

    public DJINetWorkReceiver(Context context0) {
    }

    private static NetworkInfo Illllllllllllllllllll(Context context0, int v) {
        ConnectivityManager connectivityManager0 = (ConnectivityManager)context0.getSystemService("connectivity");
        if(connectivityManager0 != null) {
            Network[] arr_network = connectivityManager0.getAllNetworks();
            if(arr_network != null && arr_network.length > 0) {
                for(int v1 = 0; v1 < arr_network.length; ++v1) {
                    NetworkInfo networkInfo0 = connectivityManager0.getNetworkInfo(arr_network[v1]);
                    if(networkInfo0 != null && networkInfo0.getType() == v) {
                        return networkInfo0;
                    }
                }
            }
        }
        return null;
    }

    private static NetworkInfo Illlllllllllllllllllll(Context context0, int v) {
    }

    public static boolean Illllllllllllllllllllll(Context context0, int v) {
        NetworkInfo networkInfo0 = Build.VERSION.SDK_INT < 23 ? DJINetWorkReceiver.Illlllllllllllllllllll(context0, v) : DJINetWorkReceiver.Illllllllllllllllllll(context0, v);
        return networkInfo0 != null && (networkInfo0.isConnectedOrConnecting());
    }

    public static boolean Illlllllllllllllllllllll(Context context0, int v) {
    }

    public static boolean QQOOOOOOOO(Context context0) {
    }

    public static boolean bl(Context context0) {
    }

    private void cQ(Context context0) {
    }

    public static boolean cR(Context context0) {
    }

    public static boolean cS(Context context0) {
        NetworkInfo networkInfo0 = NetworkUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ConnectivityManager)context0.getSystemService("connectivity")));
        if(networkInfo0 != null) {
            DJILog.d("getMockNetWorkStatus", "networkInfo : " + networkInfo0.toString(), new Object[0]);
            return networkInfo0 != null && (networkInfo0.isConnected());
        }
        DJILog.d("getMockNetWorkStatus", "networkInfo null", new Object[0]);
        return false;
    }

    public static boolean cT(Context context0) {
    }

    public static boolean dmv() {
    }

    public static boolean isConnected() {
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        NetworkUtils.dJp();
        this.cQ(context0);
        if(intent0.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            DJIEventBusUtil.getDefault().post(DJINetWorkStatusEvent.WIFI_CHANGED);
        }
        if(intent0.getAction().equals("android.net.wifi.WIFI_STATE_CHANGED")) {
            int v = intent0.getIntExtra("wifi_state", 1);
            if(v == 1) {
                DJIEventBusUtil.getDefault().post(DJINetWorkStatusEvent.CONNECT_LOSE_WIFI);
                return;
            }
            if(v == 3) {
                DJIEventBusUtil.getDefault().post(DJINetWorkStatusEvent.CONNECT_OK_WIFI);
            }
        }
    }
}

