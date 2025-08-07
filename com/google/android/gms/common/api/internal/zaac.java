package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult.StatusListener;
import com.google.android.gms.common.api.Status;

final class zaac implements StatusListener {
    private final BasePendingResult zafm;
    private final zaab zafn;

    zaac(zaab zaab0, BasePendingResult basePendingResult0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult$StatusListener
    public final void onComplete(Status status0) {
        zaab.zaa(this.zafn).remove(this.zafm);
    }
}

