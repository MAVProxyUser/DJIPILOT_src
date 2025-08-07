package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public class zabu extends zal {
    private TaskCompletionSource zajp;

    private zabu(LifecycleFragment lifecycleFragment0) {
        super(lifecycleFragment0);
        this.zajp = new TaskCompletionSource();
        this.mLifecycleFragment.addCallback("GmsAvailabilityHelper", this);
    }

    public final Task getTask() {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onDestroy() {
    }

    @Override  // com.google.android.gms.common.api.internal.zal
    protected final void zaa(ConnectionResult connectionResult0, int v) {
    }

    public static zabu zac(Activity activity0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zal
    protected final void zao() {
        int v = this.zacd.isGooglePlayServicesAvailable(this.mLifecycleFragment.getLifecycleActivity());
        if(v == 0) {
            this.zajp.setResult(null);
            return;
        }
        if(!this.zajp.getTask().isComplete()) {
            this.zab(new ConnectionResult(v, null), 0);
        }
    }
}

