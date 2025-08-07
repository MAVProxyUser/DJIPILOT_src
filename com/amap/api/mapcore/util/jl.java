package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class jl {
    private gm a;

    public jl(String s) {
    }

    private static gm a(JSONObject jSONObject0) {
    }

    private List a(JSONArray jSONArray0) {
        if(jSONArray0.length() == 0) {
            return new ArrayList();
        }
        List list0 = new ArrayList();
        for(int v = 0; v < jSONArray0.length(); ++v) {
            gm gm0 = null;
            try {
                gm0 = jl.a(jSONArray0.getJSONObject(v));
            }
            catch(JSONException unused_ex) {
            }
            if(gm0 != null) {
                list0.add(gm0);
            }
        }
        return list0;
    }

    private JSONArray a(List list0) {
    }

    private static JSONObject a(gm gm0) {
        JSONObject jSONObject0 = new JSONObject();
        try {
            jSONObject0.put("a", gm0.a());
            jSONObject0.put("b", gm0.b());
            jSONObject0.put("c", gm0.c());
            JSONArray jSONArray0 = new JSONArray();
            for(int v = 0; gm0.g() != null && v < gm0.g().length; ++v) {
                jSONArray0.put(gm0.g()[v]);
            }
            jSONObject0.put("d", jSONArray0);
        }
        catch(JSONException jSONException0) {
            jSONException0.printStackTrace();
        }
        return jSONObject0;
    }

    public final List a(Context context0) {
    }

    public final void a(Context context0, gm gm0) {
    }
}

