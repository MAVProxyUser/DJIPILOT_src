package dji.internal.rtk.rtcm.DRtk.socket;

import android.os.Handler;
import dji.midware.util.BackgroundLooper;
import java.util.Timer;
import java.util.TimerTask;

public abstract class SocketTcpClient extends DJISocket {
    private Timer checkTimer;
    private Handler handler;

    public SocketTcpClient(String s, int v) {
        super(s, v);
        this.handler = new Handler(BackgroundLooper.getLooper());
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketTcpClient socketTcpClient0) {
    }

    private void checkConnected() {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    protected void connect() {

        class dji.internal.rtk.rtcm.DRtk.socket.SocketTcpClient.1 implements Runnable {
            final SocketTcpClient jKr;

            dji.internal.rtk.rtcm.DRtk.socket.SocketTcpClient.1(SocketTcpClient socketTcpClient0) {
            }

            @Override
            public void run() {
                this.jKr.onConnect();
            }
        }

    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    public void destroy() {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    protected void dfJ() {
    }

    @Override  // dji.internal.rtk.rtcm.DRtk.socket.DJISocket
    protected void startTimers() {

        class dji.internal.rtk.rtcm.DRtk.socket.SocketTcpClient.2 extends TimerTask {
            final SocketTcpClient jKr;

            dji.internal.rtk.rtcm.DRtk.socket.SocketTcpClient.2() {
                SocketTcpClient.this = socketTcpClient0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }
}

