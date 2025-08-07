package com.loc;

import android.text.TextUtils;
import java.net.URLConnection;
import java.util.Map;

public final class aw {
    public interface a {
        URLConnection a();
    }

    public static int a;
    public static String b;
    private static aw c;

    static {
    }

    public static aw a() {
    }

    public static ba a(az az0, boolean z) throws j {
    }

    public static ba a(az az0, boolean z, int v) throws j {
        byte[] arr_b1;
        if(az0 == null) {
            throw new j("requeust is null");
        }
        try {
            if(az0.c() != null && !"".equals(az0.c())) {
                ay ay0 = new ay(az0.c, az0.d, (az0.e == null ? null : az0.e), z);
                String s = az0.l();
                String s1 = az0.m();
                boolean z1 = az0.o();
                Map map0 = az0.b();
                byte[] arr_b = az0.d();
                if(arr_b == null || arr_b.length == 0) {
                    String s2 = ay.a(az0.b_());
                    if(TextUtils.isEmpty(s2)) {
                        arr_b1 = arr_b;
                        return ay0.a(s, s1, z1, "", map0, arr_b1, v);
                    }
                    arr_b1 = u.a(s2);
                }
                else {
                    arr_b1 = arr_b;
                }
                return ay0.a(s, s1, z1, "", map0, arr_b1, v);
            }
            throw new j("request url is empty");
        }
        catch(j j0) {
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            throw new j("未知的错误");
        }
        throw j0;
    }

    public static byte[] a(az az0) throws j {
    }

    public static byte[] b(az az0) throws j {
    }

    public static ba c(az az0) throws j {
    }
}

