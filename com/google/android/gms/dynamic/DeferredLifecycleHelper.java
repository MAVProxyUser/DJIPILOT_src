package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.LinkedList;

public abstract class DeferredLifecycleHelper {
    interface zaa {
        int getState();

        void zaa(LifecycleDelegate arg1);
    }

    private LifecycleDelegate zarf;
    private Bundle zarg;
    private LinkedList zarh;
    private final OnDelegateCreatedListener zari;

    protected abstract void createDelegate(OnDelegateCreatedListener arg1);

    public LifecycleDelegate getDelegate() {
        return this.zarf;
    }

    protected void handleGooglePlayUnavailable(FrameLayout frameLayout0) {
    }

    public void onCreate(Bundle bundle0) {
    }

    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    public void onDestroy() {
    }

    public void onDestroyView() {
    }

    public void onInflate(Activity activity0, Bundle bundle0, Bundle bundle1) {
    }

    public void onLowMemory() {
        LifecycleDelegate lifecycleDelegate0 = this.zarf;
        if(lifecycleDelegate0 != null) {
            lifecycleDelegate0.onLowMemory();
        }
    }

    public void onPause() {
        LifecycleDelegate lifecycleDelegate0 = this.zarf;
        if(lifecycleDelegate0 != null) {
            lifecycleDelegate0.onPause();
            return;
        }
        this.zal(5);
    }

    public void onResume() {
        this.zaa(null, new zag(this));
    }

    public void onSaveInstanceState(Bundle bundle0) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public static void showGooglePlayUnavailableMessage(FrameLayout frameLayout0) {
    }

    static Bundle zaa(DeferredLifecycleHelper deferredLifecycleHelper0, Bundle bundle0) {
    }

    static LifecycleDelegate zaa(DeferredLifecycleHelper deferredLifecycleHelper0, LifecycleDelegate lifecycleDelegate0) {
    }

    static LinkedList zaa(DeferredLifecycleHelper deferredLifecycleHelper0) {
    }

    private final void zaa(Bundle bundle0, zaa deferredLifecycleHelper$zaa0) {
    }

    static LifecycleDelegate zab(DeferredLifecycleHelper deferredLifecycleHelper0) {
    }

    private final void zal(int v) {
    }
}

