package com.google.android.gms.common;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

final class zaa implements Continuation {
    zaa(GoogleApiAvailability googleApiAvailability0) {
    }

    @Override  // com.google.android.gms.tasks.Continuation
    public final Object then(Task task0) throws Exception {
        task0.getResult();
        return null;
    }
}

