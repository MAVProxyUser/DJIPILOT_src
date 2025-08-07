package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.List;

public final class Batch extends BasePendingResult {
    public static final class Builder {
        private List zabe;
        private GoogleApiClient zabf;

        public Builder(GoogleApiClient googleApiClient0) {
        }

        public final BatchResultToken add(PendingResult pendingResult0) {
            BatchResultToken batchResultToken0 = new BatchResultToken(this.zabe.size());
            this.zabe.add(pendingResult0);
            return batchResultToken0;
        }

        public final Batch build() {
        }
    }

    private final Object mLock;
    private int zaaz;
    private boolean zaba;
    private boolean zabb;
    private final PendingResult[] zabc;

    private Batch(List list0, GoogleApiClient googleApiClient0) {
    }

    Batch(List list0, GoogleApiClient googleApiClient0, zaa zaa0) {
        this(list0, googleApiClient0);
    }

    @Override  // com.google.android.gms.common.api.internal.BasePendingResult
    public final void cancel() {
        super.cancel();
        PendingResult[] arr_pendingResult = this.zabc;
        for(int v = 0; v < arr_pendingResult.length; ++v) {
            arr_pendingResult[v].cancel();
        }
    }

    public final BatchResult createFailedResult(Status status0) {
    }

    @Override  // com.google.android.gms.common.api.internal.BasePendingResult
    public final Result createFailedResult(Status status0) {
    }

    static Object zaa(Batch batch0) {
    }

    static boolean zaa(Batch batch0, boolean z) {
    }

    static int zab(Batch batch0) {
    }

    static boolean zab(Batch batch0, boolean z) {
        batch0.zaba = true;
        return true;
    }

    static int zac(Batch batch0) {
    }

    static boolean zad(Batch batch0) {
    }

    static void zae(Batch batch0) {
        batch0.super.cancel();
    }

    static boolean zaf(Batch batch0) {
    }

    static PendingResult[] zag(Batch batch0) {
    }
}

