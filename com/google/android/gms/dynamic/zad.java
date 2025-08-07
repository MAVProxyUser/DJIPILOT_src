package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

final class zad implements zaa {
    private final ViewGroup val$container;
    private final DeferredLifecycleHelper zarj;
    private final Bundle zarl;
    private final FrameLayout zarm;
    private final LayoutInflater zarn;

    zad(DeferredLifecycleHelper deferredLifecycleHelper0, FrameLayout frameLayout0, LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        this.zarj = deferredLifecycleHelper0;
        this.zarm = frameLayout0;
        this.zarn = layoutInflater0;
        this.val$container = viewGroup0;
        this.zarl = bundle0;
        super();
    }

    @Override  // com.google.android.gms.dynamic.DeferredLifecycleHelper$zaa
    public final int getState() {
        return 2;
    }

    @Override  // com.google.android.gms.dynamic.DeferredLifecycleHelper$zaa
    public final void zaa(LifecycleDelegate lifecycleDelegate0) {
    }
}

