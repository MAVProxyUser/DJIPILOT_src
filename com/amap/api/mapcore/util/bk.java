package com.amap.api.mapcore.util;

import android.content.Context;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import org.json.JSONException;
import org.json.JSONObject;

public class bk extends bn {
    private String n;
    private Context o;

    public bk() {
    }

    public bk(OfflineMapCity offlineMapCity0, Context context0) {
    }

    public bk(OfflineMapProvince offlineMapProvince0, Context context0) {
        this.n = "";
        this.o = context0;
        this.a = offlineMapProvince0.getProvinceName();
        this.c = offlineMapProvince0.getProvinceCode();
        this.b = offlineMapProvince0.getUrl();
        this.g = offlineMapProvince0.getSize();
        this.e = offlineMapProvince0.getVersion();
        this.i = 1;
        this.l = offlineMapProvince0.getState();
        this.j = offlineMapProvince0.getcompleteCode();
        this.m = offlineMapProvince0.getPinyin();
        this.a();
    }

    public static String a(JSONObject jSONObject0, String s) throws JSONException {
    }

    protected void a() {
    }

    public void a(String s) {
    }

    public String b() {
    }

    public void b(String s) {
    }

    public void c() {
    }
}

