package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservablePublish extends ConnectableObservable implements HasUpstreamObservableSource {
    static final class InnerDisposable extends AtomicReference implements Disposable {
        final Observer child;
        private static final long serialVersionUID;

        InnerDisposable(Observer observer0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PublishObserver observablePublish$PublishObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class PublishObserver implements Observer, Disposable {
        final AtomicReference current;
        static final InnerDisposable[] nmc;
        static final InnerDisposable[] nmd;
        final AtomicReference observers;
        final AtomicBoolean shouldConnect;
        final AtomicReference upstream;

        static {
        }

        PublishObserver(AtomicReference atomicReference0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerDisposable observablePublish$InnerDisposable0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerDisposable observablePublish$InnerDisposable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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
            InnerDisposable[] arr_observablePublish$InnerDisposable = (InnerDisposable[])this.observers.get();
            for(int v = 0; v < arr_observablePublish$InnerDisposable.length; ++v) {
                arr_observablePublish$InnerDisposable[v].child.onNext(object0);
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class PublishSource implements ObservableSource {
        private final AtomicReference njU;

        PublishSource(AtomicReference atomicReference0) {
        }

        @Override  // io.reactivex.ObservableSource
        public void subscribe(Observer observer0) {
        }
    }

    final AtomicReference current;
    final ObservableSource nmb;
    final ObservableSource source;

    private ObservablePublish(ObservableSource observableSource0, ObservableSource observableSource1, AtomicReference atomicReference0) {
    }

    @Override  // io.reactivex.observables.ConnectableObservable
    public void Wwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
        AtomicReference atomicReference0 = new AtomicReference();
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ObservablePublish(new PublishSource(atomicReference0), observableSource0, atomicReference0));
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public ObservableSource eiM() {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.nmb.subscribe(observer0);
    }
}

