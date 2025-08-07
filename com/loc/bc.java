package com.loc;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public final class bc {
    private static void a(as as0, List list0) {
    }

    public static void a(bb bb0) {
    }

    public static void a(String s, byte[] arr_b, bb bb0) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        as as0;
        OutputStream outputStream0 = null;
        try {
            if(bc.a(bb0.a, s)) {
                return;
            }
            File file0 = new File(bb0.a);
            if(!file0.exists()) {
                file0.mkdirs();
            }
            as0 = as.a(file0, bb0.b * ((long)bb0.d));
        }
        catch(Throwable throwable0) {
            as0 = null;
            goto label_21;
        }
        try {
            as0.a(bb0.d);
            byte[] arr_b1 = bb0.e.b(arr_b);
            a as$a0 = as0.b(s);
            outputStream0 = as$a0.a();
            outputStream0.write(arr_b1);
            as$a0.b();
            as0.c();
            goto label_36;
        }
        catch(Throwable throwable0) {
        }
    label_21:
        if(outputStream0 != null) {
            try {
                outputStream0.close();
            }
            catch(Throwable throwable1) {
                throwable1.printStackTrace();
            }
        }
        if(as0 != null) {
            try {
                as0.close();
            }
            catch(Throwable throwable2) {
                throwable2.printStackTrace();
            }
        }
        throw throwable0;
    label_36:
        if(outputStream0 != null) {
            try {
                outputStream0.close();
            }
            catch(Throwable throwable3) {
                throwable3.printStackTrace();
            }
        }
        if(as0 != null) {
            try {
                as0.close();
            }
            catch(Throwable throwable4) {
                throwable4.printStackTrace();
            }
            return;
        }
    }

    private static boolean a(String s, String s1) {
    }

    private static byte[] a(as as0, bb bb0, List list0) {
        try {
            File file0 = as0.b();
            if(file0 != null && (file0.exists())) {
                String[] arr_s = file0.list();
                int v1 = 0;
                for(int v = 0; v < arr_s.length; ++v) {
                    String s = arr_s[v];
                    if(s.contains(".0")) {
                        String s1 = s.split("\\.")[0];
                        byte[] arr_b = bh.a(as0, s1);
                        v1 += arr_b.length;
                        list0.add(s1);
                        if(v1 > bb0.f.b()) {
                            break;
                        }
                        bb0.g.b(arr_b);
                    }
                }
                return bb0.g.a();
            }
        }
        catch(Throwable throwable0) {
            ab.b(throwable0, "leg", "gCo");
        }
        return new byte[0];
    }
}

