package com.mapzen.android.lost.api;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;

public interface FusedLocationProviderApi {
    public static final String KEY_LOCATION_CHANGED;

    LocationAvailability Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1);

    Location Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, PendingIntent arg2);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, Location arg2);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, LocationCallback arg2);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, LocationListener arg2);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, LocationRequest arg2, PendingIntent arg3);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, LocationRequest arg2, LocationCallback arg3, Looper arg4);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, LocationRequest arg2, LocationListener arg3);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, LocationRequest arg2, LocationListener arg3, Looper arg4);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, String arg2, String arg3);

    PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, boolean arg2);
}

