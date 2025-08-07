package com.google.android.gms.common.api;

import com.google.android.gms.common.Feature;

public final class UnsupportedApiCallException extends UnsupportedOperationException {
    private final Feature zzas;

    public UnsupportedApiCallException(Feature feature0) {
    }

    @Override
    public final String getMessage() {
        return "Missing " + this.zzas;
    }
}

