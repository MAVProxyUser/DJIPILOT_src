package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.observables.GroupedObservable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableGroupBy extends AbstractObservableWithUpstream {
    public static final class GroupByObserver extends AtomicInteger implements Observer, Disposable {
        static final Object NULL_KEY;
        final Observer actual;
        final int bufferSize;
        final AtomicBoolean cancelled;
        final boolean delayError;
        final Map groups;
        final Function keySelector;
        Disposable s;
        private static final long serialVersionUID;
        final Function valueSelector;

        static {
        }

        public GroupByObserver(Observer observer0, Function function0, Function function1, int v, boolean z) {
            this.cancelled = new AtomicBoolean();
            this.actual = observer0;
            this.keySelector = function0;
            this.valueSelector = function1;
            this.bufferSize = v;
            this.delayError = z;
            this.groups = new ConcurrentHashMap();
            this.lazySet(1);
        }

        public void cancel(Object object0) {
            if(object0 == null) {
                object0 = GroupByObserver.NULL_KEY;
            }
            this.groups.remove(object0);
            if(this.decrementAndGet() == 0) {
                this.s.dispose();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class GroupedUnicast extends GroupedObservable {
        final State state;

        protected GroupedUnicast(Object object0, State observableGroupBy$State0) {
        }

        public static GroupedUnicast createWith(Object object0, int v, GroupByObserver observableGroupBy$GroupByObserver0, boolean z) {
        }

        public void onComplete() {
            this.state.onComplete();
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observable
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
        }

        boolean checkTerminated(boolean z, boolean z1, Observer observer0, boolean z2) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if((this.cancelled.compareAndSet(false, true)) && this.getAndIncrement() == 0) {
                this.actual.lazySet(null);
                this.parent.cancel(this.key);
            }
        }

        void drain() {
            if(this.getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
            boolean z = this.delayError;
            Observer observer0 = (Observer)this.actual.get();
            int v = 1;
            while(true) {
            label_6:
                if(observer0 != null) {
                    while(true) {
                        boolean z1 = this.done;
                        Object object0 = spscLinkedArrayQueue0.poll();
                        boolean z2 = object0 == null;
                        if(this.checkTerminated(z1, z2, observer0, z)) {
                            return;
                        }
                        if(z2) {
                            break;
                        }
                        observer0.onNext(object0);
                    }
                }
                v = this.addAndGet(-v);
                if(v == 0) {
                    return;
                }
                if(observer0 != null) {
                    goto label_6;
                }
                observer0 = (Observer)this.actual.get();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
            this.queue.offer(object0);
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.ObservableSource
        public void subscribe(Observer observer0) {
            if(this.once.compareAndSet(false, true)) {
                observer0.onSubscribe(this);
                this.actual.lazySet(observer0);
                if(this.cancelled.get()) {
                    this.actual.lazySet(null);
                    return;
                }
                this.drain();
                return;
            }
            EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), observer0);
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Function keySelector;
    final Function valueSelector;

    public ObservableGroupBy(ObservableSource observableSource0, Function function0, Function function1, int v, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

