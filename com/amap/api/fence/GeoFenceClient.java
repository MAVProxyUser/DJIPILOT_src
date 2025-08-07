package com.amap.api.fence;

import android.app.PendingIntent;
import android.content.Context;
import com.amap.api.location.DPoint;
import com.loc.a;
import com.loc.en;
import java.util.List;

public class GeoFenceClient {
    public static final int GEOFENCE_IN;
    public static final int GEOFENCE_OUT;
    public static final int GEOFENCE_STAYED;
    Context a;
    a b;

    public GeoFenceClient(Context context0) {
    }

    public void addGeoFence(DPoint dPoint0, float f, String s) {
    }

    public void addGeoFence(String s, String s1) {
        try {
            this.b.a(s, s1);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "GeoFenceClient", "addGeoFence district");
        }
    }

    public void addGeoFence(String s, String s1, DPoint dPoint0, float f, int v, String s2) {
    }

    public void addGeoFence(String s, String s1, String s2, int v, String s3) {
        try {
            this.b.a(s, s1, s2, v, s3);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "GeoFenceClient", "addGeoFence searche");
        }
    }

    public void addGeoFence(List list0, String s) {
    }

    public PendingIntent createPendingIntent(String s) {
    }

    public List getAllGeoFence() {
    }

    public boolean isPause() {
    }

    public void pauseGeoFence() {
    }

    public void removeGeoFence() {
    }

    public boolean removeGeoFence(GeoFence geoFence0) {
    }

    public void resumeGeoFence() {
    }

    public void setActivateAction(int v) {
        try {
            this.b.a(v);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "GeoFenceClient", "setActivatesAction");
        }
    }

    public void setGeoFenceAble(String s, boolean z) {
        try {
            this.b.a(s, z);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "GeoFenceClient", "setGeoFenceAble");
        }
    }

    public void setGeoFenceListener(GeoFenceListener geoFenceListener0) {
    }
}

