package com.dji.mapkit.mapbox.offlinemap.utils;

import com.mapbox.mapboxsdk.offline.OfflineRegion.OfflineRegionUpdateMetadataCallback;
import com.mapbox.mapboxsdk.offline.OfflineRegion;
import com.mapbox.mapboxsdk.offline.OfflineRegionStatus;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

public class OfflineMapboxUtils {
    private static final String TAG;
    public static final String heI;
    public static final String heJ;
    public static final String heK;
    private static final String heL;

    static {
    }

    public static final byte[] Uuu(String s, String s1) {
        JSONObject jSONObject0 = new JSONObject();
        try {
            jSONObject0.put(s, s1);
            return jSONObject0.toString().getBytes("UTF-8");
        }
        catch(JSONException jSONException0) {
            jSONException0.printStackTrace();
            return new byte[0];
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            return new byte[0];
        }
    }

    private static final JSONObject Wwwwwwwwwwwwww(OfflineRegion offlineRegion0) throws UnsupportedEncodingException, JSONException {
    }

    public static final String Wwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public static final int Wwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public static final long Wwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s, OfflineRegionUpdateMetadataCallback offlineRegion$OfflineRegionUpdateMetadataCallback0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, OfflineRegionStatus offlineRegionStatus0, OfflineRegionUpdateMetadataCallback offlineRegion$OfflineRegionUpdateMetadataCallback0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s, long v, int v1, OfflineRegionUpdateMetadataCallback offlineRegion$OfflineRegionUpdateMetadataCallback0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s, long v, OfflineRegionUpdateMetadataCallback offlineRegion$OfflineRegionUpdateMetadataCallback0) {
        byte[] arr_b;
        JSONObject jSONObject0 = new JSONObject();
        try {
            jSONObject0.put("FIELD_REGION_NAME", s);
            jSONObject0.put("FIELD_REGION_PACKAGE_SIZE", v);
            arr_b = jSONObject0.toString().getBytes("UTF-8");
        }
        catch(JSONException jSONException0) {
            jSONException0.printStackTrace();
            arr_b = new byte[0];
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            arr_b = new byte[0];
        }
        offlineRegion0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, offlineRegion$OfflineRegionUpdateMetadataCallback0);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s, OfflineRegionUpdateMetadataCallback offlineRegion$OfflineRegionUpdateMetadataCallback0) {
    }
}

