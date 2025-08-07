package com.amap.api.services.a;

import java.io.File;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public class dj {
    private static void a(cv cv0) {
        if(cv0 != null) {
            try {
                cv0.d();
            }
            catch(Throwable throwable0) {
                cf.c(throwable0, "ofm", "dlo");
            }
            return;
        }
    }

    private static void a(cv cv0, List list0) {
    }

    public static void a(di di0) {
    }

    public static void a(String s, byte[] arr_b, di di0) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
    }

    private static boolean a(String s, String s1) {
    }

    private static byte[] a(cv cv0, di di0, List list0) {
        try {
            File file0 = cv0.b();
            if(file0 != null && (file0.exists())) {
                String[] arr_s = file0.list();
                int v1 = 0;
                for(int v = 0; v < arr_s.length; ++v) {
                    String s = arr_s[v];
                    if(s.contains(".0")) {
                        String s1 = s.split("\\.")[0];
                        byte[] arr_b = dn.a(cv0, s1, false);
                        v1 += arr_b.length;
                        list0.add(s1);
                        if(v1 > di0.f.b()) {
                            break;
                        }
                        di0.g.b(arr_b);
                    }
                }
                return di0.g.a();
            }
        }
        catch(Throwable throwable0) {
            cf.c(throwable0, "leg", "gCo");
        }
        return new byte[0];
    }
}

