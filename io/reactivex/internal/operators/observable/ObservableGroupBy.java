package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.observables.GroupedObservable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableGroupBy extends AbstractObservableWithUpstream {
    public static final class GroupByObserver extends AtomicInteger implements Observer, Disposable {
        static final Object NULL_KEY;
        final int bufferSize;
        final AtomicBoolean cancelled;
        final boolean delayError;
        final Observer downstream;
        final Map groups;
        final Function keySelector;
        private static final long serialVersionUID;
        Disposable upstream;
        final Function valueSelector;

        static {
        }

        public GroupByObserver(Observer observer0, Function function0, Function function1, int v, boolean z) {
        }

        public void cancel(Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if((this.cancelled.compareAndSet(false, true)) && this.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            ArrayList arrayList0 = new ArrayList(this.groups.values());
            this.groups.clear();
            for(Object object0: arrayList0) {
                ((GroupedUnicast)object0).onError(throwable0);
            }
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class GroupedUnicast extends GroupedObservable {
        final State nlU;

        protected GroupedUnicast(Object object0, State observableGroupBy$State0) {
        }

        public static GroupedUnicast Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, GroupByObserver observableGroupBy$GroupByObserver0, boolean z) {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
            this.nlU.onError(throwable0);
        }

        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observable
        public void subscribeActual(Observer observer0) {
        }
    }

    static final class State extends AtomicInteger implements ObservableSource, Disposable {
        final AtomicReference actual;
        final AtomicBoolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final Object key;
        final AtomicBoolean once;
        final GroupByObserver parent;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;

        State(int v, GroupByObserver observableGroupBy$GroupByObserver0, Object object0, boolean z) {
            this.cancelled = new AtomicBoolean();
            this.once = new AtomicBoolean();
            this.actual = new AtomicReference();
            this.queue = new SpscLinkedArrayQueue(v);
            this.parent = observableGroupBy$GroupByObserver0;
            this.key = object0;
            this.delayError = z;
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Observer observer0, boolean z2) {
            if(this.cancelled.get()) {
                this.queue.clear();
                this.parent.cancel(this.key);
                this.actual.lazySet(null);
                return true;
            }
            if(z) {
                if(!z2) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        this.queue.clear();
                        this.actual.lazySet(null);
                        observer0.onError(throwable1);
                        return true;
                    }
                    if(z1) {
                        this.actual.lazySet(null);
                        observer0.onComplete();
                        return true;
                    }
                }
                else if(z1) {
                    Throwable throwable0 = this.error;
                    this.actual.lazySet(null);
                    if(throwable0 != null) {
                        observer0.onError(throwable0);
                        return true;
                    }
                    observer0.onComplete();
                    return true;
                }
            }
            return false;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
            this.error = throwable0;
            this.done = true;
            this.drain();
        }

        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.ObservableSource
        public void subscribe(Observer observer0) {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Function keySelector;
    final Function valueSelector;

    public ObservableGroupBy(ObservableSource observableSource0, Function function0, Function function1, int v, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

