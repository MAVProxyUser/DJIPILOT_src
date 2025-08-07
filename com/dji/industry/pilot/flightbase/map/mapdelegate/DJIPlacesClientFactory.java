package com.dji.industry.pilot.flightbase.map.mapdelegate;

import android.content.Context;
import com.dji.mapkit.core.MapkitOptions.Builder;
import com.dji.mapkit.core.places.DJIPlacesClient;

public class DJIPlacesClientFactory {
    public static DJIPlacesClient Oooooo(Context context0) {
        return MapDelegateFactory.azC() == MapDelegateProvider.GAODE ? new DJIPlacesClient(context0, new Builder().yk(2).bSh()) : new DJIPlacesClient(context0, new Builder().yk(3).bSh());
    }
}

