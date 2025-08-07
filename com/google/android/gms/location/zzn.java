package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.internal.location.zzbd;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zzn extends RegisterListenerMethod {
    private final zzbd zzy;
    private final ListenerHolder zzz;

    zzn(FusedLocationProviderClient fusedLocationProviderClient0, ListenerHolder listenerHolder0, zzbd zzbd0, ListenerHolder listenerHolder1) {
    }

    @Override  // com.google.android.gms.common.api.internal.RegisterListenerMethod
    public final void registerListener(AnyClient api$AnyClient0, TaskCompletionSource taskCompletionSource0) throws RemoteException {
    }
}

