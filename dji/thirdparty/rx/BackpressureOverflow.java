package dji.thirdparty.rx;

import dji.thirdparty.rx.exceptions.MissingBackpressureException;

public final class BackpressureOverflow {
    static class DropLatest implements Strategy {
        static final DropLatest INSTANCE;

        static {
        }

        @Override  // dji.thirdparty.rx.BackpressureOverflow$Strategy
        public boolean mayAttemptDrop() {
        }
    }

    static class DropOldest implements Strategy {
        static final DropOldest INSTANCE;

        static {
        }

        @Override  // dji.thirdparty.rx.BackpressureOverflow$Strategy
        public boolean mayAttemptDrop() {
        }
    }

    static class Error implements Strategy {
        static final Error INSTANCE;

        static {
        }

        @Override  // dji.thirdparty.rx.BackpressureOverflow$Strategy
        public boolean mayAttemptDrop() throws MissingBackpressureException {
        }
    }

    public interface Strategy {
        boolean mayAttemptDrop() throws MissingBackpressureException;
    }

    public static final Strategy ON_OVERFLOW_DEFAULT;
    public static final Strategy ON_OVERFLOW_DROP_LATEST;
    public static final Strategy ON_OVERFLOW_DROP_OLDEST;
    public static final Strategy ON_OVERFLOW_ERROR;

    static {
        BackpressureOverflow.ON_OVERFLOW_DEFAULT = Error.INSTANCE;
        BackpressureOverflow.ON_OVERFLOW_ERROR = Error.INSTANCE;
        BackpressureOverflow.ON_OVERFLOW_DROP_OLDEST = DropOldest.INSTANCE;
        BackpressureOverflow.ON_OVERFLOW_DROP_LATEST = DropLatest.INSTANCE;
    }
}

