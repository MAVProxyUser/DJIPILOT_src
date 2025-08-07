package dji.midware.sockets.pub;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.Timer;
import java.util.TimerTask;

public abstract class SocketServer extends DJISocket {
    private Timer checkTimer;
    private ServerSocket ljh;
    private boolean lji;

    public SocketServer(String s, int v) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketServer socketServer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketServer socketServer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketServer socketServer0) {
    }

    static ServerSocket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketServer socketServer0) {
    }

    static ServerSocket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketServer socketServer0, ServerSocket serverSocket0) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketServer socketServer0, Timer timer0) {
    }

    private void checkConneted() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void closeSocket() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void connect() {
        new Thread(new Runnable() {
            final SocketServer ljj;

            @Override
            public void run() {
                try {
                    if(SocketServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljj) != null && !SocketServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljj).isClosed()) {
                        SocketServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljj).close();
                        SocketServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljj, null);
                    }
                }
                catch(IOException iOException0) {
                    this.ljj.LOGE("重连 " + iOException0.getMessage());
                }
                SocketServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ljj);
            }
        }, "socketConnect").start();
    }

    private void dGX() {
    }

    private void dGY() {
    }

    private void dGZ() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void destroy() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void dfJ() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean isOK() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    protected void startTimers() {

        class dji.midware.sockets.pub.SocketServer.2 implements Runnable {
            final SocketServer ljj;

            dji.midware.sockets.pub.SocketServer.2(SocketServer socketServer0) {
            }

            @Override
            public void run() {

                class dji.midware.sockets.pub.SocketServer.2.1 extends TimerTask {
                    final dji.midware.sockets.pub.SocketServer.2 ljk;

                    dji.midware.sockets.pub.SocketServer.2.1(dji.midware.sockets.pub.SocketServer.2 socketServer$20) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }
}

