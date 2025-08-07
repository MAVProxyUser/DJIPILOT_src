package com.amap.api.mapcore.util;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONObject;

public class io {
    private static void a(hy hy0) {
    }

    private static void a(hy hy0, List list0) {
    }

    public static void a(in in0) {
        hy hy1;
        hy hy0 = null;
        try {
            if(in0.f.c()) {
                in0.f.a(true);
                hy1 = hy.a(new File(in0.a), 1, 1, in0.b);
                goto label_8;
            }
            goto label_48;
        }
        catch(Throwable throwable0) {
            hy1 = null;
            goto label_23;
        }
        try {
        label_8:
            ArrayList arrayList0 = new ArrayList();
            byte[] arr_b = io.a(hy1, in0, arrayList0);
            if(arr_b == null || arr_b.length == 0) {
                goto label_40;
            }
            hc hc0 = new hc(arr_b, in0.c);
            JSONObject jSONObject0 = new JSONObject(new String(id.a().b(hc0)));
            if((jSONObject0.has("code")) && jSONObject0.getInt("code") == 1) {
                if(in0.f != null && arr_b != null) {
                    in0.f.a(arr_b.length);
                }
                if(in0.f.b() < 0x7FFFFFFF) {
                    io.a(hy1, arrayList0);
                }
                else {
                    io.a(hy1);
                }
            }
            else {
                hy0 = hy1;
            }
            goto label_48;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_23:
            hd.c(throwable0, "leg", "uts");
            goto label_34;
        }
        catch(Throwable throwable1) {
        }
        if(hy1 != null) {
            try {
                hy1.close();
                throw throwable1;
            }
            catch(Throwable throwable2) {
            }
            throwable2.printStackTrace();
        }
        throw throwable1;
    label_34:
        if(hy1 != null) {
            try {
                hy1.close();
            }
            catch(Throwable throwable3) {
                throwable3.printStackTrace();
            }
            return;
        label_40:
            if(hy1 != null) {
                try {
                    hy1.close();
                    return;
                }
                catch(Throwable throwable4) {
                }
                throwable4.printStackTrace();
                return;
            }
            return;
        label_48:
            if(hy0 != null) {
                try {
                    hy0.close();
                    return;
                }
                catch(Throwable throwable3) {
                }
                throwable3.printStackTrace();
                return;
            }
        }
    }

    public static void a(String s, byte[] arr_b, in in0) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        hy hy0;
        OutputStream outputStream0 = null;
        try {
            if(io.a(in0.a, s)) {
                return;
            }
            File file0 = new File(in0.a);
            if(!file0.exists()) {
                file0.mkdirs();
            }
            hy0 = hy.a(file0, 1, 1, in0.b * ((long)in0.d));
        }
        catch(Throwable throwable0) {
            hy0 = null;
            goto label_21;
        }
        try {
            hy0.a(in0.d);
            byte[] arr_b1 = in0.e.b(arr_b);
            a hy$a0 = hy0.b(s);
            outputStream0 = hy$a0.a(0);
            outputStream0.write(arr_b1);
            hy$a0.a();
            hy0.e();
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
        if(hy0 != null) {
            try {
                hy0.close();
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
        if(hy0 != null) {
            try {
                hy0.close();
            }
            catch(Throwable throwable4) {
                throwable4.printStackTrace();
            }
            return;
        }
    }

    private static boolean a(String s, String s1) {
    }

    private static byte[] a(hy hy0, in in0, List list0) {
        try {
            File file0 = hy0.c();
            if(file0 != null && (file0.exists())) {
                String[] arr_s = file0.list();
                int v1 = 0;
                for(int v = 0; v < arr_s.length; ++v) {
                    String s = arr_s[v];
                    if(s.contains(".0")) {
                        String s1 = s.split("\\.")[0];
                        byte[] arr_b = iu.a(hy0, s1, false);
                        v1 += arr_b.length;
                        list0.add(s1);
                        if(v1 > in0.f.b()) {
                            break;
                        }
                        in0.g.b(arr_b);
                    }
                }
                return in0.g.a();
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "leg", "gCo");
        }
        return new byte[0];
    }
}

