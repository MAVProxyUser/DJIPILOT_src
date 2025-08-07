package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class y extends x {
    public y(Context context0, String s) {
        super(context0, s);
    }

    private PoiItem a(JSONObject jSONObject0) throws JSONException {
        if(jSONObject0 == null) {
            return null;
        }
        JSONArray jSONArray0 = jSONObject0.optJSONArray("pois");
        if(jSONArray0 != null && jSONArray0.length() > 0) {
            JSONObject jSONObject1 = jSONArray0.optJSONObject(0);
            return jSONObject1 == null ? null : q.d(jSONObject1);
        }
        return null;
    }

    @Override  // com.amap.api.services.a.a
    public Object a(String s) throws AMapException {
        return this.f(s);
    }

    public PoiItem f(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
    }

    private String l() {
    }
}

