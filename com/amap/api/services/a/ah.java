package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class ah extends a {
    private String i;

    public ah(Context context0, String s) {
        super(context0, s);
        this.i = s;
    }

    @Override  // com.amap.api.services.a.a
    protected Object a(String s) throws AMapException {
    }

    protected String b(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.a.a
    public Map d() {
        byte[] arr_b1;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("channel=open_api");
        stringBuilder0.append("&flag=1");
        stringBuilder0.append("&address=" + URLEncoder.encode(this.i));
        stringBuilder0.append("&sign=");
        Locale locale0 = Locale.US;
        stringBuilder0.append(bo.a(("open_api1" + this.i + "@" + "8UbJH6N2szojnTHONAWzB6K7N1kaj7Y0iUMarxac")).toUpperCase(locale0));
        stringBuilder0.append("&output=json");
        try {
            byte[] arr_b = "Yaynpa84IKOfasFx".getBytes("utf-8");
            arr_b1 = ap.a(stringBuilder0.toString().getBytes("utf-8"), arr_b);
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            j.a(unsupportedEncodingException0, "ShareUrlSearchHandler", "getParams");
            arr_b1 = null;
        }
        Map map0 = new HashMap();
        map0.put("ent", "2");
        map0.put("in", bl.b(arr_b1));
        map0.put("keyt", "openapi");
        return map0;
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
    }
}

