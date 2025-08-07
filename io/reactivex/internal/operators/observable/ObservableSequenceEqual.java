package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableSequenceEqual extends Observable {
    static final class EqualCoordinator extends AtomicInteger implements Disposable {
        volatile boolean cancelled;
        final BiPredicate comparer;
        final Observer downstream;
        final ObservableSource first;
        final EqualObserver[] observers;
        final ArrayCompositeDisposable resources;
        final ObservableSource second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;

        EqualCoordinator(Observer observer0, int v, ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpscLinkedArrayQueue spscLinkedArrayQueue0, SpscLinkedArrayQueue spscLinkedArrayQueue1) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        void subscribe() {
        }
    }

    static final class EqualObserver implements Observer {
        volatile boolean done;
        Throwable error;
        final int index;
        final EqualCoordinator nmn;
        final SpscLinkedArrayQueue queue;

        EqualObserver(EqualCoordinator observableSequenceEqual$EqualCoordinator0, int v, int v1) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            this.done = true;
            this.nmn.drain();
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final BiPredicate comparer;
    final ObservableSource first;
    final ObservableSource second;

    public ObservableSequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0, int v) {
        this.first = observableSource0;
        this.second = observableSource1;
        this.comparer = biPredicate0;
        this.bufferSize = v;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        EqualCoordinator observableSequenceEqual$EqualCoordinator0 = new EqualCoordinator(observer0, this.bufferSize, this.first, this.second, this.comparer);
        observer0.onSubscribe(observableSequenceEqual$EqualCoordinator0);
        observableSequenceEqual$EqualCoordinator0.subscribe();
    }
}

