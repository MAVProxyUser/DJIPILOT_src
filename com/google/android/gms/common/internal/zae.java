package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

final class zae extends DialogRedirect {
    private final int val$requestCode;
    private final Intent zaoh;
    private final LifecycleFragment zaoi;

    zae(Intent intent0, LifecycleFragment lifecycleFragment0, int v) {
        this.zaoh = intent0;
        this.zaoi = lifecycleFragment0;
        this.val$requestCode = v;
    }

    @Override  // com.google.android.gms.common.internal.DialogRedirect
    public final void redirect() {
    }
}

