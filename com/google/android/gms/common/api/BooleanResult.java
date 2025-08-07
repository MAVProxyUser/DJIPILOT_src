package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.Preconditions;

public class BooleanResult implements Result {
    private final Status mStatus;
    private final boolean zabg;

    public BooleanResult(Status status0, boolean z) {
        this.mStatus = (Status)Preconditions.checkNotNull(status0, "Status must not be null");
        this.zabg = z;
    }

    @Override
    public final boolean equals(Object object0) {
    }

    @Override  // com.google.android.gms.common.api.Result
    public Status getStatus() {
    }

    public boolean getValue() {
        return this.zabg;
    }

    @Override
    public final int hashCode() {
    }
}

