package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSwitchMapMaybe extends Observable {
    static final class SwitchMapMaybeMainObserver extends AtomicInteger implements Observer, Disposable {
        static final class SwitchMapMaybeObserver extends AtomicReference implements MaybeObserver {
            volatile Object item;
            final SwitchMapMaybeMainObserver parent;
            private static final long serialVersionUID;

            SwitchMapMaybeObserver(SwitchMapMaybeMainObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver0) {
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable errors;
        final AtomicReference inner;
        final Function mapper;
        static final SwitchMapMaybeObserver nls;
        private static final long serialVersionUID;
        Disposable upstream;

        static {
        }

        SwitchMapMaybeMainObserver(Observer observer0, Function function0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeInner() {
            SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)this.inner.getAndSet(SwitchMapMaybeMainObserver.nls);
            if(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 != null && observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 != SwitchMapMaybeMainObserver.nls) {
                observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0.dispose();
            }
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
                SwitchMapMaybeObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 = (SwitchMapMaybeObserver)atomicReference0.get();
                int v1 = observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0 == null ? 1 : 0;
                if((z) && v1 != 0) {
                    Throwable throwable0 = atomicThrowable0.terminate();
                    if(throwable0 != null) {
                        observer0.onError(throwable0);
                        return;
                    }
                    observer0.onComplete();
                    return;
                }
                if(v1 == 0 && observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0.item != null) {
                    atomicReference0.compareAndSet(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0, null);
                    observer0.onNext(observableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver0.item);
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
            this.done = true;
            this.drain();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final Observable nlq;

    public ObservableSwitchMapMaybe(Observable observable0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        if(!ScalarXMapZHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nlq, this.mapper, observer0)) {
            SwitchMapMaybeMainObserver observableSwitchMapMaybe$SwitchMapMaybeMainObserver0 = new SwitchMapMaybeMainObserver(observer0, this.mapper, this.delayErrors);
            this.nlq.subscribe(observableSwitchMapMaybe$SwitchMapMaybeMainObserver0);
        }
    }
}

