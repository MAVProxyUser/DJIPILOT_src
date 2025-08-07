package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Notification.Kind;
import dji.thirdparty.rx.Observer;
import java.io.Serializable;

public final class NotificationLite {
    static class OnErrorSentinel implements Serializable {
        final Throwable e;
        private static final long serialVersionUID;

        public OnErrorSentinel(Throwable throwable0) {
        }

        @Override
        public String toString() {
        }
    }

    private static final NotificationLite INSTANCE;
    private static final Object ON_COMPLETED_SENTINEL;
    private static final Object ON_NEXT_NULL_SENTINEL;

    static {
        NotificationLite.INSTANCE = new NotificationLite();
        NotificationLite.ON_COMPLETED_SENTINEL = new Serializable() {
            private static final long serialVersionUID;

            @Override
            public String toString() {
            }
        };
        NotificationLite.ON_NEXT_NULL_SENTINEL = new Serializable() {
            private static final long serialVersionUID;

            @Override
            public String toString() {
            }
        };
    }

    public boolean accept(Observer observer0, Object object0) {
        if(object0 == NotificationLite.ON_COMPLETED_SENTINEL) {
            observer0.onCompleted();
            return true;
        }
        if(object0 == NotificationLite.ON_NEXT_NULL_SENTINEL) {
            observer0.onNext(null);
            return false;
        }
        if(object0 != null) {
            if(object0.getClass() == OnErrorSentinel.class) {
                observer0.onError(((OnErrorSentinel)object0).e);
                return true;
            }
            observer0.onNext(object0);
            return false;
        }
        throw new IllegalArgumentException("The lite notification can not be null");
    }

    public Object completed() {
    }

    public Object error(Throwable throwable0) {
        return new OnErrorSentinel(throwable0);
    }

    public Throwable getError(Object object0) {
    }

    public Object getValue(Object object0) {
    }

    public static NotificationLite instance() {
    }

    public boolean isCompleted(Object object0) {
    }

    public boolean isError(Object object0) {
    }

    public boolean isNext(Object object0) {
    }

    public boolean isNull(Object object0) {
    }

    public Kind kind(Object object0) {
    }

    public Object next(Object object0) {
    }
}

