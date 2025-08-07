package com.google.android.gms.common.api.internal;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public final class zaa extends ActivityLifecycleObserver {
    static class com.google.android.gms.common.api.internal.zaa.zaa extends LifecycleCallback {
        private List zacm;

        private com.google.android.gms.common.api.internal.zaa.zaa(LifecycleFragment lifecycleFragment0) {
        }

        @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
        public void onStop() {
            synchronized(this) {
                List list0 = this.zacm;
                this.zacm = new ArrayList();
            }
            for(Object object0: list0) {
                ((Runnable)object0).run();
            }
        }

        private static com.google.android.gms.common.api.internal.zaa.zaa zaa(Activity activity0) {
            synchronized(activity0) {
                LifecycleFragment lifecycleFragment0 = com.google.android.gms.common.api.internal.zaa.zaa.getFragment(activity0);
                com.google.android.gms.common.api.internal.zaa.zaa zaa$zaa0 = (com.google.android.gms.common.api.internal.zaa.zaa)lifecycleFragment0.getCallbackOrNull("LifecycleObserverOnStop", com.google.android.gms.common.api.internal.zaa.zaa.class);
                if(zaa$zaa0 == null) {
                    zaa$zaa0 = new com.google.android.gms.common.api.internal.zaa.zaa(lifecycleFragment0);
                }
                return zaa$zaa0;
            }
        }

        static void zaa(com.google.android.gms.common.api.internal.zaa.zaa zaa$zaa0, Runnable runnable0) {
        }

        private final void zaa(Runnable runnable0) {
        }

        static com.google.android.gms.common.api.internal.zaa.zaa zab(Activity activity0) {
        }
    }

    private final WeakReference zacl;

    public zaa(Activity activity0) {
    }

    private zaa(com.google.android.gms.common.api.internal.zaa.zaa zaa$zaa0) {
    }

    @Override  // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    public final ActivityLifecycleObserver onStopCallOnce(Runnable runnable0) {
    }
}

