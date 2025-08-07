package com.amap.api.mapcore.util;

import android.content.Context;
import com.amap.api.maps.AMapException;
import java.util.Map;
import org.json.JSONObject;

public abstract class by {
    protected Object a;
    protected int b;
    protected Context c;

    public by(Context context0, Object object0) {
    }

    private void a(Context context0, Object object0) {
        this.c = context0;
        this.a = object0;
    }

    protected abstract String a();

    protected abstract JSONObject a(a arg1);

    protected abstract Object b(JSONObject arg1) throws AMapException;

    protected abstract Map b();

    public Object c() throws AMapException {
        return this.a == null ? null : this.d();
    }

    protected Object d() throws AMapException {
    }
}

