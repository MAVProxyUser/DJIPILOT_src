package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatMapSingle extends Observable {
    static final class ConcatMapSingleMainObserver extends AtomicInteger implements Observer, Disposable {
        static final class ConcatMapSingleObserver extends AtomicReference implements SingleObserver {
            final ConcatMapSingleMainObserver parent;
            private static final long serialVersionUID;

            ConcatMapSingleObserver(ConcatMapSingleMainObserver observableConcatMapSingle$ConcatMapSingleMainObserver0) {
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.replace(this, disposable0);
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

        static final int STATE_ACTIVE;
        static final int STATE_INACTIVE;
        volatile boolean cancelled;
        volatile boolean done;
        final Observer downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final ConcatMapSingleObserver inner;
        Object item;
        final Function mapper;
        static final int nlm;
        final SimplePlainQueue queue;
        private static final long serialVersionUID;
        volatile int state;
        Disposable upstream;

        ConcatMapSingleMainObserver(Observer observer0, Function function0, int v, ErrorMode errorMode0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
            SingleSource singleSource0;
            if(this.getAndIncrement() != 0) {
                return;
            }
            Observer observer0 = this.downstream;
            ErrorMode errorMode0 = this.errorMode;
            SimplePlainQueue simplePlainQueue0 = this.queue;
            AtomicThrowable atomicThrowable0 = this.errors;
            int v = 1;
            do {
            label_7:
                if(this.cancelled) {
                    simplePlainQueue0.clear();
                    this.item = null;
                }
                else {
                    int v1 = this.state;
                    if(atomicThrowable0.get() != null && (errorMode0 == ErrorMode.IMMEDIATE || errorMode0 == ErrorMode.BOUNDARY && v1 == 0)) {
                        simplePlainQueue0.clear();
                        this.item = null;
                        observer0.onError(atomicThrowable0.terminate());
                        return;
                    }
                    int v2 = 0;
                    if(v1 != 0) {
                        goto label_43;
                    }
                    boolean z = this.done;
                    Object object0 = simplePlainQueue0.poll();
                    if(object0 == null) {
                        v2 = 1;
                    }
                    if((z) && v2 != 0) {
                        Throwable throwable0 = atomicThrowable0.terminate();
                        if(throwable0 == null) {
                            observer0.onComplete();
                            return;
                        }
                        observer0.onError(throwable0);
                        return;
                    }
                    if(v2 == 0) {
                        try {
                            singleSource0 = (SingleSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null SingleSource");
                        }
                        catch(Throwable throwable1) {
                            Exceptions.throwIfFatal(throwable1);
                            this.upstream.dispose();
                            simplePlainQueue0.clear();
                            atomicThrowable0.addThrowable(throwable1);
                            observer0.onError(atomicThrowable0.terminate());
                            return;
                        }
                        this.state = 1;
                        singleSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.inner);
                        goto label_49;
                    label_43:
                        if(v1 != 2) {
                            goto label_49;
                        }
                        Object object1 = this.item;
                        this.item = null;
                        observer0.onNext(object1);
                        this.state = 0;
                        goto label_7;
                    }
                }
            label_49:
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }

        void fL(Object object0) {
        }

        void innerError(Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            this.queue.offer(object0);
            this.drain();
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final Observable nlq;
    final int prefetch;

    public ObservableConcatMapSingle(Observable observable0, Function function0, ErrorMode errorMode0, int v) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        if(!ScalarXMapZHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nlq, this.mapper, observer0)) {
            ConcatMapSingleMainObserver observableConcatMapSingle$ConcatMapSingleMainObserver0 = new ConcatMapSingleMainObserver(observer0, this.mapper, this.prefetch, this.errorMode);
            this.nlq.subscribe(observableConcatMapSingle$ConcatMapSingleMainObserver0);
        }
    }
}

