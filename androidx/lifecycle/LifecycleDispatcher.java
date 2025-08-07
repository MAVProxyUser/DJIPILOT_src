package androidx.lifecycle;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

class LifecycleDispatcher {
    static class DispatcherActivityCallback extends EmptyActivityLifecycleCallbacks {
        @Override  // androidx.lifecycle.EmptyActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity0, Bundle bundle0) {
        }

        @Override  // androidx.lifecycle.EmptyActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
        }

        @Override  // androidx.lifecycle.EmptyActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity0) {
        }
    }

    private static AtomicBoolean aqR;

    static {
    }

    static void init(Context context0) {
    }
}

