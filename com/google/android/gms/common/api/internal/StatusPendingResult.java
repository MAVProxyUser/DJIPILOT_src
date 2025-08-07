package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

public class StatusPendingResult extends BasePendingResult {
    public StatusPendingResult(Looper looper0) {
    }

    public StatusPendingResult(GoogleApiClient googleApiClient0) {
    }

    @Override  // com.google.android.gms.common.api.internal.BasePendingResult
    protected Result createFailedResult(Status status0) {
        return status0;
    }
}

