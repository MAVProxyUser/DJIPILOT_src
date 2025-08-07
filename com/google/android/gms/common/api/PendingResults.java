package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.api.internal.BasePendingResult;

public final class PendingResults {
    static final class zaa extends BasePendingResult {
        private final Result zaci;

        public zaa(Result result0) {
            super(Looper.getMainLooper());
            this.zaci = result0;
        }

        @Override  // com.google.android.gms.common.api.internal.BasePendingResult
        public final Result createFailedResult(Status status0) {
        }
    }

    static final class zab extends BasePendingResult {
        private final Result zacj;

        public zab(GoogleApiClient googleApiClient0, Result result0) {
            super(googleApiClient0);
            this.zacj = result0;
        }

        @Override  // com.google.android.gms.common.api.internal.BasePendingResult
        public final Result createFailedResult(Status status0) {
        }
    }

    static final class zac extends BasePendingResult {
        public zac(GoogleApiClient googleApiClient0) {
        }

        @Override  // com.google.android.gms.common.api.internal.BasePendingResult
        public final Result createFailedResult(Status status0) {
        }
    }

    public static PendingResult canceledPendingResult() {
    }

    public static PendingResult canceledPendingResult(Result result0) {
    }

    public static PendingResult immediateFailedResult(Result result0, GoogleApiClient googleApiClient0) {
    }

    public static OptionalPendingResult immediatePendingResult(Result result0) {
    }

    public static OptionalPendingResult immediatePendingResult(Result result0, GoogleApiClient googleApiClient0) {
    }

    public static PendingResult immediatePendingResult(Status status0) {
    }

    public static PendingResult immediatePendingResult(Status status0, GoogleApiClient googleApiClient0) {
    }
}

