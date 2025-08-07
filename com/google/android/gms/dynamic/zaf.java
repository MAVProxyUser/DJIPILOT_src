package com.google.android.gms.dynamic;

final class zaf implements zaa {
    private final DeferredLifecycleHelper zarj;

    zaf(DeferredLifecycleHelper deferredLifecycleHelper0) {
    }

    @Override  // com.google.android.gms.dynamic.DeferredLifecycleHelper$zaa
    public final int getState() {
    }

    @Override  // com.google.android.gms.dynamic.DeferredLifecycleHelper$zaa
    public final void zaa(LifecycleDelegate lifecycleDelegate0) {
        DeferredLifecycleHelper.zab(this.zarj).onStart();
    }
}

