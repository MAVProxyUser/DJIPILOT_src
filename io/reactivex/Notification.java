package io.reactivex;

import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;

public final class Notification {
    static final Notification nhO;
    final Object value;

    static {
    }

    private Notification(Object object0) {
    }

    public static Notification am(Throwable throwable0) {
        ObjectHelper.requireNonNull(throwable0, "error is null");
        return new Notification(NotificationLite.error(throwable0));
    }

    public static Notification eij() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Notification fD(Object object0) {
        ObjectHelper.requireNonNull(object0, "value is null");
        return new Notification(object0);
    }

    public Throwable getError() {
    }

    public Object getValue() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isOnComplete() {
    }

    public boolean isOnError() {
    }

    public boolean isOnNext() {
        return this.value != null && !NotificationLite.isError(this.value);
    }

    @Override
    public String toString() {
    }
}

