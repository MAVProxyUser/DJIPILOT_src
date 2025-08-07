package dji.midware.aoabridge;

import android.util.Log;
import dji.midware.util.DJIEventBusUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class AppClient {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Status extends Enum {
        public static final enum Status Connected;
        public static final enum Status DisConnected;
        private static final Status[] jUv;

        static {
            Status.Connected = new Status("Connected", 0);
            Status.DisConnected = new Status("DisConnected", 1);
            Status.jUv = new Status[]{Status.Connected, Status.DisConnected};
        }

        private Status(String s, int v) {
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    private InputStream in;
    private String ip;
    private boolean isRcConnected;
    private Socket jUt;
    private OutputStream out;
    private int port;

    public AppClient(String s, int v) {
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0) {
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0, InputStream inputStream0) {
    }

    static OutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0, OutputStream outputStream0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0) {
    }

    static Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient appClient0, Socket socket0) {
    }

    public void bPu() {
        this.closeSocket();
        DJIEventBusUtil.fj(this);
    }

    private void closeSocket() {
    }

    private void djm() {
        new Thread("AppClient") {
            final AppClient jUu;

            @Override
            public void run() {
            }
        }.start();
    }

    private void djn() {
    }

    public OutputStream djo() {
        return this.out;
    }

    public InputStream getInputStream() {
        return this.in;
    }

    public void init() {

        class dji.midware.aoabridge.AppClient.1 extends Thread {
            final AppClient jUu;

            dji.midware.aoabridge.AppClient.1(String s) {
                AppClient.this = appClient0;
                super(s);
            }

            @Override
            public void run() {
                try {
                    Log.d("AoaConnect", "client start");
                    AppClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient.this, new Socket(AppClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient.this), AppClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient.this)));
                    Log.d("AoaConnect", "client connected");
                    AppClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient.this, AppClient.this.jUt.getInputStream());
                    AppClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient.this, AppClient.this.jUt.getOutputStream());
                    DJIEventBusUtil.getDefault().post(Status.Connected);
                    AoaController.dje().Wwwwwwwwwwwwwwwww(false, AppClient.this.jUt.getLocalPort());
                }
                catch(Exception exception0) {
                    exception0.printStackTrace();
                    AppClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppClient.this);
                }
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(RcEvent aoaController$RcEvent0) {
        if(aoaController$RcEvent0 == RcEvent.Connected) {
            this.isRcConnected = true;
            return;
        }
        this.isRcConnected = false;
    }
}

