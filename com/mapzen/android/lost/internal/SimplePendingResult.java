package com.mapzen.android.lost.internal;

import com.mapzen.android.lost.api.PendingResult;
import com.mapzen.android.lost.api.Result;
import com.mapzen.android.lost.api.ResultCallback;
import com.mapzen.android.lost.api.Status;
import java.util.concurrent.TimeUnit;

public class SimplePendingResult extends PendingResult {
    private boolean isN;
    private SettingsDialogDisplayer isl;

    public SimplePendingResult(boolean z) {
    }

    public Status Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public Result Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultCallback resultCallback0) {
        if(this.isN) {
            resultCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cCR());
        }
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultCallback resultCallback0, long v, TimeUnit timeUnit0) {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public Result cBV() {
    }

    public Status cCQ() {
    }

    private Status cCR() {
        return new Status(0, this.isl);
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public void cancel() {
    }

    @Override  // com.mapzen.android.lost.api.PendingResult
    public boolean isCanceled() {
        return false;
    }
}

