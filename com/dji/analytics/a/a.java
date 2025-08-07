package com.dji.analytics.a;

import java.util.HashMap;
import java.util.Set;

public class a {
    private HashMap a;
    private String b;

    public a(String s, HashMap hashMap0, boolean z) {
    }

    public a(byte[] arr_b) {
        this.a = new HashMap();
        this.b = "";
        this.a = this.Wwwwwwwwwwww(arr_b);
    }

    private HashMap Wwwwwwwwwwww(byte[] arr_b) {
    }

    private String a(String s) {
    }

    public HashMap a() {
    }

    public String b() {
        return this.b;
    }

    public byte[] c() {
    }

    public void d() {
    }

    public void e() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        Set set0 = this.a.keySet();
        stringBuilder0.append("{");
        for(Object object0: set0) {
            stringBuilder0.append("{");
            stringBuilder0.append(((String)object0));
            stringBuilder0.append(":");
            stringBuilder0.append(this.a.get(((String)object0)));
            stringBuilder0.append("},");
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }
}

