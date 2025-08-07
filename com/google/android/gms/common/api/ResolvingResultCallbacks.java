package com.google.android.gms.common.api;

import android.app.Activity;

public abstract class ResolvingResultCallbacks extends ResultCallbacks {
    private final Activity mActivity;
    private final int zzao;

    protected ResolvingResultCallbacks(Activity activity0, int v) {
    }

    @Override  // com.google.android.gms.common.api.ResultCallbacks
    public final void onFailure(Status status0) {
    }

    @Override  // com.google.android.gms.common.api.ResultCallbacks
    public abstract void onSuccess(Result arg1);

    public abstract void onUnresolvableFailure(Status arg1);
}

