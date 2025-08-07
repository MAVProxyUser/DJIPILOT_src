package dji.midware.wifi;

import android.content.Context;
import android.database.ContentObserver;
import android.net.ConnectivityManager.NetworkCallback;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest.Builder;
import android.net.NetworkRequest;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings.System;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.broadcastReceivers.DJINetWorkReceiver;
import dji.midware.data.manager.P3.DataEvent;
import it.sauronsoftware.ftp4j.SocketProvider;
import java.net.HttpURLConnection;
import java.net.Socket;
import java.net.URL;
import javax.net.SocketFactory;

public class DJIMultiNetworkMgr implements SocketProvider {
    class MobileRunnable implements Runnable {
        final DJIMultiNetworkMgr lsY;

        public MobileRunnable(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Network network0, String s, int v) {
            try {
                HttpURLConnection httpURLConnection0 = (HttpURLConnection)network0.openConnection(new URL(s.replaceFirst("^https", "http")));
                httpURLConnection0.setConnectTimeout(v);
                httpURLConnection0.setReadTimeout(v);
                httpURLConnection0.setRequestMethod("HEAD");
                int v1 = httpURLConnection0.getResponseCode();
                DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "response code : " + v1 + " time:" + 0L);
                return 200 <= v1 && v1 <= 0x18F;
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                DJIMultiNetworkMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lsY, false);
                return false;
            }
        }

        @Override
        public void run() {
        }
    }

    public class SettingsObserver extends ContentObserver {
        final DJIMultiNetworkMgr lsY;

        public SettingsObserver(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
        }

        @Override  // android.database.ContentObserver
        public void onChange(boolean z) {
        }
    }

    static class SingletonHolder {
        private static final DJIMultiNetworkMgr lsZ;

        static {
        }

        static DJIMultiNetworkMgr dKf() {
        }
    }

    private static boolean DEBUG;
    private static final String TAG;
    public static String lsG;
    private static final int lsH;
    private static final int lsI;
    private static final int lsJ;
    private static final int lsK;
    private static final int lsL;
    private Network lsM;
    private SocketFactory lsN;
    private boolean lsO;
    private ConnectivityManager lsP;
    private MobileRunnable lsQ;
    private volatile boolean lsR;
    private NetworkRequest lsS;
    private NetworkRequest.Builder lsT;
    private Network lsU;
    private boolean lsV;
    private ConnectivityManager.NetworkCallback lsW;
    private Handler lsX;
    private Context mContext;
    int mRetryTime;
    private boolean oQ;

    static {
    }

    private DJIMultiNetworkMgr() {
    }

    DJIMultiNetworkMgr(dji.midware.wifi.DJIMultiNetworkMgr.1 dJIMultiNetworkMgr$10) {
    }

    private static void S(String s, String s1) {
    }

    public void Sp(int v) {
    }

    private Network Sq(int v) {
    }

    private static void T(String s, String s1) {
    }

    static void V(String s, String s1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
        return dJIMultiNetworkMgr0.lsO;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
    }

    static Network Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
        dJIMultiNetworkMgr0.close();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0, Network network0) {
        dJIMultiNetworkMgr0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(network0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Network network0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0, Network network0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0, boolean z) {
        dJIMultiNetworkMgr0.oQ = z;
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Network network0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr dJIMultiNetworkMgr0, boolean z) {
        dJIMultiNetworkMgr0.lsR = z;
        return z;
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String access$200() {
        return "DJIMultiNetworkMgr";
    }

    private void close() {
    }

    private void dJR() {

        class dji.midware.wifi.DJIMultiNetworkMgr.2 extends ConnectivityManager.NetworkCallback {
            final DJIMultiNetworkMgr lsY;

            dji.midware.wifi.DJIMultiNetworkMgr.2(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
            }

            @Override  // android.net.ConnectivityManager$NetworkCallback
            public void onAvailable(Network network0) {
            }

            @Override  // android.net.ConnectivityManager$NetworkCallback
            public void onLost(Network network0) {
            }
        }

    }

    public static boolean dJS() {
    }

    public void dJT() {
        DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "start checkForDisable");
        if(!this.oQ) {
            DJIMultiNetworkMgr.S(DJIMultiNetworkMgr.TAG, "disabled, return");
            return;
        }
        this.lsP = (ConnectivityManager)this.mContext.getSystemService("connectivity");
        if(this.lsP == null) {
            DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "return for null cm");
            return;
        }
        if(!this.dJW() || !this.dJX()) {
            this.close();
        }
    }

    private void dJU() {
        DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "start checkForEnable");
        if(!DJIMultiNetworkMgr.dJS()) {
            return;
        }
        if(this.oQ) {
            DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "enabled, return");
            return;
        }
        if(this.lsR) {
            DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "CheckingMobileData, return");
            return;
        }
        int v = 0;
        if(Build.VERSION.SDK_INT == 23 && !Settings.System.canWrite(this.mContext)) {
            DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "No permission, return");
            return;
        }
        this.lsP = (ConnectivityManager)this.mContext.getSystemService("connectivity");
        if(this.lsP == null) {
            DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "return for null cm");
            return;
        }
        boolean z = this.dJW();
        boolean z1 = this.dJX();
        if((z) && (z1)) {
            v = 1;
        }
        DJIMultiNetworkMgr.S("DJIMultiNetworkMgr", "isMobileOk:" + z + "isWifiOk:" + z1 + " mEnable:" + this.oQ);
        if(v == 0) {
            return;
        }
        this.dKe();
        this.lsP.requestNetwork(this.lsS, this.lsW);
        this.lsV = true;
        DJIMultiNetworkMgr.log("requestNetwork");
        this.lsX.sendEmptyMessageDelayed(3, 2000L);
    }

    public Network dJV() {
    }

    private boolean dJW() {
    }

    private boolean dJX() {
        if(this.lsP != null) {
            Context context0 = this.mContext;
            if(context0 != null) {
                if(DJINetWorkReceiver.Illllllllllllllllllllll(context0, 1)) {
                    DJILog.i(DJIMultiNetworkMgr.TAG, "isWifiConnected : connect", new Object[0]);
                    return true;
                }
                DJILog.i(DJIMultiNetworkMgr.TAG, "isWifiConnected : unconnect", new Object[0]);
            }
        }
        return false;
    }

    private boolean dJY() {
    }

    private void dJZ() {
    }

    private boolean dKa() {
    }

    private boolean dKb() {
    }

    private boolean dKc() {
    }

    private boolean dKd() {
    }

    private void dKe() {
        ConnectivityManager connectivityManager0 = this.lsP;
        if(connectivityManager0 != null && (this.lsV)) {
            this.lsV = false;
            connectivityManager0.unregisterNetworkCallback(this.lsW);
            DJIMultiNetworkMgr.log("unregisterNetworkCallback");
        }
    }

    private boolean diH() {
    }

    public static final DJIMultiNetworkMgr getInstance() {
    }

    @Override  // it.sauronsoftware.ftp4j.SocketProvider
    public Socket getSocket() {
    }

    public void handleDataEvent(DataEvent dataEvent0) {
    }

    public void init(Context context0) {
    }

    public boolean isEnabled() {
    }

    private static void log(String s) {
    }

    private static void logE(String s) {
        DJILogHelper.getInstance().LOGE("DJIMultiNetworkMgr", s, "MultiNetworkLog");
    }

    class dji.midware.wifi.DJIMultiNetworkMgr.1 implements Handler.Callback {
        final DJIMultiNetworkMgr lsY;

        dji.midware.wifi.DJIMultiNetworkMgr.1(DJIMultiNetworkMgr dJIMultiNetworkMgr0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            switch(message0.what) {
                case 1: {
                    DJIMultiNetworkMgr.S(DJIMultiNetworkMgr.access$200(), "receive msg MSG_RETRY_DETECT_ENABLE");
                    if(this.lsY.dJY()) {
                        if(this.lsY.lsX.hasMessages(2)) {
                            this.lsY.lsX.removeMessages(2);
                        }
                        this.lsY.dJU();
                        return false;
                    }
                    this.lsY.lsX.sendEmptyMessageDelayed(1, 2000L);
                    DJIMultiNetworkMgr.log("send MSG_RETRY_DETECT_ENABLE");
                    return false;
                }
                case 2: {
                    DJIMultiNetworkMgr.S(DJIMultiNetworkMgr.access$200(), "receive msg MSG_RETRY_DETECT_ENABLE_TIMEOUT");
                    if(this.lsY.lsX.hasMessages(1)) {
                        this.lsY.lsX.removeMessages(1);
                        return false;
                    }
                    return false;
                }
                case 3: {
                    Network network0 = this.lsY.Sq(0);
                    if(network0 != null) {
                        this.lsY.dKe();
                        DJIMultiNetworkMgr.log("got network, start checker thread");
                        this.lsY.lsU = network0;
                        this.lsY.dJZ();
                    }
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
    }

}

