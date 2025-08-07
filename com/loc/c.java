package com.loc;

import android.os.Bundle;
import com.amap.api.fence.DistrictItem;
import com.amap.api.fence.GeoFence;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public final class c {
    private static long a;

    static {
    }

    public static int a(String s, List list0, Bundle bundle0) {
    }

    public static long a() {
    }

    private List a(List list0, float f) {
    }

    public final int b(String s, List list0, Bundle bundle0) {
        long v11;
        float f3;
        String s14;
        String s13;
        String s12;
        int v10;
        long v9;
        int v6;
        String s7;
        ArrayList arrayList2;
        int v4;
        JSONArray jSONArray0;
        int v3;
        long v2;
        float f;
        String s2;
        String s1;
        int v1;
        try {
            JSONObject jSONObject0 = new JSONObject(s);
            int v = jSONObject0.optInt("status", 0);
            v1 = jSONObject0.optInt("infocode", 0);
            s1 = bundle0.getString("customId");
            s2 = bundle0.getString("pendingIntentAction");
            f = bundle0.getFloat("fenceRadius");
            v2 = bundle0.getLong("expiration");
            v3 = bundle0.getInt("activatesAction", 1);
            if(v == 1) {
                jSONArray0 = jSONObject0.optJSONArray("districts");
                if(jSONArray0 != null) {
                    v4 = 0;
                    while(true) {
                    label_12:
                        if(v4 >= jSONArray0.length()) {
                            return v1;
                        }
                        ArrayList arrayList0 = new ArrayList();
                        ArrayList arrayList1 = new ArrayList();
                        GeoFence geoFence0 = new GeoFence();
                        JSONObject jSONObject1 = jSONArray0.getJSONObject(v4);
                        String s3 = jSONObject1.optString("citycode");
                        String s4 = jSONObject1.optString("adcode");
                        String s5 = jSONObject1.optString("name");
                        String s6 = jSONObject1.getString("center");
                        DPoint dPoint0 = new DPoint();
                        if(s6 == null) {
                            arrayList2 = arrayList0;
                            s7 = s5;
                        }
                        else {
                            String[] arr_s = s6.split(",");
                            arrayList2 = arrayList0;
                            s7 = s5;
                            dPoint0.setLatitude(Double.parseDouble(arr_s[1]));
                            dPoint0.setLongitude(Double.parseDouble(arr_s[0]));
                            geoFence0.setCenter(dPoint0);
                        }
                        geoFence0.setCustomId(s1);
                        geoFence0.setPendingIntentAction(s2);
                        geoFence0.setType(3);
                        geoFence0.setRadius(f);
                        geoFence0.setExpiration(v2);
                        geoFence0.setActivatesAction(v3);
                        new StringBuilder().append(c.a());
                        geoFence0.setFenceId("1710882742207");
                        String s8 = jSONObject1.optString("polyline");
                        if(s8 == null) {
                            goto label_107;
                        }
                        else {
                            String[] arr_s1 = s8.split("\\|");
                            int v5 = arr_s1.length;
                            v6 = v3;
                            float f1 = 3.402823E+38f;
                            int v7 = 0;
                            float f2 = 1.401298E-45f;
                            while(v7 < v5) {
                                String s9 = arr_s1[v7];
                                DistrictItem districtItem0 = new DistrictItem();
                                List list1 = new ArrayList();
                                districtItem0.setCitycode(s3);
                                districtItem0.setAdcode(s4);
                                districtItem0.setDistrictName(s7);
                                s7 = s7;
                                String[] arr_s2 = s9.split(";");
                                int v8 = 0;
                                while(v8 < arr_s2.length) {
                                    String[] arr_s3 = arr_s2[v8].split(",");
                                    if(arr_s3.length > 1) {
                                        String s10 = arr_s3[1];
                                        String s11 = arr_s3[0];
                                        v9 = v2;
                                        v10 = v5;
                                        s12 = s3;
                                        list1.add(new DPoint(Double.parseDouble(s10), Double.parseDouble(s11)));
                                    }
                                    else {
                                        v9 = v2;
                                        v10 = v5;
                                        s12 = s3;
                                    }
                                    ++v8;
                                    s3 = s12;
                                    arr_s2 = arr_s2;
                                    v2 = v9;
                                    v5 = v10;
                                }
                                if((((float)list1.size()) > 100.0f)) {
                                    list1 = this.a(list1, 100.0f);
                                }
                                arrayList1.add(list1);
                                districtItem0.setPolyline(list1);
                                arrayList2.add(districtItem0);
                                f2 = Math.max(f2, a.b(dPoint0, list1));
                                f1 = Math.min(f1, a.a(dPoint0, list1));
                                ++v7;
                                s3 = s3;
                                arrayList2 = arrayList2;
                                s1 = s1;
                                arr_s1 = arr_s1;
                                s2 = s2;
                                s4 = s4;
                                f = f;
                                v2 = v2;
                                v5 = v5;
                            }
                            s13 = s1;
                            s14 = s2;
                            f3 = f;
                            v11 = v2;
                            geoFence0.setMaxDis2Center(f2);
                            geoFence0.setMinDis2Center(f1);
                            geoFence0.setDistrictItemList(arrayList2);
                            geoFence0.setPointList(arrayList1);
                            list0.add(geoFence0);
                        }
                        goto label_112;
                    }
                }
            }
            return v1;
        }
        catch(Throwable unused_ex) {
            return 5;
        }
    label_107:
        v6 = v3;
        s13 = s1;
        s14 = s2;
        f3 = f;
        v11 = v2;
    label_112:
        ++v4;
        jSONArray0 = jSONArray0;
        v1 = v1;
        v3 = v6;
        s1 = s13;
        s2 = s14;
        f = f3;
        v2 = v11;
        goto label_12;
    }
}

