package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

public abstract class Lifecycle {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Event extends Enum {
        private static final Event[] $VALUES;
        public static final enum Event ON_ANY;
        public static final enum Event ON_CREATE;
        public static final enum Event ON_DESTROY;
        public static final enum Event ON_PAUSE;
        public static final enum Event ON_RESUME;
        public static final enum Event ON_START;
        public static final enum Event ON_STOP;

        static {
        }

        private Event(String s, int v) {
            super(s, v);
        }

        public static Event valueOf(String s) {
        }

        public static Event[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State CREATED;
        public static final enum State DESTROYED;
        public static final enum State INITIALIZED;
        public static final enum State RESUMED;
        public static final enum State STARTED;
        private static final State[] aqQ;

        static {
        }

        private State(String s, int v) {
        }

        public boolean isAtLeast(State lifecycle$State0) {
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    AtomicReference aqP;

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleObserver arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleObserver arg1);

    public abstract State kB();
}

