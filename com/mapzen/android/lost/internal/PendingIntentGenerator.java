package com.mapzen.android.lost.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

class PendingIntentGenerator {
    private final Context context;

    PendingIntentGenerator(Context context0) {
    }

    PendingIntent cCP() {
        Intent intent0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        return PendingIntent.getActivity(this.context, 0, intent0, 0);
    }
}

