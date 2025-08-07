package dji.thirdparty.rx.observers;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.exceptions.OnErrorThrowable;
import dji.thirdparty.rx.internal.operators.NotificationLite;

public class SerializedObserver implements Observer {
    static final class FastList {
        Object[] array;
        int size;

        public void add(Object object0) {
        }
    }

    private static final int MAX_DRAIN_ITERATION;
    private final Observer actual;
    private boolean emitting;
    private final NotificationLite nl;
    private FastList queue;
    private volatile boolean terminated;

    public SerializedObserver(Observer observer0) {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
        if(this.terminated) {
            return;
        }
        synchronized(this) {
            if(this.terminated) {
                return;
            }
            this.terminated = true;
            if(this.emitting) {
                FastList serializedObserver$FastList0 = this.queue;
                if(serializedObserver$FastList0 == null) {
                    serializedObserver$FastList0 = new FastList();
                    this.queue = serializedObserver$FastList0;
                }
                serializedObserver$FastList0.add(this.nl.completed());
                return;
            }
            this.emitting = true;
        }
        this.actual.onCompleted();
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
        Exceptions.throwIfFatal(throwable0);
        if(this.terminated) {
            return;
        }
        synchronized(this) {
            if(this.terminated) {
                return;
            }
            this.terminated = true;
            if(this.emitting) {
                FastList serializedObserver$FastList0 = this.queue;
                if(serializedObserver$FastList0 == null) {
                    serializedObserver$FastList0 = new FastList();
                    this.queue = serializedObserver$FastList0;
                }
                serializedObserver$FastList0.add(this.nl.error(throwable0));
                return;
            }
            this.emitting = true;
        }
        this.actual.onError(throwable0);
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
        FastList serializedObserver$FastList1;
        if(this.terminated) {
            return;
        }
        synchronized(this) {
            if(this.terminated) {
                return;
            }
            if(this.emitting) {
                FastList serializedObserver$FastList0 = this.queue;
                if(serializedObserver$FastList0 == null) {
                    serializedObserver$FastList0 = new FastList();
                    this.queue = serializedObserver$FastList0;
                }
                serializedObserver$FastList0.add(this.nl.next(object0));
                return;
            }
            this.emitting = true;
        }
        try {
            this.actual.onNext(object0);
        }
        catch(Throwable throwable1) {
            this.terminated = true;
            Exceptions.throwOrReport(throwable1, this.actual, object0);
            return;
        }
        int v = 0;
    label_28:
        while(v >= 0x400) {
            v = 0;
        }
        synchronized(this) {
            serializedObserver$FastList1 = this.queue;
            if(serializedObserver$FastList1 == null) {
                this.emitting = false;
                return;
            }
            this.queue = null;
        }
        Object[] arr_object = serializedObserver$FastList1.array;
        int v1 = 0;
        while(v1 < arr_object.length) {
            Object object1 = arr_object[v1];
            if(object1 == null) {
                break;
            }
            try {
                if(!this.nl.accept(this.actual, object1)) {
                    goto label_60;
                }
                this.terminated = true;
            }
            catch(Throwable throwable3) {
                this.terminated = true;
                Exceptions.throwIfFatal(throwable3);
                Throwable throwable4 = OnErrorThrowable.addValueAsLastCause(throwable3, object0);
                this.actual.onError(throwable4);
            }
            return;
        label_60:
            ++v1;
        }
        ++v;
        goto label_28;
    }
}

