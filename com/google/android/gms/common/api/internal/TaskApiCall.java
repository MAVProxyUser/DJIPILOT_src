package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class TaskApiCall {
    public static class Builder {
        private Feature[] zake;
        private boolean zakl;
        private RemoteCall zakm;

        private Builder() {
        }

        Builder(zaci zaci0) {
        }

        public TaskApiCall build() {
        }

        @Deprecated
        public Builder execute(BiConsumer biConsumer0) {
            this.zakm = new zacj(biConsumer0);
            return this;
        }

        public Builder run(RemoteCall remoteCall0) {
            this.zakm = remoteCall0;
            return this;
        }

        public Builder setAutoResolveMissingFeatures(boolean z) {
        }

        public Builder setFeatures(Feature[] arr_feature) {
        }

        static RemoteCall zaa(Builder taskApiCall$Builder0) {
        }
    }

    private final Feature[] zake;
    private final boolean zakl;

    public TaskApiCall() {
    }

    private TaskApiCall(Feature[] arr_feature, boolean z) {
    }

    TaskApiCall(Feature[] arr_feature, boolean z, zaci zaci0) {
    }

    public static Builder builder() {
    }

    protected abstract void doExecute(AnyClient arg1, TaskCompletionSource arg2) throws RemoteException;

    public boolean shouldAutoResolveMissingFeatures() {
    }

    public final Feature[] zabt() {
    }
}

