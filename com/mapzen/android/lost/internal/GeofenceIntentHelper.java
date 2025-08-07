package com.mapzen.android.lost.internal;

import android.content.Intent;
import android.os.Bundle;

public class GeofenceIntentHelper {
    public static final String irK;

    public int Wwww(Intent intent0) {
    }

    public int Wwwww(Intent intent0) {
        Bundle bundle0 = intent0.getExtras();
        if(bundle0.containsKey("entering")) {
            return bundle0.getBoolean("entering") ? 1 : 2;
        }
        return 4;
    }
}

