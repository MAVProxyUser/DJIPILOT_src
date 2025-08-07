package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Build.VERSION;
import android.os.Build;
import android.text.TextUtils;
import java.net.InetAddress;
import java.net.URLDecoder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

public class gd {
    public static class a {
        public static class com.amap.api.mapcore.util.gd.a.a {
            public boolean a;
            public boolean b;
            public JSONObject c;

        }

        public static class b {
            public boolean a;
            public String b;
            public String c;
            public String d;
            public boolean e;

        }

        public static class c {
            public String a;
            public String b;

        }

        public static class d {
            public String a;
            public String b;
            public String c;

        }

        public static class e {
            public boolean a;

        }

        public static class f {
            public boolean a;
            public boolean b;
            public boolean c;
            public String d;
            public String e;
            public String f;

        }

        public c A;
        public c B;
        public b C;
        public b D;
        public b E;
        public b F;
        public f G;
        private boolean H;
        public String a;
        public int b;
        public JSONObject c;
        public JSONObject d;
        public JSONObject e;
        public JSONObject f;
        public JSONObject g;
        public JSONObject h;
        public JSONObject i;
        public JSONObject j;
        public JSONObject k;
        public JSONObject l;
        public JSONObject m;
        public JSONObject n;
        public JSONObject o;
        public JSONObject p;
        public JSONObject q;
        public JSONObject r;
        public JSONObject s;
        public JSONObject t;
        public JSONObject u;
        public JSONObject v;
        public JSONObject w;
        public com.amap.api.mapcore.util.gd.a.a x;
        public d y;
        public e z;

        static boolean a(a gd$a0, boolean z) {
        }
    }

    static class com.amap.api.mapcore.util.gd.b extends ie {
        private String f;
        private Map g;
        private boolean h;

        com.amap.api.mapcore.util.gd.b(Context context0, gm gm0, String s, Map map0) {
        }

        public boolean a() {
        }

        @Override  // com.amap.api.mapcore.util.ie
        public byte[] e() {
        }

        @Override  // com.amap.api.mapcore.util.ie
        public byte[] f() {
        }

        @Override  // com.amap.api.mapcore.util.ie
        protected String g() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public Map getRequestHead() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getURL() {
        }

        private Map l() {
            String s = gg.w(this.d);
            if(TextUtils.isEmpty(s)) {
                s = gg.j(this.d);
            }
            if(!TextUtils.isEmpty(s)) {
                s = gk.b(new StringBuilder(s).reverse().toString());
            }
            Map map0 = new HashMap();
            map0.put("authkey", this.f);
            map0.put("plattype", "android");
            map0.put("product", this.e.a());
            map0.put("version", this.e.b());
            map0.put("output", "json");
            map0.put("androidversion", Build.VERSION.SDK_INT + "");
            map0.put("deviceId", s);
            map0.put("manufacture", Build.MANUFACTURER);
            if(this.g != null && !this.g.isEmpty()) {
                map0.putAll(this.g);
            }
            map0.put("abitype", gn.a(this.d));
            map0.put("ext", this.e.e());
            return map0;
        }
    }

    static class com.amap.api.mapcore.util.gd.c {
        private String a;
        private String b;
        private AtomicInteger c;

        public com.amap.api.mapcore.util.gd.c(String s, String s1, int v) {
        }

        static String a(com.amap.api.mapcore.util.gd.c gd$c0) {
        }

        public int a() {
        }

        public void a(String s) {
        }

        public static com.amap.api.mapcore.util.gd.c b(String s) {
        }

        static AtomicInteger b(com.amap.api.mapcore.util.gd.c gd$c0) {
        }

        public String b() {
        }

        static String c(com.amap.api.mapcore.util.gd.c gd$c0) {
            return gd$c0.a;
        }
    }

    public static int a;
    public static String b;
    private static Context c;
    private static volatile boolean d;
    private static Vector e;
    private static Map f;
    private static String g;
    private static long h;

    static {
    }

    public static a a(Context context0, gm gm0, String s, Map map0) {
    }

    public static a a(Context context0, gm gm0, String s, Map map0, boolean z) {
    }

    public static a a(Context context0, gm gm0, String s, Map map0, boolean z, String s1) {
        JSONObject jSONObject0;
        String s4;
        byte[] arr_b;
        ik ik0;
        String s3;
        StringBuilder stringBuilder0;
        String s2;
        id id0;
        a gd$a0 = new a();
        gd$a0.w = new JSONObject();
        gi.a().a(context0);
        gd.b(context0);
        if(context0 != null) {
            gd.c = context0.getApplicationContext();
        }
        try {
            id0 = new id();
        }
        catch(gb gb0) {
            s2 = s;
            goto label_50;
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            s2 = s;
            s3 = s2;
            ik0 = null;
            arr_b = null;
            gd.a(context0, gm0, illegalBlockSizeException0);
            goto label_84;
        }
        catch(Throwable throwable0) {
            s2 = s;
            s3 = s2;
            ik0 = null;
            arr_b = null;
            goto label_81;
        }
        try {
            stringBuilder0 = new StringBuilder();
        }
        catch(gb gb1) {
            try {
                s2 = s;
                throw gb1;
            }
            catch(gb gb0) {
                goto label_50;
            }
            catch(IllegalBlockSizeException illegalBlockSizeException0) {
                s3 = s2;
                ik0 = null;
                arr_b = null;
                gd.a(context0, gm0, illegalBlockSizeException0);
                goto label_84;
            }
            catch(Throwable throwable0) {
                s3 = s2;
                ik0 = null;
                arr_b = null;
                goto label_81;
            }
        }
        catch(Throwable unused_ex) {
            s2 = s;
            throw new gb("未知的错误");
        }
        s2 = s;
        try {
            stringBuilder0.append(s2);
            stringBuilder0.append(";");
            stringBuilder0.append("15K");
            stringBuilder0.append(";");
            stringBuilder0.append("16H");
            stringBuilder0.append(";");
            stringBuilder0.append("17I");
            stringBuilder0.append(";");
            stringBuilder0.append("17S");
            s3 = stringBuilder0.toString();
            goto label_38;
        }
        catch(gb gb1) {
        }
        catch(Throwable unused_ex) {
            throw new gb("未知的错误");
        }
        throw gb1;
        try {
        label_38:
            com.amap.api.mapcore.util.gd.b gd$b0 = new com.amap.api.mapcore.util.gd.b(context0, gm0, s3, map0);
            ik0 = id0.a(gd$b0, gd$b0.a());
            goto label_66;
        }
        catch(gb gb1) {
        }
        catch(Throwable unused_ex) {
            s2 = s3;
            throw new gb("未知的错误");
        }
        s2 = s3;
        try {
            throw gb1;
        }
        catch(gb gb0) {
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            s3 = s2;
            ik0 = null;
            arr_b = null;
            gd.a(context0, gm0, illegalBlockSizeException0);
            goto label_84;
        }
        catch(Throwable throwable0) {
            s3 = s2;
            ik0 = null;
            arr_b = null;
            goto label_81;
        }
    label_50:
        s3 = s2;
        ik0 = null;
        arr_b = null;
        gd$a0.a = gb0.a();
        gd.a(context0, gm0, gb0.a());
        hd.a(gm0, "/v3/iasdkauth", gb0);
        goto label_84;
    label_66:
        arr_b = ik0 == null ? null : ik0.a;
        try {
            s4 = gd.a(arr_b);
            goto label_87;
        }
        catch(gb gb0) {
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            gd.a(context0, gm0, illegalBlockSizeException0);
            goto label_84;
        }
        catch(Throwable throwable0) {
            goto label_81;
        }
        gd$a0.a = gb0.a();
        gd.a(context0, gm0, gb0.a());
        hd.a(gm0, "/v3/iasdkauth", gb0);
        goto label_84;
    label_81:
        hd.c(throwable0, "at", "lc");
        gd.a(context0, gm0, throwable0);
    label_84:
        String s5 = s3;
        s4 = null;
        goto label_89;
    label_87:
        s5 = s3;
    label_89:
        if(arr_b == null) {
            return gd$a0;
        }
        if(TextUtils.isEmpty(s4)) {
            s4 = gn.a(arr_b);
        }
        if(TextUtils.isEmpty(s4)) {
            gd.a(context0, gm0, "result is null");
        }
        try {
            jSONObject0 = new JSONObject(s4);
            if(jSONObject0.has("status")) {
                int v = jSONObject0.getInt("status");
                if(v == 1) {
                    gd.a = 1;
                }
                else if(v == 0) {
                    String s6 = "authcsid";
                    String s7 = "authgsid";
                    if(ik0 != null) {
                        s6 = ik0.c;
                        s7 = ik0.d;
                    }
                    gn.a(context0, s6, s7, jSONObject0);
                    gd.a = 0;
                    if(jSONObject0.has("info")) {
                        gd.b = jSONObject0.getString("info");
                    }
                    String s8 = jSONObject0.has("infocode") ? jSONObject0.getString("infocode") : "";
                    hd.a(gm0, "/v3/iasdkauth", gd.b, s7, s6, s8);
                    if(gd.a == 0) {
                        gd$a0.a = gd.b;
                        return gd$a0;
                    }
                }
                goto label_116;
            }
        }
        catch(Throwable throwable1) {
            ha.a(throwable1, "at", "lc");
        }
        return gd$a0;
        try {
        label_116:
            if(jSONObject0.has("ver")) {
                gd$a0.b = jSONObject0.getInt("ver");
            }
            goto label_123;
        }
        catch(Throwable throwable2) {
            try {
                ha.a(throwable2, "at", "lc");
            label_123:
                if(gn.a(jSONObject0, "result")) {
                    JSONObject jSONObject1 = jSONObject0.getJSONObject("result");
                    gd.a(context0, s5, gd$a0, jSONObject1);
                    if(gn.a(jSONObject1, "17I")) {
                        JSONObject jSONObject2 = jSONObject1.getJSONObject("17I");
                        boolean z1 = gd.a(jSONObject2.optString("na"), false);
                        boolean z2 = gd.a(jSONObject2.optString("aa"), false);
                        gy.e = z1;
                        gy.f = z2;
                    }
                    gd.a(context0, jSONObject1);
                    return gd$a0;
                }
            }
            catch(Throwable throwable1) {
                ha.a(throwable1, "at", "lc");
                return gd$a0;
            }
        }
        return gd$a0;
    }

    private static com.amap.api.mapcore.util.gd.c a(String s) {
    }

    public static String a(JSONObject jSONObject0, String s) throws JSONException {
    }

    private static String a(byte[] arr_b) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        byte[] arr_b1 = new byte[16];
        byte[] arr_b2 = new byte[arr_b.length - 16];
        System.arraycopy(arr_b, 0, arr_b1, 0, 16);
        System.arraycopy(arr_b, 16, arr_b2, 0, arr_b.length - 16);
        SecretKeySpec secretKeySpec0 = new SecretKeySpec(arr_b1, "AES");
        Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher0.init(2, secretKeySpec0, new IvParameterSpec(gn.c()));
        return gn.a(cipher0.doFinal(arr_b2));
    }

    public static void a(int v) {
        if(v != 2) {
            return;
        }
        try {
            gd.e();
        }
        catch(Throwable unused_ex) {
        }
    }

    public static void a(Context context0) {
    }

    private static void a(Context context0, com.amap.api.mapcore.util.gd.c gd$c0) {
    }

    private static void a(Context context0, gm gm0, String s) {
    }

    private static void a(Context context0, gm gm0, Throwable throwable0) {
    }

    public static void a(Context context0, String s) {
    }

    private static void a(Context context0, String s, a gd$a0, JSONObject jSONObject0) throws JSONException {
    }

    private static void a(Context context0, JSONObject jSONObject0) {
    }

    private static void a(Context context0, boolean z) {
    }

    private static void a(a gd$a0, JSONObject jSONObject0) {
        try {
            if(gn.a(jSONObject0, "11B")) {
                gd$a0.h = jSONObject0.getJSONObject("11B");
            }
            if(gn.a(jSONObject0, "11C")) {
                gd$a0.k = jSONObject0.getJSONObject("11C");
            }
            if(gn.a(jSONObject0, "11I")) {
                gd$a0.l = jSONObject0.getJSONObject("11I");
            }
            if(gn.a(jSONObject0, "11H")) {
                gd$a0.m = jSONObject0.getJSONObject("11H");
            }
            if(gn.a(jSONObject0, "11E")) {
                gd$a0.n = jSONObject0.getJSONObject("11E");
            }
            if(gn.a(jSONObject0, "11F")) {
                gd$a0.o = jSONObject0.getJSONObject("11F");
            }
            if(gn.a(jSONObject0, "13A")) {
                gd$a0.q = jSONObject0.getJSONObject("13A");
            }
            if(gn.a(jSONObject0, "13J")) {
                gd$a0.i = jSONObject0.getJSONObject("13J");
            }
            if(gn.a(jSONObject0, "11G")) {
                gd$a0.p = jSONObject0.getJSONObject("11G");
            }
            if(gn.a(jSONObject0, "006")) {
                gd$a0.r = jSONObject0.getJSONObject("006");
            }
            if(gn.a(jSONObject0, "010")) {
                gd$a0.s = jSONObject0.getJSONObject("010");
            }
            if(gn.a(jSONObject0, "11Z")) {
                JSONObject jSONObject1 = jSONObject0.getJSONObject("11Z");
                b gd$a$b0 = new b();
                gd.a(jSONObject1, gd$a$b0);
                gd$a0.C = gd$a$b0;
            }
            if(gn.a(jSONObject0, "135")) {
                gd$a0.j = jSONObject0.getJSONObject("135");
            }
            if(gn.a(jSONObject0, "13S")) {
                gd$a0.g = jSONObject0.getJSONObject("13S");
            }
            if(gn.a(jSONObject0, "121")) {
                JSONObject jSONObject2 = jSONObject0.getJSONObject("121");
                b gd$a$b1 = new b();
                gd.a(jSONObject2, gd$a$b1);
                gd$a0.D = gd$a$b1;
            }
            if(gn.a(jSONObject0, "122")) {
                JSONObject jSONObject3 = jSONObject0.getJSONObject("122");
                b gd$a$b2 = new b();
                gd.a(jSONObject3, gd$a$b2);
                gd$a0.E = gd$a$b2;
            }
            if(gn.a(jSONObject0, "123")) {
                JSONObject jSONObject4 = jSONObject0.getJSONObject("123");
                b gd$a$b3 = new b();
                gd.a(jSONObject4, gd$a$b3);
                gd$a0.F = gd$a$b3;
            }
            if(gn.a(jSONObject0, "011")) {
                gd$a0.c = jSONObject0.getJSONObject("011");
            }
            if(gn.a(jSONObject0, "012")) {
                gd$a0.d = jSONObject0.getJSONObject("012");
            }
            if(gn.a(jSONObject0, "013")) {
                gd$a0.e = jSONObject0.getJSONObject("013");
            }
            if(gn.a(jSONObject0, "014")) {
                gd$a0.f = jSONObject0.getJSONObject("014");
            }
            if(gn.a(jSONObject0, "145")) {
                gd$a0.t = jSONObject0.getJSONObject("145");
            }
            if(gn.a(jSONObject0, "14B")) {
                gd$a0.u = jSONObject0.getJSONObject("14B");
            }
            if(gn.a(jSONObject0, "14D")) {
                gd$a0.v = jSONObject0.getJSONObject("14D");
                return;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "at", "pe");
            return;
        }
    }

    public static void a(String s, boolean z, boolean z1, boolean z2, long v) {
    }

    private static void a(JSONObject jSONObject0, b gd$a$b0) {
        if(gd$a$b0 != null) {
            try {
                String s = gd.a(jSONObject0, "m");
                String s1 = gd.a(jSONObject0, "u");
                String s2 = gd.a(jSONObject0, "v");
                String s3 = gd.a(jSONObject0, "able");
                String s4 = gd.a(jSONObject0, "on");
                gd$a$b0.c = s;
                gd$a$b0.b = s1;
                gd$a$b0.d = s2;
                gd$a$b0.a = gd.a(s3, false);
                gd$a$b0.e = gd.a(s4, true);
            }
            catch(Throwable throwable0) {
                ha.a(throwable0, "at", "pe");
            }
            return;
        }
    }

    private static void a(JSONObject jSONObject0, c gd$a$c0) {
    }

    private static void a(JSONObject jSONObject0, d gd$a$d0) {
    }

    private static void a(JSONObject jSONObject0, e gd$a$e0) {
        if(gd$a$e0 != null && jSONObject0 != null) {
            gd$a$e0.a = gd.a(jSONObject0.optString("able"), false);
        }
    }

    private static void a(JSONObject jSONObject0, f gd$a$f0) {
    }

    public static boolean a() {
        if(gd.c != null) {
            gd.b();
            if(!gd.d()) {
                return false;
            }
            if(gd.c()) {
                return true;
            }
        }
        if(!gd.d) {
            return false;
        }
        com.amap.api.mapcore.util.gd.c gd$c0 = gd.b(gd.c, "IPV6_CONFIG_NAME");
        return gd$c0 == null ? false : gd$c0.a() < 5;
    }

    public static boolean a(String s, boolean z) {
        try {
            if(TextUtils.isEmpty(s)) {
                return z;
            }
            String[] arr_s = URLDecoder.decode(s).split("/");
            return arr_s[arr_s.length - 1].charAt(4) % 2 == 1;
        }
        catch(Throwable unused_ex) {
            return z;
        }
    }

    private static boolean a(InetAddress inetAddress0) {
    }

    private static com.amap.api.mapcore.util.gd.c b(Context context0, String s) {
    }

    public static void b() {
    }

    public static void b(Context context0) {
        if(context0 == null) {
            return;
        }
        gd.d = new hr("IPV6_CONFIG_NAME").b(context0, "k", true);
    }

    private static void b(Context context0, JSONObject jSONObject0) {
    }

    public static boolean c() {
    }

    public static boolean d() {
    }

    private static void e() {
    }
}

