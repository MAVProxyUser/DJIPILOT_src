package dji.sdksharedlib.hardware.abstractions.flightcontroller.agps;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.log.DJILog;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Response;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;

public class OnlineAGPSDataManager {
    private static final String TAG;
    private OkHttpClient client;
    private final String hoP;
    private final String lWP;
    private final int lWQ;
    private boolean lWR;
    private final String lWS;
    private final int lWT;
    private int lWU;
    private final int lWV;
    private final int lWW;
    private static OnlineAGPSDataManager lWX;
    Handler mHandler;
    private int retryCount;

    static {
    }

    private void Bc(String s) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.3 implements FilenameFilter {
            final OnlineAGPSDataManager lWY;
            final String val$filePath;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.3(OnlineAGPSDataManager onlineAGPSDataManager0, String s) {
            }

            @Override
            public boolean accept(File file0, String s) {
            }
        }

    }

    private void Tw(int v) {
    }

    private String Tx(int v) {
        return this.dUJ() + "/" + v;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineAGPSDataManager onlineAGPSDataManager0) {
        onlineAGPSDataManager0.dUM();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineAGPSDataManager onlineAGPSDataManager0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineAGPSDataManager onlineAGPSDataManager0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineAGPSDataManager onlineAGPSDataManager0, String s, byte[] arr_b, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b, long v) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.4 implements DJIActionCallback {
            final OnlineAGPSDataManager lWY;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.4() {
                OnlineAGPSDataManager.this = onlineAGPSDataManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                DJILog.logWriteE(OnlineAGPSDataManager.access$400(), OnlineAGPSDataManager.access$400() + " success: " + object0);
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineAGPSDataManager onlineAGPSDataManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineAGPSDataManager onlineAGPSDataManager0, boolean z) {
    }

    static String access$400() {
    }

    public boolean dUE() {
    }

    private void dUF() {
        try {
            String s = this.Tx(this.dUH());
            File file0 = new File(s);
            FileInputStream fileInputStream0 = new FileInputStream(file0);
            byte[] arr_b = new byte[((int)file0.length())];
            fileInputStream0.read(arr_b);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, arr_b, this.dUG());
            this.log("send cache data");
        }
        catch(Exception unused_ex) {
            this.log("read file failure");
        }
    }

    private long dUG() {
        return (long)(7200 - (((int)(System.currentTimeMillis() / 1000L)) - this.dUH()));
    }

    private int dUH() {
    }

    private void dUI() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.2 implements Callback {
            final OnlineAGPSDataManager lWY;
            final String val$filePath;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.2(OnlineAGPSDataManager onlineAGPSDataManager0, String s) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    private String dUJ() {
    }

    private boolean dUK() {
    }

    private String dUL() {
    }

    private void dUM() {
        this.mHandler.sendEmptyMessageDelayed(201, 5000L);
    }

    public void destroy() {
    }

    public static OnlineAGPSDataManager getInstance() {
    }

    private void log(String s) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    class dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.1 extends Handler {
        final OnlineAGPSDataManager lWY;

        dji.sdksharedlib.hardware.abstractions.flightcontroller.agps.OnlineAGPSDataManager.1(OnlineAGPSDataManager onlineAGPSDataManager0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            switch(message0.what) {
                case 101: {
                    OnlineAGPSDataManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lWY, ((String)message0.obj));
                    return;
                }
                case 201: {
                    break;
                }
                default: {
                    return;
                }
            }
            if(OnlineAGPSDataManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lWY)) {
                this.lWY.dUE();
                return;
            }
            OnlineAGPSDataManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lWY, false);
            OnlineAGPSDataManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lWY, 0);
        }
    }

}

