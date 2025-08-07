package com.amap.api.mapcore.util;

import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

public class id {
    public interface a {
        URLConnection a(Proxy arg1, URL arg2);
    }

    public static int a;
    public static String b;
    private static id c;

    static {
    }

    public static id a() {
    }

    public ik a(ii ii0, boolean z) throws gb {
    }

    public ik a(ii ii0, boolean z, int v) throws gb {
    }

    public byte[] a(ii ii0) throws gb {
    }

    public byte[] b(ii ii0) throws gb {
        try {
            ik ik0 = this.a(ii0, false);
            return ik0 == null ? null : ik0.a;
        }
        catch(gb gb0) {
            throw gb0;
        }
        catch(Throwable throwable0) {
            ha.a(throwable0, "bm", "msp");
            throw new gb("未知的错误");
        }
    }

    protected void c(ii ii0) throws gb {
    }
}

