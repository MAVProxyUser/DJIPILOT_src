package dji.midware.aoabridge;

import android.util.Log;
import dji.midware.util.DJIEventBusUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ProxyServer {
    class ClientInfo extends Thread {
        public InputStream in;
        public String ip;
        final ProxyServer jUN;
        public OutputStream out;
        public String packageName;
        public Socket socket;

        public ClientInfo(Socket socket0, InputStream inputStream0, OutputStream outputStream0) {
            this.setName("ClientInfoThread");
            this.socket = socket0;
            this.in = inputStream0;
            this.out = outputStream0;
            if(socket0.getInetAddress() != null && socket0.getInetAddress().getAddress() != null && socket0.getInetAddress().getAddress().length == 4) {
                byte[] arr_b = socket0.getInetAddress().getAddress();
                this.ip = String.format(Locale.US, "%d.%d.%d.%d:%d", ((int)(arr_b[0] & 0xFF)), ((int)(arr_b[1] & 0xFF)), ((int)(arr_b[2] & 0xFF)), ((int)(arr_b[3] & 0xFF)), socket0.getPort());
            }
        }

        public void Wwwwwwwwwwww(byte[] arr_b, int v) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClientInfo proxyServer$ClientInfo0) {
        }

        private void djv() {
            Log.d("socketclose", "server close 2: " + System.currentTimeMillis());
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
                DJIEventBusUtil.getDefault().post(Status.DisConnect);
                if(ProxyServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer.this).containsKey(this.ip)) {
                    ProxyServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer.this).remove(this.ip);
                    if(ProxyServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer.this) == this) {
                        ProxyServer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer.this, null);
                    }
                }
                Log.d("AoaConnect", "server: one client disconnected : " + this.ip);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }

        @Override
        public void run() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Status extends Enum {
        public static final enum Status Connect;
        public static final enum Status DisConnect;
        private static final Status[] jUO;

        static {
        }

        private Status(String s, int v) {
            super(s, v);
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    private ServerSocket jUI;
    private Map jUJ;
    private ClientInfo jUM;
    private int port;

    public ProxyServer(int v) {
    }

    public void Illlllllllllllllllllllllll(String s, int v) {
        String s1 = String.format(Locale.US, "%s:%d", Utils.getIp(), v);
        if(this.jUJ.containsKey(s1)) {
            ((ClientInfo)this.jUJ.get(s1)).packageName = s;
        }
    }

    public void Wwwwwwwwwwww(byte[] arr_b, int v) {
        if(this.jUJ.size() == 0) {
            return;
        }
        if(this.jUM == null) {
            Iterator iterator0 = this.jUJ.keySet().iterator();
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                this.jUM = (ClientInfo)this.jUJ.get(((String)object0));
            }
        }
        ClientInfo proxyServer$ClientInfo0 = this.jUM;
        if(proxyServer$ClientInfo0 != null) {
            proxyServer$ClientInfo0.Wwwwwwwwwwww(arr_b, v);
        }
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer proxyServer0) {
    }

    static ClientInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer proxyServer0) {
    }

    static ClientInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer proxyServer0, ClientInfo proxyServer$ClientInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyServer proxyServer0) {
    }

    public void bPu() {
    }

    public int djj() {
    }

    public List djk() {
        List list0 = new ArrayList();
        for(Object object0: this.jUJ.keySet()) {
            list0.add(((String)object0));
        }
        return list0;
    }

    public String djl() {
    }

    private void djs() {
    }

    private void djt() {
    }

    private void dju() {
    }

    public void init() {

        class dji.midware.aoabridge.ProxyServer.1 extends Thread {
            final ProxyServer jUN;

            dji.midware.aoabridge.ProxyServer.1(ProxyServer proxyServer0, String s) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void xm(String s) {
    }

    public boolean xo(String s) {
    }

    public ClientInfo xp(String s) {
        if(s == null) {
            return null;
        }
        for(Object object0: this.jUJ.keySet()) {
            ClientInfo proxyServer$ClientInfo0 = (ClientInfo)this.jUJ.get(((String)object0));
            if(!s.equals(proxyServer$ClientInfo0.packageName)) {
                continue;
            }
            return proxyServer$ClientInfo0;
        }
        return null;
    }
}

