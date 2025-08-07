package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

public final class eg {
    public static int a;
    public static int b;
    private long c;
    private boolean d;
    private static eg e;
    private ArrayList f;
    private du g;
    private du h;
    private long i;
    private Context j;
    private String k;
    private boolean l;

    static {
    }

    private eg(Context context0) {
    }

    static long a(eg eg0, long v) {
        eg0.i = v;
        return v;
    }

    static Context a(eg eg0) {
    }

    static du a(eg eg0, int v) {
    }

    public static eg a(Context context0) {
    }

    static boolean a(String[] arr_s, String[] arr_s1) {
    }

    static String[] a(JSONArray jSONArray0, int v) throws JSONException {
    }

    public final String a(ej ej0, int v) {
        try {
            if(!em.w()) {
                return null;
            }
            if(ej0 != null) {
                String s = ej0.c();
                String s1 = new URL(s).getHost();
                if(!"http://abroad.apilocate.amap.com/mobile/binary".equals(s) && !"abroad.apilocate.amap.com".equals(s1)) {
                    String s2 = "apilocate.amap.com".equalsIgnoreCase(s1) ? "httpdns.apilocate.amap.com" : s1;
                    String s3 = this.e(v);
                    if(!TextUtils.isEmpty(s3)) {
                        if(v == eg.b) {
                            ej0.h = s.replace(s1, s3);
                        }
                        else {
                            ej0.g = s.replace(s1, s3);
                        }
                        ej0.b().put("host", s2);
                        ej0.c(s2);
                        return s3;
                    }
                }
            }
        }
        catch(Throwable unused_ex) {
        }
        return null;
    }

    public final void a(int v) {
    }

    public final void a(boolean z, int v) {
    }

    private du b(int v) {
    }

    static void b(eg eg0, int v) {
    }

    private void b(boolean z, int v) {

        final class com.loc.eg.1 implements Runnable {
            final int a;
            final eg b;

            com.loc.eg.1(eg eg0, int v) {
            }

            @Override
            public final void run() {
            }
        }

    }

    private static String c(int v) {
    }

    private void d(int v) {
    }

    private String e(int v) {
        String s;
        int v1 = 0;
        this.b(false, v);
        String[] arr_s = this.b(v).a();
        if(arr_s != null && arr_s.length > 0) {
            while(v1 < arr_s.length) {
                s = arr_s[v1];
                if(!this.f.contains(s)) {
                    goto label_10;
                }
                ++v1;
            }
            s = null;
        label_10:
            if(TextUtils.isEmpty(s)) {
                return null;
            }
            this.b(v).a(s);
            return s;
        }
        String s1 = es.a(this.j, "cbG9jaXA", eg.c(v), null);
        if(!TextUtils.isEmpty(s1) && !this.f.contains(s1)) {
            this.b(v).a(s1);
            this.b(v).b(s1);
            this.b(v).a(true);
        }
        return "";
    }
}

