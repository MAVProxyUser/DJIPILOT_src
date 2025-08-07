package dji.midware.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo.State;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import com.dji.frame.interfaces.V_CallBack_ReceiveData;
import java.net.UnknownHostException;

public class WifiStateUtil {
    private static boolean lqM;

    static {
    }

    public static boolean Illlllllllllllllllll(String s, int v) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkkkkkkk(String s, boolean z) {
        int v6;
        int v5;
        long v = 0L;
        int v1 = 0;
        int v2 = 0;
        while(v2 < 3) {
            int v3 = -1;
            long v4 = System.currentTimeMillis();
            try {
                boolean z1 = ProcessUtils.Illllllllllllllllllll(s, 300);
            }
            catch(UnknownHostException unknownHostException0) {
                unknownHostException0.printStackTrace();
                goto label_17;
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                goto label_17;
            }
            if(z1) {
                v3 = 0;
            }
        label_17:
            if(v3 == 0) {
                v += System.currentTimeMillis() - v4;
                ++v1;
                ++v2;
                continue;
            }
            v1 = 0;
            break;
        }
        if(v1 == 3) {
            v5 = ((int)v) / 3;
            if(v5 < 100) {
                v5 = 0;
                v6 = 4;
            }
            else if(v5 < 0xFA) {
                v6 = 3;
            }
            else if(v5 < 500) {
                v6 = 2;
            }
            else if(v5 < 1000) {
                v6 = 1;
            }
            else {
                v6 = 0;
            }
        }
        else {
            v5 = 300;
            v6 = 0;
        }
        if(z) {
            return v6;
        }
        int v7 = (1000 - v5) / 10;
        return v7 >= 0 ? v7 : 0;
    }

    public static String QQOOOOOO(Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, V_CallBack_ReceiveData v_CallBack_ReceiveData0) {

        final class dji.midware.util.WifiStateUtil.2 implements Runnable {
            final boolean lqN;
            final V_CallBack_ReceiveData lqO;

            dji.midware.util.WifiStateUtil.2(boolean z, V_CallBack_ReceiveData v_CallBack_ReceiveData0) {
            }

            @Override
            public void run() {
                int v = WifiStateUtil.Kkkkkkkkkkkkkkkkkkkkkkkkk("192.168.1.2", this.lqN);
                this.lqO.Illllll(Integer.valueOf(v));
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, V_CallBack_ReceiveData v_CallBack_ReceiveData0) {
        new Thread(new Runnable(z, v_CallBack_ReceiveData0) {
            final boolean lqN;
            final V_CallBack_ReceiveData lqO;

            @Override
            public void run() {
                int v = WifiStateUtil.Kkkkkkkkkkkkkkkkkkkkkkkkk("192.168.1.1", this.lqN);
                this.lqO.Illllll(Integer.valueOf(v));
            }
        }).start();
    }

    public static boolean db(Context context0) {
        int v;
        ConnectivityManager connectivityManager0 = (ConnectivityManager)context0.getApplicationContext().getSystemService("connectivity");
        if(connectivityManager0 == null) {
            WifiStateUtil.lqM = false;
        }
        else {
            try {
                if(Build.VERSION.SDK_INT < 23) {
                    NetworkInfo networkInfo0 = connectivityManager0.getNetworkInfo(1);
                    WifiStateUtil.lqM = networkInfo0 == null ? false : networkInfo0.isConnected();
                    return WifiStateUtil.lqM;
                }
                Network[] arr_network = connectivityManager0.getAllNetworks();
                v = 0;
                while(true) {
                label_8:
                    if(v >= arr_network.length) {
                        return WifiStateUtil.lqM;
                    }
                    NetworkInfo networkInfo1 = connectivityManager0.getNetworkInfo(arr_network[v]);
                    if(networkInfo1.getType() == 1) {
                        WifiStateUtil.lqM = networkInfo1.getState() == NetworkInfo.State.CONNECTED;
                    }
                    break;
                }
            }
            catch(RuntimeException runtimeException0) {
                runtimeException0.printStackTrace();
                WifiStateUtil.lqM = false;
                return WifiStateUtil.lqM;
            }
            ++v;
            goto label_8;
        }
        return WifiStateUtil.lqM;
    }
}

