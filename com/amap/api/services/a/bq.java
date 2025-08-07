package com.amap.api.services.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build.VERSION;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

public class bq {
    static String a;
    private static final String[] b;
    private static final String[] c;

    static {
    }

    public static bp a() throws bf {
    }

    public static String a(long v) {
    }

    public static String a(long v, String s) {
        try {
            return new SimpleDateFormat(s, Locale.CHINA).format(new Date(v));
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    public static String a(Context context0) {
        String s;
        if(Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT < 28) {
            try {
                ApplicationInfo applicationInfo0 = context0.getApplicationInfo();
                Field field0 = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
                field0.setAccessible(true);
                s = (String)field0.get(applicationInfo0);
            }
            catch(Throwable throwable0) {
                cc.a(throwable0, "ut", "gct");
                s = "";
            }
        }
        else {
            s = "";
        }
        if(Build.VERSION.SDK_INT >= 28) {
            String[] arr_s = Build.SUPPORTED_ABIS;
            if(arr_s != null && arr_s.length >= 1) {
                s = arr_s[0];
            }
            if(!TextUtils.isEmpty(s) && (Arrays.asList(bq.b).contains(s))) {
                String s1 = context0.getApplicationInfo().nativeLibraryDir;
                if(!TextUtils.isEmpty(s1) && (Arrays.asList(bq.c).contains(s1.substring(s1.lastIndexOf("/") + 1)))) {
                    String[] arr_s1 = Build.SUPPORTED_32_BIT_ABIS;
                    if(arr_s1 != null && arr_s1.length >= 1) {
                        s = arr_s1[0];
                    }
                }
            }
        }
        return TextUtils.isEmpty(s) ? "arm64-v8a" : s;
    }

    public static String a(Throwable throwable0) {
        String s;
        PrintWriter printWriter0;
        StringWriter stringWriter0;
        try {
            stringWriter0 = new StringWriter();
        }
        catch(Throwable throwable1) {
            stringWriter0 = null;
            printWriter0 = null;
            goto label_21;
        }
        try {
            printWriter0 = new PrintWriter(stringWriter0);
        }
        catch(Throwable throwable1) {
            printWriter0 = null;
            goto label_21;
        }
        try {
            throwable0.printStackTrace(printWriter0);
            for(Throwable throwable2 = throwable0.getCause(); throwable2 != null; throwable2 = throwable2.getCause()) {
                throwable2.printStackTrace(printWriter0);
            }
            s = stringWriter0.toString();
            goto label_54;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_21:
            throwable1.printStackTrace();
        }
        catch(Throwable throwable3) {
            if(stringWriter0 != null) {
                try {
                    stringWriter0.close();
                }
                catch(Throwable throwable4) {
                    throwable4.printStackTrace();
                }
            }
            if(printWriter0 != null) {
                try {
                    printWriter0.close();
                }
                catch(Throwable throwable5) {
                    throwable5.printStackTrace();
                }
            }
            throw throwable3;
        }
        if(stringWriter0 != null) {
            try {
                stringWriter0.close();
            }
            catch(Throwable throwable6) {
                throwable6.printStackTrace();
            }
        }
        if(printWriter0 != null) {
            try {
                printWriter0.close();
            }
            catch(Throwable throwable7) {
                throwable7.printStackTrace();
            }
            return null;
        }
        return null;
        try {
        label_54:
            stringWriter0.close();
        }
        catch(Throwable throwable8) {
            throwable8.printStackTrace();
        }
        try {
            printWriter0.close();
        }
        catch(Throwable throwable9) {
            throwable9.printStackTrace();
        }
        return s;
    }

    public static String a(Map map0) {
    }

    public static String a(byte[] arr_b) {
    }

    public static Method a(Class class0, String s, Class[] arr_class) {
    }

    public static void a(Context context0, String s, String s1, JSONObject jSONObject0) {
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, byte b, byte[] arr_b) {
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, String s) {
    }

    public static boolean a(Context context0, String s) {
    }

    public static boolean a(JSONObject jSONObject0, String s) {
    }

    public static byte[] a(int v, int v1) {
    }

    public static byte[] a(String s) {
    }

    public static bp b() throws bf {
    }

    public static String b(String s) {
    }

    public static byte[] b(byte[] arr_b) {
    }

    // String Decryptor: 10 succeeded, 0 failed
    public static String c(String s) {
    }

    public static byte[] c() {
    }

    public static byte[] c(byte[] arr_b) {
    }

    static PublicKey d() throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException {
        PublicKey publicKey0;
        ByteArrayInputStream byteArrayInputStream0;
        try {
            byteArrayInputStream0 = new ByteArrayInputStream(bl.b("MIICnjCCAgegAwIBAgIJAJ0Pdzos7ZfYMA0GCSqGSIb3DQEBBQUAMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjAeFw0xMzA4MTUwNzU2NTVaFw0yMzA4MTMwNzU2NTVaMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjCBnzANBgkqhkiG9w0BAQEFAAOBjQAwgYkCgYEA8eWAyHbFPoFPfdx5AD+D4nYFq4dbJ1p7SIKt19Oz1oivF/6H43v5Fo7s50pD1UF8+Qu4JoUQxlAgOt8OCyQ8DYdkaeB74XKb1wxkIYg/foUwN1CMHPZ9O9ehgna6K4EJXZxR7Y7XVZnbjHZIVn3VpPU/Rdr2v37LjTw+qrABJxMCAwEAAaNQME4wHQYDVR0OBBYEFOM/MLGP8xpVFuVd+3qZkw7uBvOTMB8GA1UdIwQYMBaAFOM/MLGP8xpVFuVd+3qZkw7uBvOTMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADgYEA4LY3g8aAD8JkxAOqUXDDyLuCCGOc2pTIhn0TwMNaVdH4hZlpTeC/wuRD5LJ0z3j+IQ0vLvuQA5uDjVyEOlBrvVIGwSem/1XGUo13DfzgAJ5k1161S5l+sFUo5TxpHOXr8Z5nqJMjieXmhnE/I99GFyHpQmw4cC6rhYUhdhtg+Zk="));
        }
        catch(Throwable throwable0) {
            byteArrayInputStream0 = null;
            goto label_13;
        }
        try {
            CertificateFactory certificateFactory0 = CertificateFactory.getInstance("X.509");
            KeyFactory keyFactory0 = KeyFactory.getInstance("RSA");
            Certificate certificate0 = certificateFactory0.generateCertificate(byteArrayInputStream0);
            if(certificate0 == null || keyFactory0 == null) {
                goto label_38;
            }
            publicKey0 = keyFactory0.generatePublic(new X509EncodedKeySpec(certificate0.getPublicKey().getEncoded()));
            goto label_32;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_13:
            throwable0.printStackTrace();
        }
        catch(Throwable throwable1) {
            if(byteArrayInputStream0 != null) {
                try {
                    byteArrayInputStream0.close();
                }
                catch(Throwable throwable2) {
                    throwable2.printStackTrace();
                }
            }
            throw throwable1;
        }
        if(byteArrayInputStream0 != null) {
            try {
                byteArrayInputStream0.close();
            }
            catch(Throwable throwable3) {
                throwable3.printStackTrace();
            }
            return null;
        }
        return null;
        try {
        label_32:
            byteArrayInputStream0.close();
        }
        catch(Throwable throwable4) {
            throwable4.printStackTrace();
        }
        return publicKey0;
        try {
        label_38:
            byteArrayInputStream0.close();
        }
        catch(Throwable throwable5) {
            throwable5.printStackTrace();
        }
        return null;
    }

    public static byte[] d(String s) {
        if(s.length() % 2 != 0) {
            s = "0" + s;
        }
        byte[] arr_b = new byte[s.length() / 2];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_b[v] = (byte)Integer.parseInt(s.substring(v * 2, v * 2 + 2), 16);
        }
        return arr_b;
    }

    public static byte[] d(byte[] arr_b) {
    }

    static String e(byte[] arr_b) {
    }

    static void e(String s) {
    }

    static String f(byte[] arr_b) {
    }

    private static void f(String s) {
    }

    public static String g(byte[] arr_b) {
    }

    private static byte[] h(byte[] arr_b) throws IOException, Throwable {
    }
}

