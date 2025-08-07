package dji.thirdparty.rx.exceptions;

import java.util.Set;

public final class OnErrorThrowable extends RuntimeException {
    public static class OnNextValue extends RuntimeException {
        static final class Primitives {
            static final Set INSTANCE;

            static {
            }

            private static Set create() {
            }
        }

        private static final long serialVersionUID;
        private final Object value;

        public OnNextValue(Object object0) {
        }

        public Object getValue() {
        }

        static String renderValue(Object object0) {
        }
    }

    private final boolean hasValue;
    private static final long serialVersionUID;
    private final Object value;

    private OnErrorThrowable(Throwable throwable0) {
    }

    private OnErrorThrowable(Throwable throwable0, Object object0) {
    }

    public static Throwable addValueAsLastCause(Throwable throwable0, Object object0) {
    }

    public static OnErrorThrowable from(Throwable throwable0) {
    }

    public Object getValue() {
    }

    public boolean isValueNull() {
    }
}

