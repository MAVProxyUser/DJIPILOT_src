package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class f extends b {
    public f(Context context0, Object object0) {
        super(context0, object0);
    }

    protected CloudItemDetail a(JSONObject jSONObject0) throws JSONException {
    }

    protected void a(CloudItem cloudItem0, JSONObject jSONObject0) {
    }

    @Override  // com.amap.api.services.a.b
    public Map e() {
    }

    protected boolean e(String s) {
        return s == null || (s.equals("")) || (s.equals("[]"));
    }

    @Override  // com.amap.api.services.a.bn
    public boolean j() {
    }

    @Override  // com.amap.api.services.a.bn
    public String k() {
    }
}

