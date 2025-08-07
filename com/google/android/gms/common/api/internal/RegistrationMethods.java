package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;

public class RegistrationMethods {
    public static class Builder {
        private boolean zajw;
        private RemoteCall zakb;
        private RemoteCall zakc;
        private ListenerHolder zakd;
        private Feature[] zake;

        private Builder() {
        }

        Builder(zabx zabx0) {
        }

        public RegistrationMethods build() {
        }

        public Builder register(RemoteCall remoteCall0) {
        }

        public Builder register(BiConsumer biConsumer0) {
        }

        public Builder setAutoResolveMissingFeatures(boolean z) {
        }

        public Builder setFeatures(Feature[] arr_feature) {
        }

        public Builder unregister(RemoteCall remoteCall0) {
        }

        public Builder unregister(BiConsumer biConsumer0) {
        }

        public Builder withHolder(ListenerHolder listenerHolder0) {
        }

        static RemoteCall zaa(Builder registrationMethods$Builder0) {
        }

        final void zaa(AnyClient api$AnyClient0, TaskCompletionSource taskCompletionSource0) throws RemoteException {
        }
    }

    public final RegisterListenerMethod zajz;
    public final UnregisterListenerMethod zaka;

    private RegistrationMethods(RegisterListenerMethod registerListenerMethod0, UnregisterListenerMethod unregisterListenerMethod0) {
    }

    RegistrationMethods(RegisterListenerMethod registerListenerMethod0, UnregisterListenerMethod unregisterListenerMethod0, zabx zabx0) {
    }

    public static Builder builder() {
    }
}

