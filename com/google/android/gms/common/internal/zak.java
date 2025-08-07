package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;

final class zak implements ResultConverter {
    private final Response zaoz;

    zak(Response response0) {
        this.zaoz = response0;
        super();
    }

    @Override  // com.google.android.gms.common.internal.PendingResultUtil$ResultConverter
    public final Object convert(Result result0) {
        this.zaoz.setResult(result0);
        return this.zaoz;
    }
}

