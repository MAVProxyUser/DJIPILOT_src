package com.loc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.os.Build.VERSION;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.zip.CRC32;

public final class el {
    protected String A;
    protected String B;
    protected ArrayList C;
    protected String D;
    protected String E;
    protected ArrayList F;
    protected String G;
    protected String H;
    protected byte[] I;
    protected static String J;
    protected String K;
    protected static String L;
    protected String M;
    protected String N;
    private byte[] O;
    private int P;
    public String a;
    protected short b;
    protected String c;
    protected String d;
    protected String e;
    protected String f;
    protected String g;
    public String h;
    public String i;
    protected String j;
    protected String k;
    protected String l;
    protected String m;
    protected String n;
    protected String o;
    protected String p;
    protected String q;
    protected String r;
    protected String s;
    protected String t;
    protected String u;
    protected String v;
    protected String w;
    protected String x;
    protected String y;
    protected int z;

    static {
    }

    private static int a(String s, byte[] arr_b, int v) {
    }

    private String a(String s, int v) {
    }

    private byte[] a(String s) {
    }

    public final void a(Context context0, boolean z, boolean z1, ea ea0, eb eb0, ConnectivityManager connectivityManager0, String s) {
        String s8;
        String s7;
        String s6;
        String s5;
        NetworkInfo networkInfo0;
        int v3;
        String s3;
        String s2;
        String s1 = k.f(context0);
        int v = et.d();
        this.K = s;
        if(z1) {
            s2 = "api_serverSDK_130905";
            s3 = "S128DF1572465B890OE3F7A13167KLEI";
        }
        else {
            s2 = "UC_nlp_20131029";
            s3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        int v1 = ea0.e();
        int v2 = ea0.f();
        TelephonyManager telephonyManager0 = ea0.g();
        ArrayList arrayList0 = ea0.b();
        ArrayList arrayList1 = ea0.c();
        ArrayList arrayList2 = eb0.e();
        if(telephonyManager0 == null) {
            v3 = v;
        }
        else {
            if(TextUtils.isEmpty(en.e)) {
                try {
                    en.e = n.x(context0);
                }
                catch(Throwable throwable0) {
                    en.a(throwable0, "Aps", "getApsReq part4");
                }
            }
            v3 = v;
            if((TextUtils.isEmpty(en.e)) && Build.VERSION.SDK_INT < 29) {
                en.e = "888888888888888";
            }
            if(TextUtils.isEmpty(en.f)) {
                try {
                    en.f = n.A(context0);
                    goto label_34;
                }
                catch(SecurityException unused_ex) {
                    goto label_34;
                }
                catch(Throwable throwable1) {
                }
                en.a(throwable1, "Aps", "getApsReq part2");
            }
        label_34:
            if((TextUtils.isEmpty(en.f)) && Build.VERSION.SDK_INT < 29) {
                en.f = "888888888888888";
            }
        }
        try {
            networkInfo0 = connectivityManager0.getActiveNetworkInfo();
        }
        catch(Throwable throwable2) {
            en.a(throwable2, "Aps", "getApsReq part");
            networkInfo0 = null;
        }
        boolean z2 = eb0.a(connectivityManager0);
        String s4 = "";
        if(et.a(networkInfo0) == -1) {
            s5 = "";
            s6 = "";
        }
        else {
            s5 = et.b(telephonyManager0);
            s6 = z2 ? "2" : "1";
        }
        if(arrayList0.isEmpty()) {
            s7 = s1;
            s8 = s3;
        }
        else {
            StringBuilder stringBuilder1 = new StringBuilder();
            s7 = s1;
        alab1:
            switch(v2) {
                case 1: {
                    dz dz0 = (dz)arrayList0.get(0);
                    s8 = s3;
                    stringBuilder1.delete(0, stringBuilder1.length());
                    stringBuilder1.append("<mcc>");
                    stringBuilder1.append(dz0.a);
                    stringBuilder1.append("</mcc>");
                    stringBuilder1.append("<mnc>");
                    stringBuilder1.append(dz0.b);
                    stringBuilder1.append("</mnc>");
                    stringBuilder1.append("<lac>");
                    stringBuilder1.append(dz0.c);
                    stringBuilder1.append("</lac>");
                    stringBuilder1.append("<cellid>");
                    stringBuilder1.append(dz0.d);
                    stringBuilder1.append("</cellid>");
                    stringBuilder1.append("<signal>");
                    stringBuilder1.append(dz0.j);
                    stringBuilder1.append("</signal>");
                    s4 = stringBuilder1.toString();
                    for(int v4 = 1; true; ++v4) {
                        if(v4 >= arrayList0.size()) {
                            break alab1;
                        }
                        dz dz1 = (dz)arrayList0.get(v4);
                        stringBuilder0.append(dz1.c);
                        stringBuilder0.append(",");
                        stringBuilder0.append(dz1.d);
                        stringBuilder0.append(",");
                        stringBuilder0.append(dz1.j);
                        if(v4 < arrayList0.size() - 1) {
                            stringBuilder0.append("*");
                        }
                    }
                }
                case 2: {
                    dz dz2 = (dz)arrayList0.get(0);
                    stringBuilder1.delete(0, stringBuilder1.length());
                    stringBuilder1.append("<mcc>");
                    stringBuilder1.append(dz2.a);
                    stringBuilder1.append("</mcc>");
                    stringBuilder1.append("<sid>");
                    stringBuilder1.append(dz2.g);
                    stringBuilder1.append("</sid>");
                    stringBuilder1.append("<nid>");
                    stringBuilder1.append(dz2.h);
                    stringBuilder1.append("</nid>");
                    stringBuilder1.append("<bid>");
                    stringBuilder1.append(dz2.i);
                    stringBuilder1.append("</bid>");
                    if(dz2.f > 0 && dz2.e > 0) {
                        stringBuilder1.append("<lon>");
                        stringBuilder1.append(dz2.f);
                        stringBuilder1.append("</lon>");
                        stringBuilder1.append("<lat>");
                        stringBuilder1.append(dz2.e);
                        stringBuilder1.append("</lat>");
                    }
                    stringBuilder1.append("<signal>");
                    stringBuilder1.append(dz2.j);
                    stringBuilder1.append("</signal>");
                    s4 = stringBuilder1.toString();
                    s8 = s3;
                    break;
                }
                default: {
                    s8 = s3;
                }
            }
            stringBuilder1.delete(0, stringBuilder1.length());
        }
        if((v1 & 4) == 4 && !arrayList1.isEmpty()) {
            this.C.clear();
            this.C.addAll(arrayList1);
        }
        else {
            this.C.clear();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        if(eb0.q) {
            if(z2) {
                WifiInfo wifiInfo0 = eb0.k();
                if(eb.a(wifiInfo0)) {
                    stringBuilder2.append(wifiInfo0.getBSSID());
                    stringBuilder2.append(",");
                    int v5 = wifiInfo0.getRssi();
                    if(v5 < 0xFFFFFF80) {
                        v5 = 0;
                    }
                    else if(v5 > 0x7F) {
                        v5 = 0;
                    }
                    stringBuilder2.append(v5);
                    stringBuilder2.append(",");
                    String s9 = wifiInfo0.getSSID();
                    int v6 = 0x20;
                    try {
                        v6 = wifiInfo0.getSSID().getBytes("UTF-8").length;
                    }
                    catch(Exception unused_ex) {
                    }
                    if(v6 >= 0x20) {
                        s9 = "unkwn";
                    }
                    stringBuilder2.append(s9.replace("*", "."));
                }
            }
            if(arrayList2 != null) {
                ArrayList arrayList3 = this.F;
                if(arrayList3 != null) {
                    arrayList3.clear();
                    this.F.addAll(arrayList2);
                }
            }
        }
        else {
            eb0.g();
            ArrayList arrayList4 = this.F;
            if(arrayList4 != null) {
                arrayList4.clear();
            }
        }
        this.b = 0;
        if(!z) {
            this.b = (short)(this.b | 2);
        }
        this.c = s2;
        this.d = s8;
        this.f = Build.MODEL;
        this.g = "android" + Build.VERSION.RELEASE;
        this.h = et.b(context0);
        this.i = v2 == 2 ? "1" : "0";
        this.j = "0";
        this.k = "0";
        this.l = "0";
        this.m = "0";
        this.n = "0";
        this.o = s7;
        this.p = en.e;
        this.q = en.f;
        this.s = String.valueOf(v3);
        this.t = et.j(context0);
        this.v = "4.9.0";
        this.w = null;
        this.u = "";
        this.x = s5;
        this.y = s6;
        this.z = v1;
        this.A = s4;
        this.B = stringBuilder0.toString();
        this.D = ea0.k();
        this.G = eb.o();
        this.E = stringBuilder2.toString();
        try {
            if(TextUtils.isEmpty(el.J)) {
                el.J = n.h(context0);
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(TextUtils.isEmpty(el.L)) {
                el.L = n.a(context0);
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(TextUtils.isEmpty(this.N)) {
                this.N = n.i(context0);
            }
        }
        catch(Throwable unused_ex) {
        }
        stringBuilder0.delete(0, stringBuilder0.length());
        stringBuilder2.delete(0, stringBuilder2.length());
    }

    public final byte[] a() {
        int v68;
        int v67;
        byte[] arr_b39;
        int v64;
        int v62;
        int v61;
        int v55;
        int v51;
        byte[] arr_b31;
        String[] arr_s1;
        int v49;
        int v41;
        int v40;
        int v36;
        int v34;
        int v22;
        byte[] arr_b5;
        int v12;
        String[] arr_s = {this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.A, this.B, this.E, this.G, this.H, el.J, this.N};
        for(int v = 0; v < 28; ++v) {
            if(TextUtils.isEmpty(arr_s[v])) {
                arr_s[v] = "";
            }
        }
        if((TextUtils.isEmpty(this.j)) || !"0".equals(this.j) && !"2".equals(this.j)) {
            this.j = "0";
        }
        if((TextUtils.isEmpty(this.k)) || !"0".equals(this.k) && !"1".equals(this.k)) {
            this.k = "0";
        }
        if(TextUtils.isEmpty(this.y)) {
            this.y = "0";
        }
        else if(("1".equals(this.y)) || ("2".equals(this.y))) {
        }
        else {
            this.y = "0";
        }
        if(!ea.a(this.z)) {
            this.z = 0;
        }
        if(this.I == null) {
            this.I = new byte[0];
        }
        byte[] arr_b = new byte[2];
        byte[] arr_b1 = new byte[4];
        int v1 = 0x1000;
        byte[] arr_b2 = this.I;
        if(arr_b2 != null) {
            v1 = arr_b2.length + 0x1001;
        }
        byte[] arr_b3 = this.O;
        if(arr_b3 == null || v1 > this.P) {
            arr_b3 = new byte[v1];
            this.O = arr_b3;
            this.P = v1;
        }
        arr_b3[0] = et.i(this.a);
        byte[] arr_b4 = et.a(this.b, null);
        System.arraycopy(arr_b4, 0, arr_b3, 1, arr_b4.length);
        int v2 = el.a(this.c, arr_b3, arr_b4.length + 1);
        int v3 = el.a(this.d, arr_b3, v2);
        int v4 = el.a(this.o, arr_b3, v3);
        int v5 = el.a(this.e, arr_b3, v4);
        int v6 = el.a(this.f, arr_b3, v5);
        int v7 = el.a(this.g, arr_b3, v6);
        int v8 = el.a(this.u, arr_b3, v7);
        int v9 = el.a(this.h, arr_b3, v8);
        int v10 = el.a(this.p, arr_b3, v9);
        int v11 = el.a(this.q, arr_b3, v10);
        try {
            if(TextUtils.isEmpty(this.t)) {
                arr_b3[v11] = 0;
                v12 = v11 + 1;
            }
            else {
                arr_b5 = this.a(this.t);
                arr_b3[v11] = (byte)arr_b5.length;
                ++v11;
                System.arraycopy(arr_b5, 0, arr_b3, v11, arr_b5.length);
                goto label_68;
            }
            goto label_70;
        }
        catch(Throwable throwable0) {
        }
        en.a(throwable0, "Req", "buildV4Dot219");
        arr_b3[v11] = 0;
        v12 = v11 + 1;
        goto label_70;
    label_68:
        v12 = v11 + arr_b5.length;
    label_70:
        int v13 = el.a(this.v, arr_b3, v12);
        int v14 = el.a(this.w, arr_b3, v13);
        int v15 = el.a(el.J, arr_b3, v14);
        int v16 = el.a(el.L, arr_b3, v15);
        int v17 = el.a(this.x, arr_b3, v16);
        arr_b3[v17] = Byte.parseByte(this.y);
        arr_b3[v17 + 1] = Byte.parseByte(this.j);
        int v18 = this.z & 3;
        arr_b3[v17 + 2] = (byte)this.z;
        int v19 = v17 + 3;
        switch(v18) {
            case 1: 
            case 2: {
                byte[] arr_b6 = et.b(this.b("mcc"));
                System.arraycopy(arr_b6, 0, arr_b3, v19, arr_b6.length);
                int v20 = v19 + arr_b6.length;
                if(v18 == 1) {
                    byte[] arr_b7 = et.b(this.b("mnc"));
                    System.arraycopy(arr_b7, 0, arr_b3, v20, arr_b7.length);
                    int v21 = v20 + arr_b7.length;
                    byte[] arr_b8 = et.b(this.b("lac"));
                    System.arraycopy(arr_b8, 0, arr_b3, v21, arr_b8.length);
                    v22 = v21 + arr_b8.length;
                    byte[] arr_b9 = et.c(this.b("cellid"));
                    System.arraycopy(arr_b9, 0, arr_b3, v22, arr_b9.length);
                    v20 = v22 + arr_b9.length;
                }
                else if(v18 == 2) {
                    byte[] arr_b10 = et.b(this.b("sid"));
                    System.arraycopy(arr_b10, 0, arr_b3, v20, arr_b10.length);
                    int v23 = v20 + arr_b10.length;
                    byte[] arr_b11 = et.b(this.b("nid"));
                    System.arraycopy(arr_b11, 0, arr_b3, v23, arr_b11.length);
                    int v24 = v23 + arr_b11.length;
                    byte[] arr_b12 = et.b(this.b("bid"));
                    System.arraycopy(arr_b12, 0, arr_b3, v24, arr_b12.length);
                    int v25 = v24 + arr_b12.length;
                    byte[] arr_b13 = et.c(this.b("lon"));
                    System.arraycopy(arr_b13, 0, arr_b3, v25, arr_b13.length);
                    v22 = v25 + arr_b13.length;
                    byte[] arr_b14 = et.c(this.b("lat"));
                    System.arraycopy(arr_b14, 0, arr_b3, v22, arr_b14.length);
                    v20 = v22 + arr_b14.length;
                }
                int v26 = Integer.parseInt(this.b("signal"));
                if(v26 > 0x7F) {
                    v26 = 0;
                }
                else if(v26 < 0xFFFFFF80) {
                    v26 = 0;
                }
                arr_b3[v20] = (byte)v26;
                byte[] arr_b15 = et.a(0, arr_b);
                System.arraycopy(arr_b15, 0, arr_b3, v20 + 1, arr_b15.length);
                v19 = v20 + 3;
                if(v18 != 1) {
                    if(v18 == 2) {
                        arr_b3[v19] = 0;
                        ++v19;
                    }
                }
                else if(TextUtils.isEmpty(this.B)) {
                    arr_b3[v19] = 0;
                    ++v19;
                }
                else {
                    int v27 = this.B.split("\\*").length;
                    arr_b3[v19] = (byte)v27;
                    int v28 = v19 + 1;
                    for(int v29 = 0; v29 < v27; ++v29) {
                        byte[] arr_b16 = et.b(this.a("lac", v29));
                        System.arraycopy(arr_b16, 0, arr_b3, v28, arr_b16.length);
                        int v30 = v28 + arr_b16.length;
                        byte[] arr_b17 = et.c(this.a("cellid", v29));
                        System.arraycopy(arr_b17, 0, arr_b3, v30, arr_b17.length);
                        int v31 = v30 + arr_b17.length;
                        int v32 = Integer.parseInt(this.a("signal", v29));
                        if(v32 > 0x7F) {
                            v32 = 0;
                        }
                        else if(v32 < 0xFFFFFF80) {
                            v32 = 0;
                        }
                        arr_b3[v31] = (byte)v32;
                        v28 = v31 + 1;
                    }
                    v19 = v28;
                }
            }
        }
        String s = this.D;
        if(s != null && (this.z & 8) == 8) {
            try {
                byte[] arr_b18 = s.getBytes("GBK");
                int v33 = Math.min(arr_b18.length, 60);
                arr_b3[v19] = (byte)v33;
                ++v19;
                System.arraycopy(arr_b18, 0, arr_b3, v19, v33);
                v34 = v19 + v33;
                goto label_176;
            }
            catch(Exception unused_ex) {
            }
            goto label_174;
        }
        else {
        label_174:
            arr_b3[v19] = 0;
            v34 = v19 + 1;
        }
    label_176:
        ArrayList arrayList0 = this.C;
        int v35 = arrayList0.size();
        if((this.z & 4) == 4 && v35 > 0) {
            if(!((dz)arrayList0.get(0)).p) {
                --v35;
            }
            arr_b3[v34] = (byte)v35;
            v36 = v34 + 1;
            for(int v37 = 0; v37 < v35; ++v37) {
                dz dz0 = (dz)arrayList0.get(v37);
                if(dz0.p) {
                    switch(dz0.k) {
                        case 2: {
                            arr_b3[v36] = dz0.n ? ((byte)(((byte)dz0.k) | 8)) : ((byte)dz0.k);
                            byte[] arr_b23 = et.a(dz0.a, arr_b);
                            System.arraycopy(arr_b23, 0, arr_b3, v36 + 1, arr_b23.length);
                            int v42 = v36 + 1 + arr_b23.length;
                            byte[] arr_b24 = et.a(dz0.g, arr_b);
                            System.arraycopy(arr_b24, 0, arr_b3, v42, arr_b24.length);
                            int v43 = v42 + arr_b24.length;
                            byte[] arr_b25 = et.a(dz0.h, arr_b);
                            System.arraycopy(arr_b25, 0, arr_b3, v43, arr_b25.length);
                            int v44 = v43 + arr_b25.length;
                            byte[] arr_b26 = et.a(dz0.i, arr_b);
                            System.arraycopy(arr_b26, 0, arr_b3, v44, arr_b26.length);
                            int v45 = v44 + arr_b26.length;
                            byte[] arr_b27 = et.b(dz0.f, arr_b1);
                            System.arraycopy(arr_b27, 0, arr_b3, v45, arr_b27.length);
                            v40 = v45 + arr_b27.length;
                            byte[] arr_b28 = et.b(dz0.e, arr_b1);
                            System.arraycopy(arr_b28, 0, arr_b3, v40, arr_b28.length);
                            v41 = arr_b28.length;
                            v36 = v40 + v41;
                            break;
                        }
                        case 1: 
                        case 3: 
                        case 4: {
                            arr_b3[v36] = dz0.n ? ((byte)(((byte)dz0.k) | 8)) : ((byte)dz0.k);
                            byte[] arr_b19 = et.a(dz0.a, arr_b);
                            System.arraycopy(arr_b19, 0, arr_b3, v36 + 1, arr_b19.length);
                            int v38 = v36 + 1 + arr_b19.length;
                            byte[] arr_b20 = et.a(dz0.b, arr_b);
                            System.arraycopy(arr_b20, 0, arr_b3, v38, arr_b20.length);
                            int v39 = v38 + arr_b20.length;
                            byte[] arr_b21 = et.a(dz0.c, arr_b);
                            System.arraycopy(arr_b21, 0, arr_b3, v39, arr_b21.length);
                            v40 = v39 + arr_b21.length;
                            byte[] arr_b22 = et.b(dz0.d, arr_b1);
                            System.arraycopy(arr_b22, 0, arr_b3, v40, arr_b22.length);
                            v41 = arr_b22.length;
                            v36 = v40 + v41;
                            break;
                        }
                    }
                    int v46 = dz0.j;
                    if(v46 > 0x7F) {
                        v46 = 99;
                    }
                    else if(v46 < 0xFFFFFF80) {
                        v46 = 99;
                    }
                    arr_b3[v36] = (byte)v46;
                    byte[] arr_b29 = et.a(dz0.l, arr_b);
                    System.arraycopy(arr_b29, 0, arr_b3, v36 + 1, arr_b29.length);
                    v36 = v36 + 1 + arr_b29.length;
                    if((((double)Double.valueOf("5.1")) >= 5.0)) {
                        switch(dz0.k) {
                            case 3: 
                            case 4: {
                                int v47 = dz0.o;
                                int v48 = 0x7FFF;
                                if(v47 > 0x7FFF) {
                                    v47 = 0x7FFF;
                                }
                                if(v47 >= 0) {
                                    v48 = v47;
                                }
                                byte[] arr_b30 = et.a(v48, arr_b);
                                System.arraycopy(arr_b30, 0, arr_b3, v36, arr_b30.length);
                                v36 += arr_b30.length;
                            }
                        }
                    }
                }
            }
        }
        else {
            arr_b3[v34] = 0;
            v36 = v34 + 1;
        }
        if(this.E.length() == 0) {
            arr_b3[v36] = 0;
            v49 = v36 + 1;
        }
        else {
            arr_b3[v36] = 1;
            int v50 = v36 + 1;
            try {
                arr_s1 = this.E.split(",");
                arr_b31 = this.a(arr_s1[0]);
                System.arraycopy(arr_b31, 0, arr_b3, v50, arr_b31.length);
            }
            catch(Throwable throwable1) {
                goto label_286;
            }
            v50 += arr_b31.length;
            try {
                byte[] arr_b32 = arr_s1[2].getBytes("GBK");
                v51 = arr_b32.length <= 0x7F ? arr_b32.length : 0x7F;
                arr_b3[v50] = (byte)v51;
                ++v50;
                System.arraycopy(arr_b32, 0, arr_b3, v50, v51);
                goto label_274;
            }
            catch(Throwable throwable2) {
            }
            try {
                en.a(throwable2, "Req", "buildV4Dot214");
                arr_b3[v50] = 0;
                ++v50;
                goto label_276;
            label_274:
                v50 += v51;
            label_276:
                int v52 = Integer.parseInt(arr_s1[1]);
                if(v52 > 0x7F || v52 < 0xFFFFFF80) {
                    v52 = 0;
                }
                arr_b3[v50] = Byte.parseByte(String.valueOf(v52));
                goto label_295;
            }
            catch(Throwable throwable1) {
            }
        label_286:
            en.a(throwable1, "Req", "buildV4Dot216");
            byte[] arr_b33 = this.a("00:00:00:00:00:00");
            System.arraycopy(arr_b33, 0, arr_b3, v50, arr_b33.length);
            int v53 = v50 + arr_b33.length;
            arr_b3[v53] = 0;
            v50 = v53 + 1;
            arr_b3[v50] = 0;
        label_295:
            v49 = v50 + 1;
        }
        ArrayList arrayList1 = this.F;
        int v54 = Math.min(arrayList1.size(), 25);
        if(v54 == 0) {
            arr_b3[v49] = 0;
            v55 = v49 + 1;
        }
        else {
            arr_b3[v49] = (byte)v54;
            int v56 = v49 + 1;
            int v57 = et.c() < 17 ? 0 : 1;
            long v58 = v57 == 0 ? 0L : et.b() / 1000L;
            int v59 = 0;
            while(v59 < v54) {
                ScanResult scanResult0 = (ScanResult)arrayList1.get(v59);
                byte[] arr_b34 = this.a(scanResult0.BSSID);
                System.arraycopy(arr_b34, 0, arr_b3, v56, arr_b34.length);
                int v60 = v56 + arr_b34.length;
                try {
                    byte[] arr_b35 = scanResult0.SSID.getBytes("GBK");
                    arr_b3[v60] = (byte)arr_b35.length;
                    ++v60;
                    System.arraycopy(arr_b35, 0, arr_b3, v60, arr_b35.length);
                    v61 = arr_b35.length;
                }
                catch(Exception unused_ex) {
                    arr_b3[v60] = 0;
                    v62 = v60 + 1;
                    goto label_323;
                }
                v62 = v60 + v61;
            label_323:
                int v63 = scanResult0.level;
                if(v63 > 0x7F) {
                    v63 = 0;
                }
                else if(v63 < 0xFFFFFF80) {
                    v63 = 0;
                }
                arr_b3[v62] = Byte.parseByte(String.valueOf(v63));
                if(v57 == 0) {
                    v64 = 0;
                }
                else {
                    v64 = (int)(v58 - (scanResult0.timestamp / 1000000L + 1L));
                    if(v64 < 0) {
                        v64 = 0;
                    }
                }
                if(v64 > 0xFFFF) {
                    v64 = 0xFFFF;
                }
                byte[] arr_b36 = et.a(v64, arr_b);
                System.arraycopy(arr_b36, 0, arr_b3, v62 + 1, arr_b36.length);
                int v65 = v62 + 1 + arr_b36.length;
                byte[] arr_b37 = et.a(scanResult0.frequency, arr_b);
                System.arraycopy(arr_b37, 0, arr_b3, v65, arr_b37.length);
                v56 = v65 + arr_b37.length;
                ++v59;
            }
            byte[] arr_b38 = et.a(Integer.parseInt(this.G), arr_b);
            System.arraycopy(arr_b38, 0, arr_b3, v56, arr_b38.length);
            v55 = v56 + arr_b38.length;
        }
        arr_b3[v55] = 0;
        int v66 = v55 + 1;
        try {
            arr_b39 = this.H.getBytes("GBK");
            if(arr_b39.length > 0x7F) {
                arr_b39 = null;
            }
            if(arr_b39 == null) {
                arr_b3[v66] = 0;
                v67 = v66 + 1;
            }
            else {
                arr_b3[v66] = (byte)arr_b39.length;
                ++v66;
                System.arraycopy(arr_b39, 0, arr_b3, v66, arr_b39.length);
                goto label_370;
            }
            goto label_372;
        }
        catch(Throwable unused_ex) {
        }
        arr_b3[v66] = 0;
        v67 = v66 + 1;
        goto label_372;
    label_370:
        v67 = v66 + arr_b39.length;
    label_372:
        byte[] arr_b40 = {0, 0};
        try {
            boolean z = TextUtils.isEmpty(this.K);
            if(!z) {
                arr_b40 = et.a(this.K.length(), arr_b);
            }
            System.arraycopy(arr_b40, 0, arr_b3, v67, 2);
        }
        catch(Throwable unused_ex) {
            v68 = v67 + 2;
            goto label_386;
        }
        v68 = v67 + 2;
        if(!z) {
            try {
                byte[] arr_b41 = this.K.getBytes("GBK");
                System.arraycopy(arr_b41, 0, arr_b3, v68, arr_b41.length);
                v68 += arr_b41.length;
            }
            catch(Throwable unused_ex) {
            }
        }
        try {
        label_386:
            System.arraycopy(et.a(0, arr_b), 0, arr_b3, v68, 2);
        }
        catch(Throwable unused_ex) {
        }
        try {
            System.arraycopy(new byte[]{0, 0}, 0, arr_b3, v68 + 2, 2);
        }
        catch(Throwable unused_ex) {
        }
        int v69 = this.I == null ? 0 : this.I.length;
        byte[] arr_b42 = et.a(v69, null);
        System.arraycopy(arr_b42, 0, arr_b3, v68 + 4, arr_b42.length);
        int v70 = v68 + 4 + arr_b42.length;
        if(v69 > 0) {
            System.arraycopy(this.I, 0, arr_b3, v70, this.I.length);
            v70 += this.I.length;
        }
        if(Double.compare(Double.valueOf("5.1").doubleValue(), 5.0) >= 0) {
            arr_b3[v70] = 0;
            v70 = el.a(this.N, arr_b3, v70 + 1);
        }
        byte[] arr_b43 = new byte[v70];
        System.arraycopy(arr_b3, 0, arr_b43, 0, v70);
        CRC32 cRC320 = new CRC32();
        cRC320.update(arr_b43);
        byte[] arr_b44 = et.a(cRC320.getValue());
        byte[] arr_b45 = new byte[v70 + 8];
        System.arraycopy(arr_b43, 0, arr_b45, 0, v70);
        System.arraycopy(arr_b44, 0, arr_b45, v70, 8);
        return arr_b45;
    }

    private String b(String s) {
    }
}

