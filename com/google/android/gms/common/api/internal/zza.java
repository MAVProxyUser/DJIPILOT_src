package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.common.zze;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;

public final class zza extends Fragment implements LifecycleFragment {
    private static WeakHashMap zzbe;
    private Map zzbf;
    private int zzbg;
    private Bundle zzbh;

    static {
        zza.zzbe = new WeakHashMap();
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void addCallback(String s, LifecycleCallback lifecycleCallback0) {
        if(!this.zzbf.containsKey(s)) {
            this.zzbf.put(s, lifecycleCallback0);
            if(this.zzbg > 0) {
                new zze(Looper.getMainLooper()).post(new zzb(this, lifecycleCallback0, s));
            }
            return;
        }
        throw new IllegalArgumentException("LifecycleCallback with tag " + s + " already added to this fragment.");
    }

    @Override  // android.app.Fragment
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleFragment
    public final LifecycleCallback getCallbackOrNull(String s, Class class0) {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleFragment
    public final Activity getLifecycleActivity() {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isCreated() {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isStarted() {
        return this.zzbg >= 2;
    }

    @Override  // android.app.Fragment
    public final void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // android.app.Fragment
    public final void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public final void onDestroy() {
    }

    @Override  // android.app.Fragment
    public final void onResume() {
    }

    @Override  // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public final void onStart() {
    }

    @Override  // android.app.Fragment
    public final void onStop() {
    }

    static int zza(zza zza0) {
    }

    public static zza zza(Activity activity0) {
    }

    static Bundle zzb(zza zza0) {
        return zza0.zzbh;
    }
}

