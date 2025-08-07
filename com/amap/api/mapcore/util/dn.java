package com.amap.api.mapcore.util;

import android.content.Context;
import com.autonavi.base.ae.gmap.style.StyleElement;
import com.autonavi.base.ae.gmap.style.StyleItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class dn {
    List a;
    private int b;
    private int c;
    private static final int[] d;

    static {
    }

    public dn(Context context0) {
        this.b = 0;
        this.c = -1;
        this.a = null;
    }

    public static int a(String s) {
    }

    public static dk a(byte[] arr_b) {
    }

    private StyleElement a(Map map0, int v, int v1, dj dj0) {
        StyleItem styleItem0 = (StyleItem)map0.get(Integer.valueOf(v));
        if(styleItem0 == null) {
            styleItem0 = new StyleItem(dj0.c);
            styleItem0.mainKey = dj0.a;
            styleItem0.subKey = dj0.b;
            map0.put(Integer.valueOf(v), styleItem0);
        }
        StyleElement styleElement0 = styleItem0.get(v1);
        if(styleElement0 == null) {
            styleElement0 = new StyleElement();
            styleElement0.styleElementType = v1;
            styleItem0.put(v1, styleElement0);
        }
        return styleElement0;
    }

    public static String a(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    private List a(String s, String s1) {
        List list0 = new ArrayList();
        for(Object object0: this.a) {
            dj dj0 = (dj)object0;
            if(dj0 == null) {
                continue;
            }
            if(dj0.e != null && (dj0.e.equals(s1))) {
                list0.add(dj0);
                continue;
            }
            if(dj0.e == null || !dj0.e.equals(s) || dj0.f == null || !dj0.f.contains(s1)) {
                continue;
            }
            list0.add(dj0);
        }
        return list0;
    }

    private void a(do do0, byte[] arr_b, boolean z) {
        int v;
        dk dk0 = dn.a(arr_b);
        if(dk0 != null && dk0.a() != null) {
            try {
                JSONObject jSONObject0 = new JSONObject(dk0.a());
                JSONArray jSONArray0 = jSONObject0.names();
                v = 0;
                while(true) {
                label_5:
                    if(v >= jSONArray0.length()) {
                        return;
                    }
                    String s = jSONArray0.getString(v);
                    if(s == null || !s.trim().equals("sdkTextures")) {
                        if(s != null && (s.trim().equals("background"))) {
                            this.b = dn.a(("#" + jSONObject0.optString("background")));
                        }
                        else {
                            JSONObject jSONObject1 = jSONObject0.optJSONObject(s);
                            if(jSONObject1 != null) {
                                this.a(s, do0.a(), jSONObject1, z);
                            }
                        }
                    }
                    break;
                }
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
                return;
            }
            ++v;
            goto label_5;
        }
    }

    private void a(String s, String s1, Map map0, JSONObject jSONObject0, boolean z) throws JSONException {
    }

    private void a(String s, Map map0, JSONObject jSONObject0, boolean z) throws JSONException {
    }

    private void a(Map map0, JSONObject jSONObject0, int v, int v1, dj dj0) throws JSONException {
    }

    private void a(Map map0, JSONObject jSONObject0, String s, int v, dj dj0) {
    }

    private void a(Map map0, JSONObject jSONObject0, String s, String s1, int v, dj dj0) {
    }

    private void a(Map map0, JSONObject jSONObject0, String s, String[] arr_s, int v) throws JSONException {
    }

    private void a(JSONArray jSONArray0, String s, String s1, String s2, List list0) {
    }

    private boolean a(Map map0, byte[] arr_b) {
    }

    public int a() {
    }

    public do a(String s, boolean z) {
    }

    public do a(byte[] arr_b, boolean z) {
    }

    public void a(int v) {
        this.c = v;
    }

    protected void a(do do0) {
    }

    private List b() {
    }

    public do b(String s, boolean z) {
    }

    public do b(byte[] arr_b, boolean z) {
    }
}

