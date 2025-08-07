package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableSequenceEqualSingle extends Single implements FuseToObservable {
    static final class EqualCoordinator extends AtomicInteger implements Disposable {
        volatile boolean cancelled;
        final BiPredicate comparer;
        final SingleObserver downstream;
        final ObservableSource first;
        final EqualObserver[] observers;
        final ArrayCompositeDisposable resources;
        final ObservableSource second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;

        EqualCoordinator(SingleObserver singleObserver0, int v, ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpscLinkedArrayQueue spscLinkedArrayQueue0, SpscLinkedArrayQueue spscLinkedArrayQueue1) {
            this.cancelled = true;
            spscLinkedArrayQueue0.clear();
            spscLinkedArrayQueue1.clear();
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
        }

        void subscribe() {
        }
    }

    static final class EqualObserver implements Observer {
        volatile boolean done;
        Throwable error;
        final int index;
        final EqualCoordinator nmo;
        final SpscLinkedArrayQueue queue;

        EqualObserver(EqualCoordinator observableSequenceEqualSingle$EqualCoordinator0, int v, int v1) {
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
            this.nmo.drain();
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final BiPredicate comparer;
    final ObservableSource first;
    final ObservableSource second;

    public ObservableSequenceEqualSingle(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0, int v) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToObservable
    public Observable eiJ() {
    }
}

