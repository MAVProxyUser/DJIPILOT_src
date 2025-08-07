package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSwitchMapSingle extends Observable {
    static final class SwitchMapSingleMainObserver extends AtomicInteger implements Observer, Disposable {
        static final class SwitchMapSingleObserver extends AtomicReference implements SingleObserver {
            volatile Object item;
            final SwitchMapSingleMainObserver parent;
            private static final long serialVersionUID;

            SwitchMapSingleObserver(SwitchMapSingleMainObserver observableSwitchMapSingle$SwitchMapSingleMainObserver0) {
            }

            void dispose() {
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
                this.item = object0;
                this.parent.drain();
            }
        }

        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable errors;
        final AtomicReference inner;
        final Function mapper;
        static final SwitchMapSingleObserver nlt;
        private static final long serialVersionUID;
        Disposable upstream;

        static {
        }

        SwitchMapSingleMainObserver(Observer observer0, Function function0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeInner() {
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            Observer observer0 = this.downstream;
            AtomicThrowable atomicThrowable0 = this.errors;
            AtomicReference atomicReference0 = this.inner;
            int v = 1;
            do {
            label_6:
                if(this.cancelled) {
                    return;
                }
                if(atomicThrowable0.get() != null && !this.delayErrors) {
                    observer0.onError(atomicThrowable0.terminate());
                    return;
                }
                boolean z = this.done;
                SwitchMapSingleObserver observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)atomicReference0.get();
                int v1 = observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0 == null ? 1 : 0;
                if((z) && v1 != 0) {
                    Throwable throwable0 = atomicThrowable0.terminate();
                    if(throwable0 != null) {
                        observer0.onError(throwable0);
                        return;
                    }
                    observer0.onComplete();
                    return;
                }
                if(v1 == 0 && observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0.item != null) {
                    atomicReference0.compareAndSet(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0, null);
                    observer0.onNext(observableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver0.item);
                    goto label_6;
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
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
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final Observable nlq;

    public ObservableSwitchMapSingle(Observable observable0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

