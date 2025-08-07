package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.Api.AnyClientKey;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

public class BaseImplementation {
    public static abstract class ApiMethodImpl extends BasePendingResult implements ResultHolder {
        private final Api mApi;
        private final AnyClientKey mClientKey;

        protected ApiMethodImpl(AnyClientKey api$AnyClientKey0, GoogleApiClient googleApiClient0) {
        }

        protected ApiMethodImpl(Api api0, GoogleApiClient googleApiClient0) {
        }

        protected ApiMethodImpl(CallbackHandler basePendingResult$CallbackHandler0) {
            super(basePendingResult$CallbackHandler0);
            this.mClientKey = null;
            this.mApi = null;
        }

        protected abstract void doExecute(AnyClient arg1) throws RemoteException;

        public final Api getApi() {
            return this.mApi;
        }

        public final AnyClientKey getClientKey() {
        }

        protected void onSetFailedResult(Result result0) {
        }

        public final void run(AnyClient api$AnyClient0) throws DeadObjectException {
        }

        private void setFailedResult(RemoteException remoteException0) {
        }

        @Override  // com.google.android.gms.common.api.internal.BaseImplementation$ResultHolder
        public final void setFailedResult(Status status0) {
        }

        @Override  // com.google.android.gms.common.api.internal.BaseImplementation$ResultHolder
        public void setResult(Object object0) {
        }
    }

    public interface ResultHolder {
        void setFailedResult(Status arg1);

        void setResult(Object arg1);
    }

}

