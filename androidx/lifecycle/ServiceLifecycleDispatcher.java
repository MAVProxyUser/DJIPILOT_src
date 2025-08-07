package androidx.lifecycle;

import android.os.Handler;

public class ServiceLifecycleDispatcher {
    static class DispatchRunnable implements Runnable {
        private final LifecycleRegistry arD;
        final Event arN;
        private boolean arO;

        DispatchRunnable(LifecycleRegistry lifecycleRegistry0, Event lifecycle$Event0) {
        }

        @Override
        public void run() {
            if(!this.arO) {
                this.arD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.arN);
                this.arO = true;
            }
        }
    }

    private final LifecycleRegistry arD;
    private DispatchRunnable arM;
    private final Handler mHandler;

    public ServiceLifecycleDispatcher(LifecycleOwner lifecycleOwner0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event lifecycle$Event0) {
    }

    public Lifecycle getLifecycle() {
    }

    public void kT() {
    }

    public void kU() {
    }

    public void kV() {
    }

    public void kW() {
    }
}

