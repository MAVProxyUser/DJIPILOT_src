package com.loc;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.net.InetSocketAddress;
import java.net.Proxy.Type;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;
import java.util.Locale;

public final class s {
    private static String a() {
    }

    public static Proxy a(Context context0) {
    }

    private static Proxy a(Context context0, URI uRI0) {
        if(s.c(context0)) {
            try {
                List list0 = ProxySelector.getDefault().select(uRI0);
                if(list0 == null || (list0.isEmpty())) {
                    return null;
                }
                Proxy proxy0 = (Proxy)list0.get(0);
                if(proxy0 == null) {
                    return null;
                }
                return proxy0.type() == Proxy.Type.DIRECT ? null : proxy0;
            }
            catch(Throwable throwable0) {
                ab.b(throwable0, "pu", "gpsc");
                return null;
            }
            return null;
        }
        return null;
    }

    private static int b() {
    }

    private static Proxy b(Context context0) {
        int v7;
        Throwable throwable3;
        int v6;
        int v5;
        String s7;
        String s4;
        int v3;
        int v2;
        String s3;
        int v1;
        String s2;
        String s;
        Cursor cursor0;
        if(s.c(context0)) {
            Uri uri0 = Uri.parse("content://telephony/carriers/preferapn");
            ContentResolver contentResolver0 = context0.getContentResolver();
            int v = 0;
            try {
                cursor0 = contentResolver0.query(uri0, null, null, null, null);
            }
            catch(SecurityException securityException0) {
                cursor0 = null;
                v1 = -1;
                goto label_49;
            }
            catch(Throwable throwable0) {
                s = null;
                cursor0 = null;
                v3 = -1;
                goto label_95;
            }
            if(cursor0 == null) {
            label_127:
                s = null;
                v3 = -1;
            }
            else {
                try {
                    if(!cursor0.moveToFirst()) {
                        goto label_127;
                    }
                    String s1 = cursor0.getString(cursor0.getColumnIndex("apn"));
                    if(s1 != null) {
                        s1 = s1.toLowerCase(Locale.US);
                    }
                    if(s1 == null || !s1.contains("ctwap")) {
                        goto label_31;
                    }
                    s2 = s.a();
                    v1 = s.b();
                }
                catch(SecurityException securityException0) {
                    v1 = -1;
                    goto label_49;
                }
                catch(Throwable throwable0) {
                    s = null;
                    v3 = -1;
                    goto label_95;
                }
                try {
                    if(TextUtils.isEmpty(s2)) {
                        goto label_26;
                    }
                    else {
                        goto label_22;
                    }
                    v3 = v1 == -1 ? 80 : v1;
                    s = v2 == 0 ? "10.0.0.200" : s3;
                    goto label_129;
                }
                catch(SecurityException securityException0) {
                    goto label_49;
                }
                catch(Throwable throwable0) {
                    goto label_92;
                }
            label_22:
                if(s2.equals("null")) {
                label_26:
                    s3 = null;
                    v2 = 0;
                }
                else {
                    s3 = s2;
                    v2 = 1;
                }
                v3 = v1 == -1 ? 80 : v1;
                s = v2 == 0 ? "10.0.0.200" : s3;
                goto label_129;
            label_31:
                if(s1 == null) {
                    goto label_127;
                }
                try {
                    if(!s1.contains("wap")) {
                        goto label_127;
                    }
                    s4 = s.a();
                    v1 = s.b();
                    goto label_45;
                }
                catch(SecurityException securityException0) {
                    v1 = -1;
                    goto label_49;
                }
                catch(Throwable throwable0) {
                    s = null;
                }
                v3 = -1;
                goto label_95;
                try {
                label_45:
                    if(TextUtils.isEmpty(s4)) {
                        goto label_119;
                    }
                    else {
                        goto label_115;
                    }
                    s = v7 == 0 ? "10.0.0.172" : s3;
                    v3 = v1 == -1 ? 80 : v1;
                    goto label_129;
                }
                catch(SecurityException securityException0) {
                }
                catch(Throwable throwable0) {
                    goto label_92;
                }
                try {
                label_49:
                    ab.b(securityException0, "pu", "ghp");
                    String s5 = n.t(context0);
                    if(s5 == null) {
                        goto label_82;
                    }
                    else {
                        String s6 = s5.toLowerCase(Locale.US);
                        s7 = s.a();
                        int v4 = s.b();
                        if(s6.indexOf("ctwap") != -1) {
                            if(!TextUtils.isEmpty(s7) && !s7.equals("null")) {
                                v5 = 1;
                            }
                            else {
                                s7 = null;
                                v5 = 0;
                            }
                            if(v5 == 0) {
                                s7 = "10.0.0.200";
                            }
                            if(v4 == -1) {
                                s = s7;
                                v3 = 80;
                            }
                            else {
                                s = s7;
                                v3 = v4;
                            }
                        }
                        else if(s6.indexOf("wap") == -1) {
                            s = null;
                            v3 = v4;
                        }
                        else {
                            if(!TextUtils.isEmpty(s7) && !s7.equals("null")) {
                                v6 = 1;
                            }
                            else {
                                s7 = null;
                                v6 = 0;
                            }
                            if(v6 == 0) {
                                s7 = "10.0.0.172";
                            }
                            s = s7;
                            v3 = 80;
                        }
                    }
                    goto label_84;
                }
                catch(Throwable throwable1) {
                    goto label_99;
                }
                s = s7;
                v3 = 80;
                goto label_84;
            label_82:
                v3 = v1;
                s = null;
            label_84:
                if(cursor0 != null) {
                    try {
                        cursor0.close();
                        goto label_137;
                    }
                    catch(Throwable throwable2) {
                    }
                    throwable3 = throwable2;
                    goto label_134;
                label_92:
                    s = null;
                    v3 = v1;
                    try {
                    label_95:
                        ab.b(throwable0, "pu", "gPx1");
                        throwable0.printStackTrace();
                    }
                    catch(Throwable throwable1) {
                    label_99:
                        if(cursor0 != null) {
                            try {
                                cursor0.close();
                            }
                            catch(Throwable throwable4) {
                                ab.b(throwable4, "pu", "gPx2");
                            }
                        }
                        throw throwable1;
                    }
                    if(cursor0 != null) {
                        try {
                            cursor0.close();
                            goto label_137;
                        }
                        catch(Throwable throwable5) {
                        }
                        throwable3 = throwable5;
                        goto label_134;
                    label_115:
                        if(s4.equals("null")) {
                        label_119:
                            s3 = null;
                            v7 = 0;
                        }
                        else {
                            s3 = s4;
                            v7 = 1;
                        }
                        s = v7 == 0 ? "10.0.0.172" : s3;
                        v3 = v1 == -1 ? 80 : v1;
                        goto label_129;
                    }
                }
                goto label_137;
            }
        label_129:
            if(cursor0 != null) {
                try {
                    cursor0.close();
                    goto label_137;
                }
                catch(Throwable throwable6) {
                    throwable3 = throwable6;
                }
            label_134:
                ab.b(throwable3, "pu", "gPx2");
            }
        label_137:
            if(s != null) {
                try {
                    if(s.length() > 0 && v3 != -1) {
                        v = 1;
                    }
                    return v != 0 ? new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(s, v3)) : null;
                }
                catch(Throwable throwable7) {
                    y.a(throwable7, "pu", "gp2");
                    throwable7.printStackTrace();
                    return null;
                }
            }
            return v != 0 ? new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(s, v3)) : null;
        }
        return null;
    }

    private static boolean c(Context context0) {
    }
}

