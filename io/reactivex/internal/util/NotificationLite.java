package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.io.Serializable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NotificationLite extends Enum {
    static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID;
        final Disposable upstream;

        DisposableNotification(Disposable disposable0) {
            this.upstream = disposable0;
        }

        @Override
        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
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
        }
    }

    static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID;
        final Subscription upstream;

        SubscriptionNotification(Subscription subscription0) {
        }

        @Override
        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    public static final enum NotificationLite COMPLETE;
    private static final NotificationLite[] noF;

    static {
    }

    private NotificationLite(String s, int v) {
        super(s, v);
    }

    public static boolean accept(Object object0, Observer observer0) {
    }

    public static boolean accept(Object object0, Subscriber subscriber0) {
    }

    public static boolean acceptFull(Object object0, Observer observer0) {
    }

    public static boolean acceptFull(Object object0, Subscriber subscriber0) {
        if(object0 == NotificationLite.COMPLETE) {
            subscriber0.onComplete();
            return true;
        }
        if((object0 instanceof ErrorNotification)) {
            subscriber0.onError(((ErrorNotification)object0).e);
            return true;
        }
        if((object0 instanceof SubscriptionNotification)) {
            subscriber0.onSubscribe(((SubscriptionNotification)object0).upstream);
            return false;
        }
        subscriber0.onNext(object0);
        return false;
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
    }

    public static boolean isComplete(Object object0) {
        return object0 == NotificationLite.COMPLETE;
    }

    public static boolean isDisposable(Object object0) {
    }

    public static boolean isError(Object object0) {
        return object0 instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object object0) {
    }

    public static Object next(Object object0) {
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

