package dji.midware.sockets.pub;

import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.util.save.StreamDataObserver;
import java.util.concurrent.ExecutorService;

public abstract class DJIUdtSocket implements DJIServiceInterface {
    protected String TAG;
    private byte[] buffer;
    protected String ip;
    private Thread jKd;
    protected volatile boolean jKe;
    protected String lhg;
    protected String lhh;
    protected volatile int liQ;
    protected int liR;
    private int liS;
    private StreamDataObserver liT;
    protected String port;
    private Runnable runnable;
    private ExecutorService sendThreadPool;

    static {
    }

    public DJIUdtSocket(String s, String s1, String s2, String s3) {
    }

    protected abstract void Kkkkkkkkkkkk(byte[] arg1, int arg2);

    public abstract void LOGD(String arg1);

    public abstract void LOGE(String arg1);

    static StreamDataObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUdtSocket dJIUdtSocket0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUdtSocket dJIUdtSocket0) {
    }

    static StreamDataObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUdtSocket dJIUdtSocket0, StreamDataObserver streamDataObserver0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUdtSocket dJIUdtSocket0) {
    }

    protected void closeSocket() {
    }

    protected abstract void connect();

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    protected void dfH() {
    }

    private void dfI() {
    }

    protected abstract void dfJ();

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
        return this.liQ != -1 && (this.jKe);
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {

        class dji.midware.sockets.pub.DJIUdtSocket.1 implements Runnable {
            final DJIUdtSocket liU;
            final SendPack lir;

            dji.midware.sockets.pub.DJIUdtSocket.1(SendPack sendPack0) {
                DJIUdtSocket.this = dJIUdtSocket0;
                this.lir = sendPack0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    protected abstract void startTimers();

    class dji.midware.sockets.pub.DJIUdtSocket.2 implements Runnable {
        final DJIUdtSocket liU;

        dji.midware.sockets.pub.DJIUdtSocket.2(DJIUdtSocket dJIUdtSocket0) {
        }

        @Override
        public void run() {
        }
    }

}

