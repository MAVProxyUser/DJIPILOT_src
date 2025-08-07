package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

public final class l {
    public static final class a {
        public static final class com.loc.l.a.a {
            public boolean a;
            public boolean b;
            public JSONObject c;

        }

        public static final class b {
            public boolean a;
            public String b;
            public String c;
            public String d;
            public boolean e;

        }

        public static final class c {
            public String a;
            public String b;

        }

        public static final class d {
            public String a;
            public String b;
            public String c;

        }

        public static final class e {
            public boolean a;
            public boolean b;
            public boolean c;
            public String d;
            public String e;
            public String f;

        }

        public static final class f {
            public boolean a;

        }

        public c A;
        public c B;
        public b C;
        public b D;
        public b E;
        public b F;
        public e G;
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
        public com.loc.l.a.a x;
        public d y;
        public f z;

        public a() {
            this.b = -1;
        }

        static boolean a(a l$a0, boolean z) {
            l$a0.H = z;
            return z;
        }

        public final boolean a() {
            return this.H;
        }
    }

    static final class com.loc.l.b extends ax {
        private String f;
        private Map g;
        private boolean h;

        com.loc.l.b(Context context0, t t0, String s) {
        }

        public final boolean a() {
            return this.h;
        }

        @Override  // com.loc.ax
        public final byte[] a_() {
        }

        @Override  // com.loc.az
        public final Map b() {
        }

        @Override  // com.loc.az
        public final String c() {
        }

        @Override  // com.loc.ax
        public final byte[] e() {
        }

        @Override  // com.loc.ax
        protected final String f() {
        }
    }

    static final class com.loc.l.c {
        private String a;
        private String b;
        private AtomicInteger c;

        public com.loc.l.c(String s, String s1, int v) {
        }

        public final int a() {
        }

        public final void a(String s) {
            this.b = s;
        }

        public static com.loc.l.c b(String s) {
        }

        static AtomicInteger b(com.loc.l.c l$c0) {
        }

        // String Decryptor: 1 succeeded, 0 failed
        public final String b() {
        }

        static String c(com.loc.l.c l$c0) {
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

    public static a a(Context context0, t t0, String s) {
    }

    private static String a(JSONObject jSONObject0, String s) throws JSONException {
        if(jSONObject0 == null) {
            return "";
        }
        return !jSONObject0.has(s) || (jSONObject0.getString(s).equals("[]")) ? "" : jSONObject0.optString(s);
    }

    public static void a(int v) {
        if(v != 2) {
            return;
        }
        try {
            com.loc.l.c l$c0 = l.b(l.c, "IPV6_CONFIG_NAME");
            if(!"20240319".equals(l$c0.b)) {
                l$c0.a("20240319");
                com.loc.l.c.b(l$c0).set(0);
            }
            com.loc.l.c.b(l$c0).incrementAndGet();
            if(l$c0 != null && !TextUtils.isEmpty(com.loc.l.c.c(l$c0))) {
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    public static void a(Context context0) {
        if(context0 != null) {
            l.c = context0.getApplicationContext();
        }
    }

    private static void a(Context context0, t t0, Throwable throwable0) {
    }

    public static void a(Context context0, String s) {
    }

    private static void a(Context context0, String s, a l$a0, JSONObject jSONObject0) throws JSONException {
    }

    private static void a(a l$a0, JSONObject jSONObject0) {
        try {
            if(u.a(jSONObject0, "11B")) {
                l$a0.h = jSONObject0.getJSONObject("11B");
            }
            if(u.a(jSONObject0, "11C")) {
                l$a0.k = jSONObject0.getJSONObject("11C");
            }
            if(u.a(jSONObject0, "11I")) {
                l$a0.l = jSONObject0.getJSONObject("11I");
            }
            if(u.a(jSONObject0, "11H")) {
                l$a0.m = jSONObject0.getJSONObject("11H");
            }
            if(u.a(jSONObject0, "11E")) {
                l$a0.n = jSONObject0.getJSONObject("11E");
            }
            if(u.a(jSONObject0, "11F")) {
                l$a0.o = jSONObject0.getJSONObject("11F");
            }
            if(u.a(jSONObject0, "13A")) {
                l$a0.q = jSONObject0.getJSONObject("13A");
            }
            if(u.a(jSONObject0, "13J")) {
                l$a0.i = jSONObject0.getJSONObject("13J");
            }
            if(u.a(jSONObject0, "11G")) {
                l$a0.p = jSONObject0.getJSONObject("11G");
            }
            if(u.a(jSONObject0, "006")) {
                l$a0.r = jSONObject0.getJSONObject("006");
            }
            if(u.a(jSONObject0, "010")) {
                l$a0.s = jSONObject0.getJSONObject("010");
            }
            if(u.a(jSONObject0, "11Z")) {
                JSONObject jSONObject1 = jSONObject0.getJSONObject("11Z");
                b l$a$b0 = new b();
                l.a(jSONObject1, l$a$b0);
                l$a0.C = l$a$b0;
            }
            if(u.a(jSONObject0, "135")) {
                l$a0.j = jSONObject0.getJSONObject("135");
            }
            if(u.a(jSONObject0, "13S")) {
                l$a0.g = jSONObject0.getJSONObject("13S");
            }
            if(u.a(jSONObject0, "121")) {
                JSONObject jSONObject2 = jSONObject0.getJSONObject("121");
                b l$a$b1 = new b();
                l.a(jSONObject2, l$a$b1);
                l$a0.D = l$a$b1;
            }
            if(u.a(jSONObject0, "122")) {
                JSONObject jSONObject3 = jSONObject0.getJSONObject("122");
                b l$a$b2 = new b();
                l.a(jSONObject3, l$a$b2);
                l$a0.E = l$a$b2;
            }
            if(u.a(jSONObject0, "123")) {
                JSONObject jSONObject4 = jSONObject0.getJSONObject("123");
                b l$a$b3 = new b();
                l.a(jSONObject4, l$a$b3);
                l$a0.F = l$a$b3;
            }
            if(u.a(jSONObject0, "011")) {
                l$a0.c = jSONObject0.getJSONObject("011");
            }
            if(u.a(jSONObject0, "012")) {
                l$a0.d = jSONObject0.getJSONObject("012");
            }
            if(u.a(jSONObject0, "013")) {
                l$a0.e = jSONObject0.getJSONObject("013");
            }
            if(u.a(jSONObject0, "014")) {
                l$a0.f = jSONObject0.getJSONObject("014");
            }
            if(u.a(jSONObject0, "145")) {
                l$a0.t = jSONObject0.getJSONObject("145");
            }
            if(u.a(jSONObject0, "14B")) {
                l$a0.u = jSONObject0.getJSONObject("14B");
            }
            if(u.a(jSONObject0, "14D")) {
                l$a0.v = jSONObject0.getJSONObject("14D");
                return;
            }
        }
        catch(Throwable throwable0) {
            ab.b(throwable0, "at", "pe");
            return;
        }
    }

    public static void a(String s, boolean z, boolean z1, boolean z2, long v) {
    }

    private static void a(JSONObject jSONObject0, b l$a$b0) {
        try {
            String s = l.a(jSONObject0, "m");
            String s1 = l.a(jSONObject0, "u");
            String s2 = l.a(jSONObject0, "v");
            String s3 = l.a(jSONObject0, "able");
            String s4 = l.a(jSONObject0, "on");
            l$a$b0.c = s;
            l$a$b0.b = s1;
            l$a$b0.d = s2;
            l$a$b0.a = l.a(s3, false);
            l$a$b0.e = l.a(s4, true);
        }
        catch(Throwable throwable0) {
            y.a(throwable0, "at", "pe");
        }
    }

    private static void a(JSONObject jSONObject0, c l$a$c0) {
    }

    public static boolean a() {
    }

    public static boolean a(String s, boolean z) {
    }

    private static boolean a(InetAddress inetAddress0) {
    }

    private static a b(Context context0, t t0, String s) {
        JSONObject jSONObject1;
        JSONObject jSONObject0;
        String s2;
        byte[] arr_b2;
        byte[] arr_b;
        ba ba0;
        String s1;
        StringBuilder stringBuilder0;
        a l$a0 = new a();
        l$a0.w = new JSONObject();
        com.loc.p.a.a.a(context0);
        if(context0 != null) {
            l.d = new al("IPV6_CONFIG_NAME").a(context0, "k");
        }
        if(context0 != null) {
            l.c = context0.getApplicationContext();
        }
        try {
            stringBuilder0 = new StringBuilder();
        }
        catch(j j0) {
            try {
                s1 = s;
                throw j0;
            }
            catch(j j1) {
                goto label_32;
            }
            catch(IllegalBlockSizeException illegalBlockSizeException0) {
                arr_b = null;
                ba0 = null;
                goto label_93;
            }
            catch(Throwable illegalBlockSizeException0) {
                arr_b = null;
                ba0 = null;
                goto label_91;
            }
        }
        catch(Throwable unused_ex) {
            s1 = s;
            throw new j("未知的错误");
        }
        s1 = s;
        try {
            stringBuilder0.append(s1);
            stringBuilder0.append(";15K;16H;17I;17S");
            s1 = stringBuilder0.toString();
            goto label_21;
        }
        catch(j j0) {
        }
        catch(Throwable unused_ex) {
            throw new j("未知的错误");
        }
        throw j0;
        try {
        label_21:
            com.loc.l.b l$b0 = new com.loc.l.b(context0, t0, s1);
            ba0 = aw.a(l$b0, l$b0.a());
            goto label_45;
        }
        catch(j j0) {
        }
        catch(Throwable unused_ex) {
            s1 = s1;
            throw new j("未知的错误");
        }
        try {
            throw j0;
        }
        catch(j j1) {
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            arr_b = null;
            ba0 = null;
            goto label_93;
        }
        catch(Throwable illegalBlockSizeException0) {
            arr_b = null;
            ba0 = null;
            goto label_91;
        }
    label_32:
        arr_b = null;
        ba0 = null;
        l$a0.a = j1.a();
        l.c(context0, t0, j1.a());
        ab.a(t0, "/v3/iasdkauth", j1);
        goto label_95;
    label_45:
        arr_b = ba0 == null ? null : ba0.a;
        byte[] arr_b1 = new byte[16];
        try {
            arr_b2 = new byte[arr_b.length - 16];
        }
        catch(j j1) {
            s1 = s1;
            l$a0.a = j1.a();
            l.c(context0, t0, j1.a());
            ab.a(t0, "/v3/iasdkauth", j1);
            goto label_95;
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            s1 = s1;
            goto label_93;
        }
        catch(Throwable illegalBlockSizeException0) {
            s1 = s1;
            goto label_91;
        }
        try {
            System.arraycopy(arr_b, 0, arr_b1, 0, 16);
            goto label_66;
        }
        catch(j j1) {
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            s1 = s1;
            ba0 = ba0;
            goto label_93;
        }
        catch(Throwable illegalBlockSizeException0) {
            goto label_88;
        }
        goto label_74;
        try {
        label_66:
            System.arraycopy(arr_b, 16, arr_b2, 0, arr_b.length - 16);
            SecretKeySpec secretKeySpec0 = new SecretKeySpec(arr_b1, "AES");
            Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher0.init(2, secretKeySpec0, new IvParameterSpec(new byte[]{17, 0x20, 107, (byte)0x8E, -18, -61, 39, 59, -6, 0x71, 0x7A, 88, 11, 19, 90, -27}));
            s2 = u.a(cipher0.doFinal(arr_b2));
            goto label_98;
        }
        catch(j j1) {
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            s1 = s1;
            ba0 = ba0;
            goto label_93;
        }
        catch(Throwable illegalBlockSizeException0) {
            goto label_88;
        }
    label_74:
        s1 = s1;
        ba0 = ba0;
        l$a0.a = j1.a();
        l.c(context0, t0, j1.a());
        ab.a(t0, "/v3/iasdkauth", j1);
        goto label_95;
    label_88:
        s1 = s1;
        ba0 = ba0;
    label_91:
        ab.b(illegalBlockSizeException0, "at", "lc");
    label_93:
        l.a(context0, t0, illegalBlockSizeException0);
    label_95:
        String s3 = s1;
        CharSequence charSequence0 = null;
        goto label_102;
    label_98:
        s3 = s1;
        charSequence0 = s2;
        ba0 = ba0;
    label_102:
        if(arr_b == null) {
            return l$a0;
        }
        if(TextUtils.isEmpty(charSequence0)) {
            charSequence0 = u.a(arr_b);
        }
        if(TextUtils.isEmpty(charSequence0)) {
            l.c(context0, t0, "result is null");
        }
        try {
            jSONObject0 = new JSONObject(((String)charSequence0));
            if(jSONObject0.has("status")) {
                int v = jSONObject0.getInt("status");
                if(v == 1) {
                    l.a = 1;
                }
                else if(v == 0) {
                    String s4 = "authcsid";
                    String s5 = "authgsid";
                    if(ba0 != null) {
                        s4 = ba0.c;
                        s5 = ba0.d;
                    }
                    u.a(context0, s4, s5, jSONObject0);
                    l.a = 0;
                    if(jSONObject0.has("info")) {
                        l.b = jSONObject0.getString("info");
                    }
                    ab.a(t0, "/v3/iasdkauth", "", s5, s4, (jSONObject0.has("infocode") ? jSONObject0.getString("infocode") : ""));
                    if(l.a == 0) {
                        l$a0.a = "";
                        return l$a0;
                    }
                }
                goto label_128;
            }
        }
        catch(Throwable throwable0) {
            y.a(throwable0, "at", "lc");
        }
        return l$a0;
        try {
        label_128:
            if(jSONObject0.has("ver")) {
                l$a0.b = jSONObject0.getInt("ver");
            }
            goto label_135;
        }
        catch(Throwable throwable1) {
        }
        try {
            y.a(throwable1, "at", "lc");
        label_135:
            if(u.a(jSONObject0, "result")) {
                jSONObject1 = jSONObject0.getJSONObject("result");
                l.a(context0, s3, l$a0, jSONObject1);
                if(u.a(jSONObject1, "17I")) {
                    JSONObject jSONObject2 = jSONObject1.getJSONObject("17I");
                    boolean z = l.a(jSONObject2.optString("na"), false);
                    boolean z1 = l.a(jSONObject2.optString("aa"), false);
                    w.e = z;
                    w.f = z1;
                }
                goto label_148;
            }
            return l$a0;
        }
        catch(Throwable throwable0) {
        }
        y.a(throwable0, "at", "lc");
        return l$a0;
        try {
        label_148:
            JSONObject jSONObject3 = jSONObject1.getJSONObject("15K");
            boolean z2 = l.a(jSONObject3.optString("isTargetAble"), false);
            if(!l.a(jSONObject3.optString("able"), false)) {
                com.loc.p.a.a.b(context0);
                return l$a0;
            }
            com.loc.p.a.a.a(context0, z2);
        }
        catch(Throwable unused_ex) {
        }
        return l$a0;
    }

    private static com.loc.l.c b(Context context0, String s) {
    }

    public static boolean b() {
    }

    private static void c(Context context0, t t0, String s) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("amap_sdk_auth_fail", "1");
        hashMap0.put("amap_sdk_auth_fail_type", s);
        hashMap0.put("amap_sdk_name", t0.a());
        hashMap0.put("amap_sdk_version", t0.c());
        String s1 = new JSONObject(hashMap0).toString();
        if(TextUtils.isEmpty(s1)) {
            return;
        }
        try {
            bf bf0 = new bf(context0, "core", "1.0", "O001");
            bf0.a(s1);
            bg.a(bf0, context0);
        }
        catch(j unused_ex) {
        }
    }

    public static boolean c() {
    }
}

