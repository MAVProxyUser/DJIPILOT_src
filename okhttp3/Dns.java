package okhttp3;

import java.net.UnknownHostException;
import java.util.List;

public interface Dns {
    public static final Dns SYSTEM;

    static {
        Dns.SYSTEM = new Dns() {
            @Override  // okhttp3.Dns
            public List lookup(String s) throws UnknownHostException {
            }
        };
    }

    List lookup(String arg1) throws UnknownHostException;
}

