package dji.thirdparty.okhttp3;

import java.net.UnknownHostException;
import java.util.List;

public interface Dns {
    public static final Dns SYSTEM;

    static {
    }

    List lookup(String arg1) throws UnknownHostException;

    class dji.thirdparty.okhttp3.Dns.1 implements Dns {
        @Override  // dji.thirdparty.okhttp3.Dns
        public List lookup(String s) throws UnknownHostException {
        }
    }

}

