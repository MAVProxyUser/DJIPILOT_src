package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map.Entry;
import java.util.Map;
import java.util.WeakHashMap;

public final class zzc extends Fragment implements LifecycleFragment {
    private static WeakHashMap zzbe;
    private Map zzbf;
    private int zzbg;
    private Bundle zzbh;

    static {
        zzc.zzbe = new WeakHashMap();
    }

    public zzc() {
        this.zzbf = new ArrayMap();
        this.zzbg = 0;
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void addCallback(String s, LifecycleCallback lifecycleCallback0) {
    }

    @Override  // androidx.fragment.app.Fragment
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
    }

    @Override  // androidx.fragment.app.Fragment
    public final void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.zzbg = 1;
        this.zzbh = bundle0;
        for(Object object0: this.zzbf.entrySet()) {
            ((LifecycleCallback)((Map.Entry)object0).getValue()).onCreate((bundle0 == null ? null : bundle0.getBundle(((String)((Map.Entry)object0).getKey()))));
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.zzbg = 5;
        for(Object object0: this.zzbf.values()) {
            ((LifecycleCallback)object0).onDestroy();
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public final void onResume() {
    }

    @Override  // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public final void onStart() {
    }

    @Override  // androidx.fragment.app.Fragment
    public final void onStop() {
    }

    static int zza(zzc zzc0) {
    }

    public static zzc zza(FragmentActivity fragmentActivity0) {
    }

    static Bundle zzb(zzc zzc0) {
    }
}

