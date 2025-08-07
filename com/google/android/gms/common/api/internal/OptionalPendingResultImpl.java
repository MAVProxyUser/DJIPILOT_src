package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.PendingResult.StatusListener;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.TransformedResult;
import java.util.concurrent.TimeUnit;

public final class OptionalPendingResultImpl extends OptionalPendingResult {
    private final BasePendingResult zajq;

    public OptionalPendingResultImpl(PendingResult pendingResult0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final void addStatusListener(StatusListener pendingResult$StatusListener0) {
        this.zajq.addStatusListener(pendingResult$StatusListener0);
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final Result await() {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final Result await(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final void cancel() {
    }

    @Override  // com.google.android.gms.common.api.OptionalPendingResult
    public final Result get() {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final boolean isCanceled() {
    }

    @Override  // com.google.android.gms.common.api.OptionalPendingResult
    public final boolean isDone() {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback resultCallback0) {
        this.zajq.setResultCallback(resultCallback0);
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback resultCallback0, long v, TimeUnit timeUnit0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final TransformedResult then(ResultTransform resultTransform0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final Integer zam() {
    }
}

