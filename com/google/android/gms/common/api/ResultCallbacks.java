package com.google.android.gms.common.api;

public abstract class ResultCallbacks implements ResultCallback {
    public abstract void onFailure(Status arg1);

    @Override  // com.google.android.gms.common.api.ResultCallback
    public final void onResult(Result result0) {
    }

    public abstract void onSuccess(Result arg1);
}

