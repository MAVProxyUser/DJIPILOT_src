package com.amap.api.mapcore.util;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.model.LatLng;
import java.lang.ref.WeakReference;
import java.util.Hashtable;

public class ea {
    private static boolean a;
    private Hashtable b;
    private WeakReference c;
    private static volatile ea d;

    static {
    }

    private ea() {
        this.b = new Hashtable();
        this.c = null;
    }

    public static ea a() {
    }

    public static void a(int v) {
    }

    private void a(String s) {
    }

    public static void a(boolean z) {
    }

    public void a(Context context0) {
    }

    public void a(LatLng latLng0, String s, String s1) {
        if(!ea.a) {
            this.b.clear();
            return;
        }
        if(latLng0 != null && !TextUtils.isEmpty(s)) {
            StringBuffer stringBuffer0 = new StringBuffer();
            stringBuffer0.append("{");
            stringBuffer0.append("\"lon\":");
            stringBuffer0.append(latLng0.longitude);
            stringBuffer0.append(",");
            stringBuffer0.append("\"lat\":");
            stringBuffer0.append(latLng0.latitude);
            stringBuffer0.append(",");
            stringBuffer0.append("\"title\":");
            stringBuffer0.append("\"");
            stringBuffer0.append(s);
            stringBuffer0.append("\"");
            stringBuffer0.append(",");
            if(TextUtils.isEmpty(s1)) {
                s1 = "";
            }
            stringBuffer0.append("\"snippet\":");
            stringBuffer0.append("\"");
            stringBuffer0.append(s1);
            stringBuffer0.append("\"");
            stringBuffer0.append("}");
            this.a(stringBuffer0.toString());
        }
    }

    public static void b() {
    }

    private void c() {
    }

    private boolean d() {
    }
}

