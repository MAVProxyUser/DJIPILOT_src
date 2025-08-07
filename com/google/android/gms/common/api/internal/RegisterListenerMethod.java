package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class RegisterListenerMethod {
    private final ListenerHolder zaju;
    private final Feature[] zajv;
    private final boolean zajw;

    protected RegisterListenerMethod(ListenerHolder listenerHolder0) {
        this.zaju = listenerHolder0;
        this.zajv = null;
        this.zajw = false;
    }

    protected RegisterListenerMethod(ListenerHolder listenerHolder0, Feature[] arr_feature, boolean z) {
    }

    public void clearListener() {
        this.zaju.clear();
    }

    public ListenerKey getListenerKey() {
        return this.zaju.getListenerKey();
    }

    public Feature[] getRequiredFeatures() {
    }

    protected abstract void registerListener(AnyClient arg1, TaskCompletionSource arg2) throws RemoteException;

    public final boolean shouldAutoResolveMissingFeatures() {
    }
}

