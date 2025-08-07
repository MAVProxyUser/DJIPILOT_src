package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

public class DataHolderResult implements Releasable, Result {
    protected final DataHolder mDataHolder;
    protected final Status mStatus;

    protected DataHolderResult(DataHolder dataHolder0) {
    }

    protected DataHolderResult(DataHolder dataHolder0, Status status0) {
    }

    @Override  // com.google.android.gms.common.api.Result
    public Status getStatus() {
    }

    @Override  // com.google.android.gms.common.api.Releasable
    public void release() {
    }
}

