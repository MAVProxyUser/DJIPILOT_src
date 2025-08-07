package dji.midware.sockets.pub;

import android.os.Handler;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.util.ContextUtil;
import dji.midware.wifi.DJIMultiNetworkMgr;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;

public abstract class SocketTcpClient extends DJISocket {
    private Timer checkTimer;
    private Handler handler;

    public SocketTcpClient(String s, int v) {
    }

    public SocketTcpClient(String s, int v, String s1, int v1) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketTcpClient socketTcpClient0) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketTcpClient socketTcpClient0, Timer timer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketTcpClient socketTcpClient0) {
        socketTcpClient0.checkConneted();
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0) throws Exception {
    }

    private void checkConneted() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void connect() {
        if(!this.canDo()) {
            return;
        }
        if(DJIUSBWifiSwitchManager.getInstance().diI()) {
            return;
        }
        try {
            this.dGn();
            this.socket = DJIMultiNetworkMgr.getInstance().getSocket();
            this.socket.setKeepAlive(true);
            this.socket.setSoLinger(true, 0);
            this.socket.setReuseAddress(true);
            this.socket.setSoTimeout(5000);
            this.socket.setTcpNoDelay(true);
            this.socket.setOOBInline(true);
            this.socket.setTrafficClass(16);
            this.socket.setPerformancePreferences(1, 2, 3);
            if(this.localPort > 0) {
                if(this.lhg == null) {
                    String s = ContextUtil.dIW();
                    if(s != null) {
                        this.socket.bind(new InetSocketAddress(s, this.localPort));
                    }
                }
                else {
                    this.socket.bind(new InetSocketAddress(this.lhg, this.localPort));
                }
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.socket);
            this.socket.connect(this.address, 2000);
            if(this.out != null) {
                this.out.close();
            }
            if(this.input != null) {
                this.input.close();
            }
            this.out = this.socket.getOutputStream();
            this.input = this.socket.getInputStream();
            this.dfH();
            this.LOGD("tcp connection established ip:" + this.ip + " port:" + this.port);
        }
        catch(Exception unused_ex) {
            this.socket = null;
        }
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void dGH() {

        class dji.midware.sockets.pub.SocketTcpClient.1 implements Runnable {
            final SocketTcpClient ljm;

            dji.midware.sockets.pub.SocketTcpClient.1(SocketTcpClient socketTcpClient0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void destroy() {
        Timer timer0 = this.checkTimer;
        if(timer0 != null) {
            timer0.cancel();
            this.checkTimer = null;
        }
        super.destroy();
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void dfJ() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean isOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onDisconnect() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void startTimers() {

        class dji.midware.sockets.pub.SocketTcpClient.2 implements Runnable {
            final SocketTcpClient ljm;

            dji.midware.sockets.pub.SocketTcpClient.2(SocketTcpClient socketTcpClient0) {
            }

            @Override
            public void run() {

                class dji.midware.sockets.pub.SocketTcpClient.2.1 extends TimerTask {
                    final dji.midware.sockets.pub.SocketTcpClient.2 ljn;

                    dji.midware.sockets.pub.SocketTcpClient.2.1() {
                        dji.midware.sockets.pub.SocketTcpClient.2.this = socketTcpClient$20;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }
}

