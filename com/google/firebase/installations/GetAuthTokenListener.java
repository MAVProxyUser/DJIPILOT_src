package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

class GetAuthTokenListener implements StateListener {
    private final TaskCompletionSource resultTaskCompletionSource;
    private final Utils utils;

    public GetAuthTokenListener(Utils utils0, TaskCompletionSource taskCompletionSource0) {
    }

    @Override  // com.google.firebase.installations.StateListener
    public boolean onException(PersistedInstallationEntry persistedInstallationEntry0, Exception exception0) {
    }

    @Override  // com.google.firebase.installations.StateListener
    public boolean onStateReached(PersistedInstallationEntry persistedInstallationEntry0) {
    }
}

