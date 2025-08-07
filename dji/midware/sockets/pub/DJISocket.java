package dji.midware.sockets.pub;

import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.ExecutorService;

public abstract class DJISocket implements DJIServiceInterface {
    protected static final Object LOCK;
    protected String TAG;
    protected InetSocketAddress address;
    protected byte[] buffer;
    protected InputStream input;
    protected String ip;
    protected volatile boolean isConnected;
    private Thread jKd;
    protected boolean jKe;
    boolean jKf;
    protected String lhg;
    private static final int lik;
    private static final int lil;
    private static final int lim;
    protected static final int lin;
    protected int lio;
    protected int lip;
    public volatile long liq;
    protected int localPort;
    protected OutputStream out;
    protected int port;
    private Runnable runnable;
    private ExecutorService sendThreadPool;
    protected Socket socket;

    static {
    }

    public DJISocket(String s, int v, String s1, int v1) {
    }

    public abstract void LOGD(String arg1);

    public abstract void LOGE(String arg1);

    protected boolean canDo() {
    }

    protected void closeSocket() {
    }

    protected abstract void connect();

    protected void dGH() {
    }

    protected void dGl() {
    }

    protected abstract boolean dGm();

    protected abstract void dGn();

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
        this.LOGE("djisocket destroy");
        ExecutorService executorService0 = this.sendThreadPool;
        if(executorService0 != null) {
            executorService0.shutdown();
            this.sendThreadPool = null;
        }
        this.closeSocket();
    }

    protected void dfH() {
        Thread thread0 = this.jKd;
        if(thread0 == null) {
            this.dfI();
            return;
        }
        if(!thread0.isAlive() && (this.isConnected())) {
            this.LOGD("receiveThread restart");
            this.jKd.interrupt();
            this.jKd = null;
            this.dfI();
        }
    }

    private void dfI() {
    }

    protected abstract void dfJ();

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    protected boolean isInnerOrDebug() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
    }

    protected abstract void parse(byte[] arg1, int arg2, int arg3);

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {

        class dji.midware.sockets.pub.DJISocket.1 implements Runnable {
            final SendPack lir;
            final DJISocket lis;

            dji.midware.sockets.pub.DJISocket.1(DJISocket dJISocket0, SendPack sendPack0) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected abstract void startTimers();

    class dji.midware.sockets.pub.DJISocket.2 implements Runnable {
        final DJISocket lis;

        dji.midware.sockets.pub.DJISocket.2(DJISocket dJISocket0) {
        }

        @Override
        public void run() {
        }
    }

}

