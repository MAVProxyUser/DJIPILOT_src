package com.mapzen.android.lost.internal;

import android.app.PendingIntent;
import com.mapzen.android.lost.api.LocationCallback;
import com.mapzen.android.lost.api.LocationListener;
import com.mapzen.android.lost.api.LocationRequest;
import com.mapzen.android.lost.api.LostApiClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LostRequestManager implements RequestManager {
    private static LostRequestManager isD;
    private Map isE;

    @Override  // com.mapzen.android.lost.internal.RequestManager
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, PendingIntent pendingIntent0) {
    }

    @Override  // com.mapzen.android.lost.internal.RequestManager
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationCallback locationCallback0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0, locationCallback0));
    }

    @Override  // com.mapzen.android.lost.internal.RequestManager
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationListener locationListener0) {
    }

    @Override  // com.mapzen.android.lost.internal.RequestManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, PendingIntent pendingIntent0) {
    }

    @Override  // com.mapzen.android.lost.internal.RequestManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, LocationListener locationListener0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0, locationListener0), locationRequest0);
    }

    private ClientCallbackWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, Object object0) {
        return new ClientCallbackWrapper(lostApiClient0, object0);
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClientCallbackWrapper clientCallbackWrapper0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClientCallbackWrapper clientCallbackWrapper0, LocationRequest locationRequest0) {
        List list0 = (List)this.isE.get(clientCallbackWrapper0);
        if(list0 == null) {
            list0 = new ArrayList();
            this.isE.put(clientCallbackWrapper0, list0);
        }
        list0.add(new LocationRequest(locationRequest0));
    }

    @Override  // com.mapzen.android.lost.internal.RequestManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, LocationCallback locationCallback0) {
    }

    public static LostRequestManager cCK() {
    }

    Map cCL() {
    }
}

