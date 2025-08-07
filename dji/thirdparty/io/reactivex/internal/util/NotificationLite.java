package dji.thirdparty.io.reactivex.internal.util;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.io.Serializable;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NotificationLite extends Enum {
    static final class DisposableNotification implements Serializable {
        final Disposable d;
        private static final long serialVersionUID;

        DisposableNotification(Disposable disposable0) {
        }

        @Override
        public String toString() {
        }
    }

    static final class ErrorNotification implements Serializable {
        final Throwable e;
        private static final long serialVersionUID;

        ErrorNotification(Throwable throwable0) {
        }

        @Override
        public boolean equals(Object object0) {
            return (object0 instanceof ErrorNotification) ? ObjectHelper.equals(this.e, ((ErrorNotification)object0).e) : false;
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    static final class SubscriptionNotification implements Serializable {
        final Subscription s;
        private static final long serialVersionUID;

        SubscriptionNotification(Subscription subscription0) {
        }

        @Override
        public String toString() {
            return "NotificationLite.Subscription[" + this.s + "]";
        }
    }

    private static final NotificationLite[] $VALUES;
    public static final enum NotificationLite COMPLETE;

    static {
    }

    private NotificationLite(String s, int v) {
    }

    public static boolean accept(Object object0, Observer observer0) {
        if(object0 == NotificationLite.COMPLETE) {
            observer0.onComplete();
            return true;
        }
        if((object0 instanceof ErrorNotification)) {
            observer0.onError(((ErrorNotification)object0).e);
            return true;
        }
        observer0.onNext(object0);
        return false;
    }

    public static boolean accept(Object object0, Subscriber subscriber0) {
    }

    public static boolean acceptFull(Object object0, Observer observer0) {
    }

    public static boolean acceptFull(Object object0, Subscriber subscriber0) {
    }

    public static Object complete() {
    }

    public static Object disposable(Disposable disposable0) {
    }

    public static Object error(Throwable throwable0) {
    }

    public static Disposable getDisposable(Object object0) {
    }

    public static Throwable getError(Object object0) {
    }

    public static Subscription getSubscription(Object object0) {
    }

    public static Object getValue(Object object0) {
        return object0;
    }

    public static boolean isComplete(Object object0) {
    }

    public static boolean isDisposable(Object object0) {
    }

    public static boolean isError(Object object0) {
    }

    public static boolean isSubscription(Object object0) {
    }

    public static Object next(Object object0) {
        return object0;
    }

    public static Object subscription(Subscription subscription0) {
    }

    @Override
    public String toString() {
    }

    public static NotificationLite valueOf(String s) {
    }

    public static NotificationLite[] values() {
    }
}

