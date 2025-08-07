package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCombineLatest extends Observable {
    static final class CombinerObserver extends AtomicReference implements Observer {
        final int index;
        final LatestCoordinator parent;
        private static final long serialVersionUID;

        CombinerObserver(LatestCoordinator observableCombineLatest$LatestCoordinator0, int v) {
        }

        public void dispose() {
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
        }
    }

    static final class LatestCoordinator extends AtomicInteger implements Disposable {
        int active;
        volatile boolean cancelled;
        final Function combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable errors;
        Object[] latest;
        final CombinerObserver[] observers;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;

        LatestCoordinator(Observer observer0, Function function0, int v, int v1, boolean z) {
            this.errors = new AtomicThrowable();
            this.downstream = observer0;
            this.combiner = function0;
            this.delayError = z;
            this.latest = new Object[v];
            CombinerObserver[] arr_observableCombineLatest$CombinerObserver = new CombinerObserver[v];
            for(int v2 = 0; v2 < v; ++v2) {
                arr_observableCombineLatest$CombinerObserver[v2] = new CombinerObserver(this, v2);
            }
            this.observers = arr_observableCombineLatest$CombinerObserver;
            this.queue = new SpscLinkedArrayQueue(v1);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpscLinkedArrayQueue spscLinkedArrayQueue0) {
            synchronized(this) {
                this.latest = null;
            }
            spscLinkedArrayQueue0.clear();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource[] arr_observableSource) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        void ejh() {
            CombinerObserver[] arr_observableCombineLatest$CombinerObserver = this.observers;
            for(int v = 0; v < arr_observableCombineLatest$CombinerObserver.length; ++v) {
                arr_observableCombineLatest$CombinerObserver[v].dispose();
            }
        }

        void innerComplete(int v) {
            synchronized(this) {
                Object[] arr_object = this.latest;
                if(arr_object == null) {
                    return;
                }
                int v1 = arr_object[v] == null ? 1 : 0;
                if(v1 == 0) {
                    int v2 = this.complete + 1;
                    this.complete = v2;
                    if(v2 != arr_object.length) {
                        goto label_11;
                    }
                    goto label_10;
                }
                else {
                label_10:
                    this.done = true;
                }
            }
        label_11:
            if(v1 != 0) {
                this.ejh();
            }
            this.drain();
        }

        void innerError(int v, Throwable throwable0) {
        }

        void innerNext(int v, Object object0) {
            int v2;
            synchronized(this) {
                Object[] arr_object = this.latest;
                if(arr_object == null) {
                    return;
                }
                int v1 = this.active;
                if(arr_object[v] == null) {
                    ++v1;
                    this.active = v1;
                }
                arr_object[v] = object0;
                if(v1 == arr_object.length) {
                    Object object1 = arr_object.clone();
                    this.queue.offer(object1);
                    v2 = 1;
                }
                else {
                    v2 = 0;
                }
            }
            if(v2 != 0) {
                this.drain();
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    final int bufferSize;
    final Function combiner;
    final boolean delayError;
    final ObservableSource[] nlx;
    final Iterable sourcesIterable;

    public ObservableCombineLatest(ObservableSource[] arr_observableSource, Iterable iterable0, Function function0, int v, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

