package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.tasks.Task;
import java.util.List;

public class GeofencingClient extends GoogleApi {
    public GeofencingClient(Activity activity0) {
    }

    public GeofencingClient(Context context0) {
    }

    public Task addGeofences(GeofencingRequest geofencingRequest0, PendingIntent pendingIntent0) {
    }

    public Task removeGeofences(PendingIntent pendingIntent0) {
        GoogleApiClient googleApiClient0 = this.asGoogleApiClient();
        return PendingResultUtil.toVoidTask(LocationServices.GeofencingApi.removeGeofences(googleApiClient0, pendingIntent0));
    }

    public Task removeGeofences(List list0) {
    }
}

