package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.zacd;

public abstract class ResultTransform {
    public final PendingResult createFailedResult(Status status0) {
        return new zacd(status0);
    }

    public Status onFailure(Status status0) {
    }

    public abstract PendingResult onSuccess(Result arg1);
}

