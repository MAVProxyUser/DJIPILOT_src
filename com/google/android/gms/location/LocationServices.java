package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.Api.ClientKey;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl;
import com.google.android.gms.internal.location.zzaf;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.internal.location.zzbk;
import com.google.android.gms.internal.location.zzq;

public class LocationServices {
    public static abstract class zza extends ApiMethodImpl {
        public zza(GoogleApiClient googleApiClient0) {
        }
    }

    public static final Api API;
    private static final AbstractClientBuilder CLIENT_BUILDER;
    private static final ClientKey CLIENT_KEY;
    public static final FusedLocationProviderApi FusedLocationApi;
    public static final GeofencingApi GeofencingApi;
    public static final SettingsApi SettingsApi;

    static {
        LocationServices.CLIENT_KEY = new ClientKey();
        LocationServices.CLIENT_BUILDER = new zzad();
        LocationServices.API = new Api("LocationServices.API", LocationServices.CLIENT_BUILDER, LocationServices.CLIENT_KEY);
        LocationServices.FusedLocationApi = new zzq();
        LocationServices.GeofencingApi = new zzaf();
        LocationServices.SettingsApi = new zzbk();
    }

    public static FusedLocationProviderClient getFusedLocationProviderClient(Activity activity0) {
    }

    public static FusedLocationProviderClient getFusedLocationProviderClient(Context context0) {
    }

    public static GeofencingClient getGeofencingClient(Activity activity0) {
    }

    public static GeofencingClient getGeofencingClient(Context context0) {
        return new GeofencingClient(context0);
    }

    public static SettingsClient getSettingsClient(Activity activity0) {
    }

    public static SettingsClient getSettingsClient(Context context0) {
    }

    public static zzaz zza(GoogleApiClient googleApiClient0) {
    }
}

