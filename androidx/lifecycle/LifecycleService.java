package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class LifecycleService extends Service implements LifecycleOwner {
    private final ServiceLifecycleDispatcher arb;

    @Override  // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public void onCreate() {
    }

    @Override  // android.app.Service
    public void onDestroy() {
    }

    @Override  // android.app.Service
    public void onStart(Intent intent0, int v) {
    }

    @Override  // android.app.Service
    public int onStartCommand(Intent intent0, int v, int v1) {
    }
}

