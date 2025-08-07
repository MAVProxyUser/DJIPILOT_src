package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.Api.ClientKey;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl;

public class ActivityRecognition {
    public static abstract class zza extends ApiMethodImpl {
        public zza(GoogleApiClient googleApiClient0) {
            super(ActivityRecognition.API, googleApiClient0);
        }
    }

    public static final Api API;
    public static final ActivityRecognitionApi ActivityRecognitionApi;
    private static final AbstractClientBuilder CLIENT_BUILDER;
    private static final ClientKey CLIENT_KEY;
    public static final String CLIENT_NAME;

    static {
    }

    public static ActivityRecognitionClient getClient(Activity activity0) {
        return new ActivityRecognitionClient(activity0);
    }

    public static ActivityRecognitionClient getClient(Context context0) {
    }
}

