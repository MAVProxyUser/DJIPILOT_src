package androidx.lifecycle;

import androidx.arch.core.internal.FastSafeIterableMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class LifecycleRegistry extends Lifecycle {
    static class ObserverWithState {
        State aqT;
        LifecycleEventObserver ara;

        ObserverWithState(LifecycleObserver lifecycleObserver0, State lifecycle$State0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0, Event lifecycle$Event0) {
            State lifecycle$State0 = LifecycleRegistry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycle$Event0);
            this.aqT = LifecycleRegistry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aqT, lifecycle$State0);
            this.ara.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0, lifecycle$Event0);
            this.aqT = lifecycle$State0;
        }
    }

    private FastSafeIterableMap aqS;
    private State aqT;
    private final WeakReference aqU;
    private int aqV;
    private boolean aqW;
    private boolean aqX;
    private ArrayList aqY;

    public LifecycleRegistry(LifecycleOwner lifecycleOwner0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private static Event Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(State lifecycle$State0) {
    }

    private static Event Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State lifecycle$State0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State lifecycle$State0) {
    }

    private State Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleObserver lifecycleObserver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State lifecycle$State0) {
    }

    static State Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event lifecycle$Event0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State lifecycle$State0) {
    }

    @Override  // androidx.lifecycle.Lifecycle
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleObserver lifecycleObserver0) {
    }

    static State Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State lifecycle$State0, State lifecycle$State1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event lifecycle$Event0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State lifecycle$State0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycle$State0);
    }

    @Override  // androidx.lifecycle.Lifecycle
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleObserver lifecycleObserver0) {
    }

    @Override  // androidx.lifecycle.Lifecycle
    public State kB() {
    }

    private boolean kC() {
    }

    private void kD() {
    }

    public int kE() {
        return this.aqS.size();
    }

    private void sync() {
    }

    class androidx.lifecycle.LifecycleRegistry.1 {
        static final int[] aqO;
        static final int[] aqZ;

        static {
        }
    }

}

