package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.tasks.Task;

public class ActivityRecognitionClient extends GoogleApi {
    public ActivityRecognitionClient(Activity activity0) {
    }

    public ActivityRecognitionClient(Context context0) {
    }

    public Task removeActivityTransitionUpdates(PendingIntent pendingIntent0) {
        GoogleApiClient googleApiClient0 = this.asGoogleApiClient();
        return PendingResultUtil.toVoidTask(ActivityRecognition.ActivityRecognitionApi.zza(googleApiClient0, pendingIntent0));
    }

    public Task removeActivityUpdates(PendingIntent pendingIntent0) {
        GoogleApiClient googleApiClient0 = this.asGoogleApiClient();
        return PendingResultUtil.toVoidTask(ActivityRecognition.ActivityRecognitionApi.removeActivityUpdates(googleApiClient0, pendingIntent0));
    }

    public Task requestActivityTransitionUpdates(ActivityTransitionRequest activityTransitionRequest0, PendingIntent pendingIntent0) {
    }

    public Task requestActivityUpdates(long v, PendingIntent pendingIntent0) {
    }
}

