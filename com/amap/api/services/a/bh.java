package com.amap.api.services.a;

import android.content.Context;
import android.text.TextUtils;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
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

public class bh {
    public static class a {
        public static class com.amap.api.services.a.bh.a.a {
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
        public com.amap.api.services.a.bh.a.a x;
        public d y;
        public e z;

        static boolean a(a bh$a0, boolean z) {
        }
    }

    static class com.amap.api.services.a.bh.b extends db {
        private String c;
        private Map d;
        private boolean e;

        com.amap.api.services.a.bh.b(Context context0, bp bp0, String s, Map map0) {
        }

        public boolean a() {
        }

        @Override  // com.amap.api.services.a.db
        public byte[] b() {
        }

        @Override  // com.amap.api.services.a.db
        public byte[] c() {
        }

        @Override  // com.amap.api.services.a.de
        public Map e() {
        }

        @Override  // com.amap.api.services.a.db
        protected String f() {
        }

        @Override  // com.amap.api.services.a.de
        public String i() {
        }

        private Map u() {
        }
    }

    static class com.amap.api.services.a.bh.c {
        private String a;
        private String b;
        private AtomicInteger c;

        public com.amap.api.services.a.bh.c(String s, String s1, int v) {
            this.a = s;
            this.b = s1;
            this.c = new AtomicInteger(v);
        }

        static String a(com.amap.api.services.a.bh.c bh$c0) {
        }

        public int a() {
        }

        public void a(String s) {
        }

        public static com.amap.api.services.a.bh.c b(String s) {
        }

        static AtomicInteger b(com.amap.api.services.a.bh.c bh$c0) {
        }

        public String b() {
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

    public static a a(Context context0, bp bp0, String s, Map map0) {
        return bh.a(context0, bp0, s, map0, false);
    }

    public static a a(Context context0, bp bp0, String s, Map map0, boolean z) {
    }

    public static a a(Context context0, bp bp0, String s, Map map0, boolean z, String s1) {
    }

    private static com.amap.api.services.a.bh.c a(Context context0, String s) {
        com.amap.api.services.a.bh.c bh$c1;
        com.amap.api.services.a.bh.c bh$c0;
        Class class0 = bh.class;
        synchronized(class0) {
            bh$c0 = bh.a(s);
        }
        if(bh$c0 != null) {
            return bh$c0;
        }
        if(context0 == null) {
            return null;
        }
        try {
            bh$c1 = com.amap.api.services.a.bh.c.b(new co(s).a(context0, "i"));
            String s1 = bq.a(System.currentTimeMillis(), "yyyyMMdd");
            if(bh$c1 == null) {
                bh$c1 = new com.amap.api.services.a.bh.c("IPV6_CONFIG_NAME", s1, 0);
            }
            if(!s1.equals(com.amap.api.services.a.bh.c.a(bh$c1))) {
                bh$c1.a(s1);
                com.amap.api.services.a.bh.c.b(bh$c1).set(0);
            }
            bh.e.add(bh$c1);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return bh$c1;
    }

    private static com.amap.api.services.a.bh.c a(String s) {
        if(TextUtils.isEmpty(s)) {
            return null;
        }
        for(int v = 0; v < bh.e.size(); ++v) {
            com.amap.api.services.a.bh.c bh$c0 = (com.amap.api.services.a.bh.c)bh.e.get(v);
            if(bh$c0 != null && (s.equals(bh$c0.a))) {
                return bh$c0;
            }
        }
        return null;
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
        cipher0.init(2, secretKeySpec0, new IvParameterSpec(bq.c()));
        return bq.a(cipher0.doFinal(arr_b2));
    }

    public static void a(int v) {
    }

    public static void a(Context context0) {
    }

    private static void a(Context context0, com.amap.api.services.a.bh.c bh$c0) {
    }

    private static void a(Context context0, bp bp0, String s) {
    }

    private static void a(Context context0, bp bp0, Throwable throwable0) {
    }

    private static void a(Context context0, String s, a bh$a0, JSONObject jSONObject0) throws JSONException {
        com.amap.api.services.a.bh.a.a bh$a$a0 = new com.amap.api.services.a.bh.a.a();
        bh$a$a0.a = false;
        bh$a$a0.b = false;
        bh$a0.x = bh$a$a0;
        try {
            String[] arr_s = s.split(";");
            if(arr_s != null && arr_s.length > 0) {
                for(int v = 0; true; ++v) {
                    if(v >= arr_s.length) {
                        break;
                    }
                    String s1 = arr_s[v];
                    if(jSONObject0.has(s1)) {
                        bh$a0.w.putOpt(s1, jSONObject0.get(s1));
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            cc.a(throwable0, "at", "co");
        }
        if(bq.a(jSONObject0, "16H")) {
            a.a(bh$a0, bh.a(jSONObject0.getJSONObject("16H").optString("able"), false));
        }
        if(bq.a(jSONObject0, "11K")) {
            try {
                JSONObject jSONObject1 = jSONObject0.getJSONObject("11K");
                bh$a$a0.a = bh.a(jSONObject1.getString("able"), false);
                if(jSONObject1.has("off")) {
                    bh$a$a0.c = jSONObject1.getJSONObject("off");
                }
            }
            catch(Throwable throwable1) {
                cc.a(throwable1, "AuthConfigManager", "loadException");
            }
        }
        if(bq.a(jSONObject0, "001")) {
            JSONObject jSONObject2 = jSONObject0.getJSONObject("001");
            d bh$a$d0 = new d();
            bh.a(jSONObject2, bh$a$d0);
            bh$a0.y = bh$a$d0;
        }
        if(bq.a(jSONObject0, "002")) {
            JSONObject jSONObject3 = jSONObject0.getJSONObject("002");
            c bh$a$c0 = new c();
            bh.a(jSONObject3, bh$a$c0);
            bh$a0.A = bh$a$c0;
        }
        if(bq.a(jSONObject0, "14S")) {
            JSONObject jSONObject4 = jSONObject0.getJSONObject("14S");
            c bh$a$c1 = new c();
            bh.a(jSONObject4, bh$a$c1);
            bh$a0.B = bh$a$c1;
        }
        bh.a(bh$a0, jSONObject0);
        if(bq.a(jSONObject0, "14Z")) {
            JSONObject jSONObject5 = jSONObject0.getJSONObject("14Z");
            f bh$a$f0 = new f();
            bh.a(jSONObject5, bh$a$f0);
            bh$a0.G = bh$a$f0;
        }
        if(bq.a(jSONObject0, "151")) {
            JSONObject jSONObject6 = jSONObject0.getJSONObject("151");
            e bh$a$e0 = new e();
            bh.a(jSONObject6, bh$a$e0);
            bh$a0.z = bh$a$e0;
        }
        if(bq.a(jSONObject0, "17S")) {
            bh.b(context0, jSONObject0.getJSONObject("17S"));
        }
        bh.a(bh$a0, jSONObject0);
    }

    private static void a(Context context0, JSONObject jSONObject0) {
    }

    private static void a(Context context0, boolean z) {
    }

    private static void a(a bh$a0, JSONObject jSONObject0) {
        try {
            if(bq.a(jSONObject0, "11B")) {
                bh$a0.h = jSONObject0.getJSONObject("11B");
            }
            if(bq.a(jSONObject0, "11C")) {
                bh$a0.k = jSONObject0.getJSONObject("11C");
            }
            if(bq.a(jSONObject0, "11I")) {
                bh$a0.l = jSONObject0.getJSONObject("11I");
            }
            if(bq.a(jSONObject0, "11H")) {
                bh$a0.m = jSONObject0.getJSONObject("11H");
            }
            if(bq.a(jSONObject0, "11E")) {
                bh$a0.n = jSONObject0.getJSONObject("11E");
            }
            if(bq.a(jSONObject0, "11F")) {
                bh$a0.o = jSONObject0.getJSONObject("11F");
            }
            if(bq.a(jSONObject0, "13A")) {
                bh$a0.q = jSONObject0.getJSONObject("13A");
            }
            if(bq.a(jSONObject0, "13J")) {
                bh$a0.i = jSONObject0.getJSONObject("13J");
            }
            if(bq.a(jSONObject0, "11G")) {
                bh$a0.p = jSONObject0.getJSONObject("11G");
            }
            if(bq.a(jSONObject0, "006")) {
                bh$a0.r = jSONObject0.getJSONObject("006");
            }
            if(bq.a(jSONObject0, "010")) {
                bh$a0.s = jSONObject0.getJSONObject("010");
            }
            if(bq.a(jSONObject0, "11Z")) {
                JSONObject jSONObject1 = jSONObject0.getJSONObject("11Z");
                b bh$a$b0 = new b();
                bh.a(jSONObject1, bh$a$b0);
                bh$a0.C = bh$a$b0;
            }
            if(bq.a(jSONObject0, "135")) {
                bh$a0.j = jSONObject0.getJSONObject("135");
            }
            if(bq.a(jSONObject0, "13S")) {
                bh$a0.g = jSONObject0.getJSONObject("13S");
            }
            if(bq.a(jSONObject0, "121")) {
                JSONObject jSONObject2 = jSONObject0.getJSONObject("121");
                b bh$a$b1 = new b();
                bh.a(jSONObject2, bh$a$b1);
                bh$a0.D = bh$a$b1;
            }
            if(bq.a(jSONObject0, "122")) {
                JSONObject jSONObject3 = jSONObject0.getJSONObject("122");
                b bh$a$b2 = new b();
                bh.a(jSONObject3, bh$a$b2);
                bh$a0.E = bh$a$b2;
            }
            if(bq.a(jSONObject0, "123")) {
                JSONObject jSONObject4 = jSONObject0.getJSONObject("123");
                b bh$a$b3 = new b();
                bh.a(jSONObject4, bh$a$b3);
                bh$a0.F = bh$a$b3;
            }
            if(bq.a(jSONObject0, "011")) {
                bh$a0.c = jSONObject0.getJSONObject("011");
            }
            if(bq.a(jSONObject0, "012")) {
                bh$a0.d = jSONObject0.getJSONObject("012");
            }
            if(bq.a(jSONObject0, "013")) {
                bh$a0.e = jSONObject0.getJSONObject("013");
            }
            if(bq.a(jSONObject0, "014")) {
                bh$a0.f = jSONObject0.getJSONObject("014");
            }
            if(bq.a(jSONObject0, "145")) {
                bh$a0.t = jSONObject0.getJSONObject("145");
            }
            if(bq.a(jSONObject0, "14B")) {
                bh$a0.u = jSONObject0.getJSONObject("14B");
            }
            if(bq.a(jSONObject0, "14D")) {
                bh$a0.v = jSONObject0.getJSONObject("14D");
                return;
            }
        }
        catch(Throwable throwable0) {
            cf.c(throwable0, "at", "pe");
            return;
        }
    }

    public static void a(String s, boolean z, boolean z1, boolean z2, long v) {
    }

    private static void a(JSONObject jSONObject0, b bh$a$b0) {
        if(bh$a$b0 != null) {
            try {
                String s = bh.a(jSONObject0, "m");
                String s1 = bh.a(jSONObject0, "u");
                String s2 = bh.a(jSONObject0, "v");
                String s3 = bh.a(jSONObject0, "able");
                String s4 = bh.a(jSONObject0, "on");
                bh$a$b0.c = s;
                bh$a$b0.b = s1;
                bh$a$b0.d = s2;
                bh$a$b0.a = bh.a(s3, false);
                bh$a$b0.e = bh.a(s4, true);
            }
            catch(Throwable throwable0) {
                cc.a(throwable0, "at", "pe");
            }
            return;
        }
    }

    private static void a(JSONObject jSONObject0, c bh$a$c0) {
    }

    private static void a(JSONObject jSONObject0, d bh$a$d0) {
    }

    private static void a(JSONObject jSONObject0, e bh$a$e0) {
    }

    private static void a(JSONObject jSONObject0, f bh$a$f0) {
    }

    public static boolean a() {
    }

    public static boolean a(String s, boolean z) {
    }

    private static boolean a(InetAddress inetAddress0) {
    }

    public static void b() {
        try {
            if(bh.c != null) {
                String s = bk.t(bh.c);
                if(!TextUtils.isEmpty(bh.g) && !TextUtils.isEmpty(s) && (bh.g.equals(s)) && System.currentTimeMillis() - bh.h < 60000L) {
                    return;
                }
                if(!TextUtils.isEmpty(s)) {
                    bh.g = s;
                }
            }
            else if(System.currentTimeMillis() - bh.h < 10000L) {
                return;
            }
            bh.h = System.currentTimeMillis();
            bh.f.clear();
            for(Object object0: Collections.list(NetworkInterface.getNetworkInterfaces())) {
                NetworkInterface networkInterface0 = (NetworkInterface)object0;
                if(networkInterface0.getInterfaceAddresses().isEmpty()) {
                    continue;
                }
                String s1 = networkInterface0.getDisplayName();
                int v = 0;
                for(Object object1: networkInterface0.getInterfaceAddresses()) {
                    InetAddress inetAddress0 = ((InterfaceAddress)object1).getAddress();
                    if((inetAddress0 instanceof Inet6Address)) {
                        if(bh.a(((Inet6Address)inetAddress0))) {
                            continue;
                        }
                        v |= 2;
                        continue;
                    }
                    if(!(inetAddress0 instanceof Inet4Address) || (bh.a(((Inet4Address)inetAddress0))) || (((Inet4Address)inetAddress0).getHostAddress().startsWith(bq.c("FMTkyLjE2OC40My4")))) {
                        continue;
                    }
                    v |= 1;
                }
                if(v == 0) {
                    continue;
                }
                if(s1 != null && (s1.startsWith("wlan"))) {
                    bh.f.put("WIFI", Integer.valueOf(v));
                    continue;
                }
                if(s1 == null || !s1.startsWith("rmnet")) {
                    continue;
                }
                bh.f.put("MOBILE", Integer.valueOf(v));
            }
        }
        catch(Throwable throwable0) {
            cc.a(throwable0, "at", "ipstack");
        }
    }

    public static void b(Context context0) {
    }

    private static void b(Context context0, JSONObject jSONObject0) {
        if(jSONObject0 == null) {
            return;
        }
        boolean z = bh.a(jSONObject0.optString("able"), false);
        if(z != bh.d) {
            bh.d = z;
            bh.a(context0, z);
        }
    }

    public static boolean c() {
    }

    public static boolean d() {
    }

    private static void e() {
    }
}

