package dji.midware.sockets.pub;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;

public abstract class SocketClient {
    protected String TAG;
    private InetSocketAddress address;
    private byte[] buffer;
    private Timer checkTimer;
    private InputStream input;
    private Thread jKd;
    private boolean jKe;
    public static String jKg;
    private Thread lgw;
    protected RcvBufferBean ljc;
    private boolean ljd;
    private Runnable lje;
    private OutputStream out;
    private Runnable runnable;
    private ExecutorService sendThreadPool;
    private Socket socket;

    static {
    }

    public SocketClient(String s, int v) {
    }

    public abstract void LOGD(String arg1);

    public abstract void LOGE(String arg1);

    public void Uuuuuuuuuuu(byte[] arr_b) {

        class dji.midware.sockets.pub.SocketClient.1 implements Runnable {
            final byte[] jKj;
            final SocketClient ljf;

            dji.midware.sockets.pub.SocketClient.1(SocketClient socketClient0, byte[] arr_b) {
            }

            @Override
            public void run() {
                if(!this.ljf.isConnected()) {
                    return;
                }
                try {
                    SocketClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljf).write(this.jKj, 0, this.jKj.length);
                    SocketClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljf).flush();
                    this.ljf.LOGD("发送成功");
                }
                catch(IOException iOException0) {
                    this.ljf.LOGE("" + iOException0.getMessage());
                    if(!SocketClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljf)) {
                        SocketClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljf);
                    }
                }
                catch(Exception exception0) {
                    exception0.printStackTrace();
                }
            }
        }

    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
        socketClient0.dfH();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static InetSocketAddress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
        return socketClient0.address;
    }

    static Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0, InputStream inputStream0) {
    }

    static OutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0) {
    }

    static OutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0, OutputStream outputStream0) {
    }

    static Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0, Socket socket0) {
        socketClient0.socket = socket0;
        return socket0;
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0, Timer timer0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketClient socketClient0, boolean z) {
    }

    private void connect() {

        class dji.midware.sockets.pub.SocketClient.2 implements Runnable {
            final SocketClient ljf;

            dji.midware.sockets.pub.SocketClient.2(SocketClient socketClient0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void dGU() {
    }

    private void dGV() {
        this.lgw = new Thread(this.lje, "ParseDemon");
        this.lgw.setPriority(10);
        this.lgw.start();
    }

    protected abstract boolean dGm();

    protected abstract void dGn();

    public void destroy() {
    }

    private void dfH() {
    }

    private void dfI() {
        this.jKd = new Thread(this.runnable, "socketClientRece");
        this.jKd.setPriority(10);
        this.jKd.start();
    }

    private void dfJ() {
    }

    public boolean isConnected() {
    }

    private boolean isOK() {
    }

    protected abstract void parse();

    private void startTimers() {

        class dji.midware.sockets.pub.SocketClient.3 implements Runnable {
            final SocketClient ljf;

            dji.midware.sockets.pub.SocketClient.3(SocketClient socketClient0) {
            }

            @Override
            public void run() {

                class dji.midware.sockets.pub.SocketClient.3.1 extends TimerTask {
                    final dji.midware.sockets.pub.SocketClient.3 ljg;

                    dji.midware.sockets.pub.SocketClient.3.1(dji.midware.sockets.pub.SocketClient.3 socketClient$30) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    class dji.midware.sockets.pub.SocketClient.4 implements Runnable {
        final SocketClient ljf;

        dji.midware.sockets.pub.SocketClient.4(SocketClient socketClient0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.midware.sockets.pub.SocketClient.5 implements Runnable {
        final SocketClient ljf;

        dji.midware.sockets.pub.SocketClient.5(SocketClient socketClient0) {
        }

        @Override
        public void run() {
        }
    }

}

