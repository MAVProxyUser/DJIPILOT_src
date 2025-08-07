package dji.midware.aoabridge;

import dji.midware.data.manager.P3.DataEvent;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class ProxyEventServer {
    class EventClientInfo extends Thread {
        public InputStream in;
        public String ip;
        final ProxyEventServer jUL;
        public OutputStream out;
        public String packageName;
        public Socket socket;

        public EventClientInfo(ProxyEventServer proxyEventServer0, Socket socket0, InputStream inputStream0, OutputStream outputStream0) {
        }

        public boolean Wwwwwwwww(byte[] arr_b, int v) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EventClientInfo proxyEventServer$EventClientInfo0) {
        }

        private void djv() {
            try {
                if(this.out != null) {
                    this.out.close();
                    this.out = null;
                }
                if(this.in != null) {
                    this.in.close();
                    this.in = null;
                }
                if(this.socket != null) {
                    this.socket.close();
                    this.socket = null;
                }
                if(ProxyEventServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jUL).containsKey(this.ip)) {
                    ProxyEventServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jUL).remove(this.ip);
                    if(ProxyEventServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jUL) == this) {
                        ProxyEventServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jUL, null);
                        return;
                    }
                }
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                return;
            }
        }

        @Override
        public void run() {
        }
    }

    private DataEvent jUH;
    private ServerSocket jUI;
    private Map jUJ;
    private EventClientInfo jUK;
    private int port;

    public ProxyEventServer(int v) {
    }

    public void Illlllllllllllllllllllllll(String s, int v) {
    }

    private void Wwwwwwwwwwww(byte[] arr_b, int v) {
    }

    static EventClientInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyEventServer proxyEventServer0) {
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyEventServer proxyEventServer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyEventServer proxyEventServer0) {
    }

    static EventClientInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyEventServer proxyEventServer0, EventClientInfo proxyEventServer$EventClientInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcEvent aoaController$RcEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyEventServer proxyEventServer0) {
    }

    public void bPu() {
    }

    private void djr() {
    }

    private void djs() {
    }

    private void djt() {
    }

    private void dju() {
        String[] arr_s = new String[this.jUJ.size()];
        this.jUJ.keySet().toArray(arr_s);
        for(int v = 0; v < arr_s.length; ++v) {
            EventClientInfo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((EventClientInfo)this.jUJ.get(arr_s[v])));
        }
    }

    public void init() {
        new Thread("ProxyEvent") {
            final ProxyEventServer jUL;

            @Override
            public void run() {
            }
        }.start();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        this.djr();
    }

    public void xm(String s) {
    }

    public EventClientInfo xn(String s) {
    }

    public boolean xo(String s) {
    }
}

