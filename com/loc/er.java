package com.loc;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public final class er {
    public SparseArray a;
    public int b;
    public long c;
    String[] d;
    public int e;
    public long f;
    static AMapLocation g;
    static boolean h;
    private static List i;
    private static JSONArray j;

    static {
        er.i = new ArrayList();
        er.j = null;
        er.g = null;
        er.h = false;
    }

    public static void a(long v, long v1) {
        try {
            if(er.h) {
                return;
            }
            StringBuffer stringBuffer0 = new StringBuffer();
            stringBuffer0.append("gpsTime:");
            stringBuffer0.append(et.a(v, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer0.append(",");
            stringBuffer0.append("sysTime:");
            stringBuffer0.append(et.a(v1, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer0.append(",");
            long v2 = em.B();
            String s = "0";
            int v3 = Long.compare(0L, v2);
            if(v3 != 0) {
                s = et.a(v2, "yyyy-MM-dd HH:mm:ss.SSS");
            }
            stringBuffer0.append("serverTime:");
            stringBuffer0.append(s);
            er.a("checkgpstime", stringBuffer0.toString());
            if(v3 != 0 && Math.abs(v - v2) < 31536000000L) {
                stringBuffer0.append(", correctError");
                er.a("checkgpstimeerror", stringBuffer0.toString());
            }
            stringBuffer0.delete(0, stringBuffer0.length());
            er.h = true;
        }
        catch(Throwable unused_ex) {
        }
    }

    public static void a(Context context0) {
    }

    public static void a(Context context0, int v, int v1, long v2, long v3) {
    }

    public static void a(Context context0, long v, boolean z) {
        String s;
        int v1;
        if(context0 != null) {
            try {
                if(em.g()) {
                    v1 = Long.valueOf(v).intValue();
                    s = z ? "domestic" : "abroad";
                    goto label_4;
                }
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "ReportUtil", "reportGPSLocUseTime");
            }
            return;
        label_4:
            if(context0 != null) {
                try {
                    if(!em.g()) {
                        return;
                    }
                    JSONObject jSONObject0 = new JSONObject();
                    if(!TextUtils.isEmpty(s)) {
                        jSONObject0.put("param_string_first", s);
                    }
                    if(!TextUtils.isEmpty(null)) {
                        jSONObject0.put("param_string_second", null);
                    }
                    if(v1 != 0x7FFFFFFF) {
                        jSONObject0.put("param_int_first", v1);
                    }
                    er.a(context0, "O015", jSONObject0);
                    return;
                }
                catch(Throwable throwable1) {
                }
                try {
                    en.a(throwable1, "ReportUtil", "applyStatisticsEx");
                    return;
                }
                catch(Throwable throwable0) {
                }
                en.a(throwable0, "ReportUtil", "reportGPSLocUseTime");
                return;
            }
            return;
        }
    }

    public static void a(Context context0, AMapLocation aMapLocation0) {
    }

    public static void a(Context context0, AMapLocation aMapLocation0, dq dq0) {
    }

    public static void a(Context context0, String s, JSONObject jSONObject0) {
        if(context0 != null) {
            try {
                bf bf0 = new bf(context0, "loc", "4.9.0", s);
                if(jSONObject0 != null) {
                    bf0.a(jSONObject0.toString());
                }
                er.i.add(bf0);
                if(er.i.size() < 30) {
                    return;
                }
                ArrayList arrayList0 = new ArrayList();
                arrayList0.addAll(er.i);
                bg.a(arrayList0, context0);
                er.i.clear();
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "ReportUtil", "applyStatistics");
            }
            return;
        }
    }

    public static void a(AMapLocation aMapLocation0, AMapLocation aMapLocation1) {
    }

    public static void a(String s, int v) {
    }

    public static void a(String s, String s1) {
    }

    public static void a(String s, String s1, String s2) {
    }

    public static void a(String s, Throwable throwable0) {
    }

    public final void a(Context context0, int v) {
    }

    public final void a(Context context0, AMapLocationClientOption aMapLocationClientOption0) {
        try {
            int v = com.loc.er.1.a[aMapLocationClientOption0.getLocationMode().ordinal()];
            int v1 = 3;
            if(v == 1) {
                v1 = 4;
            }
            else {
                switch(v) {
                    case 2: {
                        v1 = 5;
                        break;
                    }
                    case 3: {
                        break;
                    }
                    default: {
                        v1 = -1;
                    }
                }
            }
            if(this.e == v1) {
                return;
            }
            if(this.e != -1 && this.e != v1) {
                long v2 = et.b() - this.f;
                long v3 = (long)(((Long)this.a.get(this.e, Long.valueOf(0L))));
                this.a.append(this.e, Long.valueOf(v2 + v3));
            }
            long v4 = es.a(context0, "pref", this.d[v1], 0L);
            this.f = et.b() - v4;
            this.e = v1;
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "ReportUtil", "setLocationMode");
        }
    }

    public final void b(Context context0) {
    }

    public final int c(Context context0) {
    }

    public final int d(Context context0) {
        long v2;
        long v1;
        long v;
        try {
            v = es.a(context0, "pref", this.d[3], 0L);
            v1 = es.a(context0, "pref", this.d[4], 0L);
            v2 = es.a(context0, "pref", this.d[5], 0L);
        }
        catch(Throwable unused_ex) {
            return -1;
        }
        if(v == 0L && v1 == 0L && v2 == 0L) {
            return -1;
        }
        if(v > v1) {
            return v <= v2 ? 5 : 3;
        }
        return v1 <= v2 ? 5 : 4;
    }

    public final void e(Context context0) {
    }

    private static void f(Context context0) {
    }

    final class com.loc.er.1 {
        static final int[] a;

        static {
        }
    }

}

