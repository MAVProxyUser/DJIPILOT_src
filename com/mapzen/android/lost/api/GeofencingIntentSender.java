package com.mapzen.android.lost.api;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import com.mapzen.android.lost.internal.FusionEngine;
import com.mapzen.android.lost.internal.GeofenceIntentHelper;
import com.mapzen.android.lost.internal.GeofencingApiImpl;
import java.util.ArrayList;

public class GeofencingIntentSender {
    private Context context;
    private FusionEngine iqA;
    private GeofencingApiImpl iqB;
    private GeofenceIntentHelper iqC;

    public GeofencingIntentSender(Context context0, GeofencingApi geofencingApi0) {
    }

    public boolean Wwwwwwww(Intent intent0) {
    }

    public void Wwwwwwwww(Intent intent0) {
    }

    public Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0, Location location0) {
        int v = this.iqC.Wwww(intent0);
        Geofence geofence0 = this.iqB.Cy(v);
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(geofence0);
        Intent intent1 = new Intent();
        intent1.putExtra("com.mapzen.lost.extra.transition", this.iqC.Wwwww(intent0));
        intent1.putExtra("com.mapzen.lost.extra.geofence_list", arrayList0);
        intent1.putExtra("com.mapzen.lost.extra.triggering_location", location0);
        return intent1;
    }
}

