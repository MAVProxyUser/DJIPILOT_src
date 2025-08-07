package dji.internal.rtk.rtcm.DRtk.socket;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class DJISocket implements DJIServiceInterface {
    protected String TAG;
    protected InetSocketAddress address;
    private final byte[] buffer;
    protected InputStream input;
    protected String ip;
    private Thread jKd;
    protected boolean jKe;
    protected boolean jKf;
    public static final String jKg;
    private int jKh;
    private Runnable jKi;
    protected OutputStream out;
    protected int port;
    private ExecutorService sendThreadPool;
    protected Socket socket;

    public DJISocket(String s, int v) {
        this.TAG = this.getClass().getSimpleName();
        this.jKe = false;
        this.jKf = false;
        this.buffer = new byte[0x400];
        this.jKi = new Runnable() {
            final DJISocket jKk;

            @Override
            public void run() {
            }
        };
        this.ip = s;
        this.port = v;
        this.sendThreadPool = Executors.newSingleThreadExecutor();
        this.address = new InetSocketAddress(s, v);
        this.jKd = new Thread(this.jKi, "ReceiveThread");
    }

    public abstract void LOGD(String arg1);

    public abstract void LOGE(String arg1);

    public abstract void LOGI(String arg1);

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJIServiceInterface
    public void O000000(byte[] arr_b) {

        class dji.internal.rtk.rtcm.DRtk.socket.DJISocket.1 implements Runnable {
            final byte[] jKj;
            final DJISocket jKk;

            dji.internal.rtk.rtcm.DRtk.socket.DJISocket.1(DJISocket dJISocket0, byte[] arr_b) {
            }

            @Override
            public void run() {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISocket dJISocket0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISocket dJISocket0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISocket dJISocket0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISocket dJISocket0, int v) {
    }

    static Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISocket dJISocket0) {
        return dJISocket0.jKd;
    }

    protected void closeSocket() {
    }

    protected abstract void connect();

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJIServiceInterface
    public void destroy() {
    }

    protected void dfH() {
    }

    private void dfI() {
        this.jKd = new Thread(this.jKi, "ReceiveThread");
        this.jKd.setPriority(9);
        this.jKd.start();
    }

    protected abstract void dfJ();

    public abstract void dfK();

    public abstract void dfL();

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJIServiceInterface
    public boolean isConnected() {
    }

    protected abstract void parse(byte[] arg1, int arg2, int arg3);

    protected abstract void startTimers();
}

