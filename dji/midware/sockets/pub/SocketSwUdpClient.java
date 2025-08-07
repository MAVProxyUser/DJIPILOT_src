package dji.midware.sockets.pub;

import android.content.Intent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.natives.UDT;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public abstract class SocketSwUdpClient extends DJISwUdpSocket {
    private Timer checkTimer;
    private boolean isWaitingForDisconnect;
    private volatile int tryTime;

    public SocketSwUdpClient(ArrayList arrayList0) {
    }

    static void access$000(SocketSwUdpClient socketSwUdpClient0) {
    }

    private void checkConneted() {
    }

    @Override  // dji.midware.sockets.pub.DJISwUdpSocket
    protected void closeSocket() {
        UDT.SwUdpClose();
    }

    @Override  // dji.midware.sockets.pub.DJISwUdpSocket
    protected void connect() {
    }

    @Override  // dji.midware.sockets.pub.DJISwUdpSocket
    public void destroy() {
        this.stopTimer();
        super.destroy();
    }

    public void disconnect() {
        if(!this.isConnected()) {
            this.LOGD("already disconnected");
            return;
        }
        this.stopTimer();
        UDT.SwUdpStop();
        UDT.SwUdpClose();
        this.LOGD("socket closed. notifying access was released");
        ServiceManager.getContext().sendBroadcast(new Intent("dji.sdk.RELEASED"));
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    public boolean isWaitingForDisconnect() {
    }

    protected abstract void parse(int arg1, byte[] arg2, int arg3);

    public void reconnect() {
    }

    @Override  // dji.midware.sockets.pub.DJISwUdpSocket
    protected void startTimers() {

        class dji.midware.sockets.pub.SocketSwUdpClient.1 extends TimerTask {
            final SocketSwUdpClient ljl;

            dji.midware.sockets.pub.SocketSwUdpClient.1() {
                SocketSwUdpClient.this = socketSwUdpClient0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void stopTimer() {
    }
}

