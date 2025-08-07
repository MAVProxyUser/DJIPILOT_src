package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import java.util.Map;

public abstract class a extends bn {
    protected Object a;
    protected int b;
    protected String c;
    protected Context d;
    protected String e;
    private int i;

    public a(Context context0, Object object0) {
    }

    private void a(Context context0, Object object0) {
    }

    protected abstract Object a(String arg1) throws AMapException;

    protected Object a(byte[] arr_b) throws AMapException {
    }

    public String a() {
    }

    protected byte[] a(int v, dd dd0, bn bn0) throws bf {
    }

    private Object b(byte[] arr_b) throws AMapException {
    }

    public String b() {
        String s = this.k();
        if(s != null) {
            int v = s.indexOf(".com/");
            int v1 = s.indexOf("?");
            return v1 == -1 ? s.substring(v + 5) : s.substring(v + 5, v1);
        }
        return null;
    }

    public Object c() throws AMapException {
    }

    @Override  // com.amap.api.services.a.de
    public Map d() {
        return null;
    }

    @Override  // com.amap.api.services.a.de
    public Map e() {
    }

    protected Object f() {
    }

    private Object g() throws AMapException {
    }
}

