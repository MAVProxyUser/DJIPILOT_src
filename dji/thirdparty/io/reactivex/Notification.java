package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;

public final class Notification {
    static final Notification COMPLETE;
    final Object value;

    static {
        Notification.COMPLETE = new Notification(null);
    }

    private Notification(Object object0) {
    }

    public static Notification createOnComplete() {
    }

    public static Notification createOnError(Throwable throwable0) {
    }

    public static Notification createOnNext(Object object0) {
        ObjectHelper.requireNonNull(object0, "value is null");
        return new Notification(object0);
    }

    @Override
    public boolean equals(Object object0) {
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
    }

    @Override
    public String toString() {
    }
}

