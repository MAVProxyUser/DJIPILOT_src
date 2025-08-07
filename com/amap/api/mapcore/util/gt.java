package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class gt {
    private static final String a;
    private static final String b;
    private static final String c;
    private static final String d;
    private static final String e;
    private static boolean f;
    private String g;

    static {
    }

    public static a a() {
        return new a() {
            private gt a;

            @Override  // com.amap.api.mapcore.util.gg$a
            public String a() {
            }

            @Override  // com.amap.api.mapcore.util.gg$a
            public String a(Context context0, String s) {
            }

            @Override  // com.amap.api.mapcore.util.gg$a
            public String a(String s, String s1, String s2, String s3) {
            }

            @Override  // com.amap.api.mapcore.util.gg$a
            public Map b() {
            }
        };
    }

    public String a(Context context0, String s) {
    }

    public String a(String s, String s1, String s2, String s3) {
    }

    public Map b() {
        Map map0;
        synchronized(this) {
            if(gt.f) {
                return null;
            }
            goto label_4;
        }
        return null;
        try {
        label_4:
            gt.f = true;
            map0 = new HashMap();
            ((HashMap)map0).put(gn.c("FZW50"), gn.c("FMg"));
            Locale locale0 = Locale.US;
            ((HashMap)map0).put(gn.c("FaW4"), gr.a(gx.a((gn.c("SY2hhbm5lbD0") + gt.b + gn.c("SJmRpdj0") + gt.d + gn.c("FJnNpZ249") + gw.a((gt.b + gt.d + gn.c("FQA") + gt.c)).toUpperCase(locale0) + (gn.c("SJm91dHB1dD1qc29u") + "\u0000")).getBytes(), gt.a.getBytes())));
            ((HashMap)map0).put(gn.c("Sa2V5dA"), gt.e);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return map0;
    }

    public String c() {
    }

    private String d() {
    }
}

