package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.exceptions.OnErrorThrowable;
import dji.thirdparty.rx.internal.util.LinkedArrayList;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public final class CachedObservable extends Observable {
    static final class CacheState extends LinkedArrayList implements Observer {
        static final ReplayProducer[] EMPTY;
        final SerialSubscription connection;
        volatile boolean isConnected;
        final NotificationLite nl;
        volatile ReplayProducer[] producers;
        final Observable source;
        boolean sourceDone;

        static {
            CacheState.EMPTY = new ReplayProducer[0];
        }

        public CacheState(Observable observable0, int v) {
        }

        public void addProducer(ReplayProducer cachedObservable$ReplayProducer0) {
        }

        public void connect() {

            class dji.thirdparty.rx.internal.operators.CachedObservable.CacheState.1 extends Subscriber {
                dji.thirdparty.rx.internal.operators.CachedObservable.CacheState.1(CacheState cachedObservable$CacheState0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onCompleted() {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onError(Throwable throwable0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onNext(Object object0) {
                }
            }

        }

        void dispatch() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        public void removeProducer(ReplayProducer cachedObservable$ReplayProducer0) {
        }
    }

    static final class CachedSubscribe extends AtomicBoolean implements OnSubscribe {
        private static final long serialVersionUID;
        final CacheState state;

        public CachedSubscribe(CacheState cachedObservable$CacheState0) {
        }

        public void call(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }

    static final class ReplayProducer extends AtomicLong implements Producer, Subscription {
        final Subscriber child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        boolean emitting;
        int index;
        boolean missed;
        private static final long serialVersionUID;
        final CacheState state;

        public ReplayProducer(Subscriber subscriber0, CacheState cachedObservable$CacheState0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
            return this.get() < 0L;
        }

        public long produced(long v) {
        }

        public void replay() {
            int v8;
            Object object1;
            Object object0;
            int v6;
            int v5;
            int v4;
            Object[] arr_object;
            long v1;
            Subscriber subscriber0;
            NotificationLite notificationLite0;
            int v;
            synchronized(this) {
                v = 1;
                if(this.emitting) {
                    this.missed = true;
                    return;
                }
                this.emitting = true;
            }
            try {
                notificationLite0 = this.state.nl;
                subscriber0 = this.child;
                while(true) {
                label_14:
                    v1 = this.get();
                    int v2 = Long.compare(v1, 0L);
                    if(v2 < 0) {
                        return;
                    }
                    int v3 = this.state.size();
                    if(v3 == 0) {
                        goto label_78;
                    }
                    arr_object = this.currentBuffer;
                    if(arr_object == null) {
                        arr_object = this.state.head();
                        this.currentBuffer = arr_object;
                    }
                    v4 = arr_object.length - 1;
                    v5 = this.index;
                    v6 = this.currentIndexInBuffer;
                    if(v2 != 0) {
                        goto label_37;
                    }
                    object0 = arr_object[v6];
                    if(!notificationLite0.isCompleted(object0)) {
                        goto label_33;
                    }
                    subscriber0.onCompleted();
                    break;
                }
            }
            catch(Throwable throwable1) {
                v = 0;
                goto label_99;
            }
            try {
                this.unsubscribe();
            }
            catch(Throwable throwable1) {
                goto label_99;
            }
            return;
            try {
            label_33:
                if(!notificationLite0.isError(object0)) {
                    goto label_78;
                }
                subscriber0.onError(notificationLite0.getError(object0));
            }
            catch(Throwable throwable1) {
                v = 0;
                goto label_99;
            }
            try {
                this.unsubscribe();
            }
            catch(Throwable throwable1) {
                goto label_99;
            }
            return;
        label_37:
            if(v2 <= 0) {
                goto label_78;
            }
            int v7 = 0;
            while(v5 < v3 && v1 > 0L) {
                try {
                    if(subscriber0.isUnsubscribed()) {
                        return;
                    }
                    if(v6 == v4) {
                        arr_object = (Object[])arr_object[v4];
                        v6 = 0;
                    }
                    object1 = arr_object[v6];
                }
                catch(Throwable throwable1) {
                    v = 0;
                    goto label_99;
                }
                try {
                    boolean z = notificationLite0.accept(subscriber0, object1);
                }
                catch(Throwable throwable2) {
                    v8 = 0;
                    goto label_57;
                }
                if(z) {
                    try {
                        this.unsubscribe();
                        return;
                    }
                    catch(Throwable throwable2) {
                    }
                    v8 = 1;
                    try {
                    label_57:
                        Exceptions.throwIfFatal(throwable2);
                        goto label_62;
                    }
                    catch(Throwable throwable1) {
                    }
                    v = v8;
                    goto label_99;
                    try {
                    label_62:
                        this.unsubscribe();
                        if(!notificationLite0.isError(object1) && !notificationLite0.isCompleted(object1)) {
                            subscriber0.onError(OnErrorThrowable.addValueAsLastCause(throwable2, notificationLite0.getValue(object1)));
                        }
                    }
                    catch(Throwable throwable1) {
                        goto label_99;
                    }
                    return;
                }
                ++v6;
                ++v5;
                --v1;
                ++v7;
            }
            try {
                if(subscriber0.isUnsubscribed()) {
                    return;
                }
                this.index = v5;
                this.currentIndexInBuffer = v6;
                this.currentBuffer = arr_object;
                this.produced(((long)v7));
            label_78:
                __monitor_enter(this);
                goto label_83;
            }
            catch(Throwable throwable1) {
            }
            v = 0;
            goto label_99;
            try {
            label_83:
                if(this.missed) {
                    goto label_87;
                }
                this.emitting = false;
            }
            catch(Throwable throwable3) {
                goto label_91;
            }
            try {
                __monitor_exit(this);
            }
            catch(Throwable throwable3) {
                goto label_92;
            }
            return;
            try {
            label_87:
                this.missed = false;
                __monitor_exit(this);
                goto label_14;
            }
            catch(Throwable throwable3) {
            }
        label_91:
            v = 0;
            try {
            label_92:
                __monitor_exit(this);
                throw throwable3;
            }
            catch(Throwable throwable3) {
            }
            goto label_92;
            try {
                throw throwable3;
            }
            catch(Throwable throwable1) {
            }
        label_99:
            if(v == 0) {
                synchronized(this) {
                    this.emitting = false;
                }
            }
            throw throwable1;
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    private final CacheState state;

    private CachedObservable(OnSubscribe observable$OnSubscribe0, CacheState cachedObservable$CacheState0) {
        super(observable$OnSubscribe0);
        this.state = cachedObservable$CacheState0;
    }

    public static CachedObservable from(Observable observable0) {
    }

    public static CachedObservable from(Observable observable0, int v) {
    }

    boolean hasObservers() {
    }

    boolean isConnected() {
    }
}

