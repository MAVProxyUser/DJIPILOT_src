package dji.midware.sockets.pub;

import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.natives.UDT;
import dji.midware.sockets.P3.P3CRemoteService;
import dji.midware.util.ContextUtil;
import java.util.Timer;
import java.util.TimerTask;

public abstract class SocketUdtClient extends DJIUdtSocket {
    private Timer checkTimer;

    public SocketUdtClient(String s, String s1) {
    }

    public SocketUdtClient(String s, String s1, String s2, String s3) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketUdtClient socketUdtClient0) {
    }

    private void checkConneted() {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    protected void connect() {
        if(!P3CRemoteService.getInstance().isOK()) {
            return;
        }
        if(DJIUSBWifiSwitchManager.getInstance().diI()) {
            return;
        }
        int v = -1;
        if(this.liQ == -1) {
            this.liQ = UDT.socket();
        }
        try {
            if(this.lhh == null) {
                v = UDT.connect(this.liQ, this.ip, this.port);
            }
            else if(this.lhg == null) {
                String s = ContextUtil.dIW();
                if(s != null) {
                    v = UDT.connectWithLocal(this.liQ, this.ip, this.port, s, this.lhh);
                }
            }
            else {
                v = UDT.connectWithLocal(this.liQ, this.ip, this.port, this.lhg, this.lhh);
            }
            if(v < 0) {
                this.closeSocket();
                return;
            }
            this.jKe = true;
            this.onConnect();
            this.dfH();
            this.LOGE("udt 连接建立 ip:" + this.ip + "port:" + this.port);
        }
        catch(Exception unused_ex) {
        }
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public void destroy() {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    protected void dfJ() {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public boolean isOK() {
        return this.isConnected();
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    protected void startTimers() {

        class dji.midware.sockets.pub.SocketUdtClient.1 extends TimerTask {
            final SocketUdtClient ljo;

            dji.midware.sockets.pub.SocketUdtClient.1(SocketUdtClient socketUdtClient0) {
            }

            @Override
            public void run() {
                SocketUdtClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljo);
            }
        }

    }
}

