package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zaca extends RegisterListenerMethod {
    private final Builder zakh;

    zaca(Builder registrationMethods$Builder0, ListenerHolder listenerHolder0, Feature[] arr_feature, boolean z) {
        this.zakh = registrationMethods$Builder0;
        super(listenerHolder0, arr_feature, z);
    }

    @Override  // com.google.android.gms.common.api.internal.RegisterListenerMethod
    protected final void registerListener(AnyClient api$AnyClient0, TaskCompletionSource taskCompletionSource0) throws RemoteException {
    }
}

