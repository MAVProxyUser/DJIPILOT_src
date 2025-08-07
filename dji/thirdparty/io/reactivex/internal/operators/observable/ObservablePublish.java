package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservablePublish extends ConnectableObservable implements HasUpstreamObservableSource {
    static final class InnerDisposable extends AtomicReference implements Disposable {
        final Observer child;
        private static final long serialVersionUID;

        InnerDisposable(Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void setParent(PublishObserver observablePublish$PublishObserver0) {
        }
    }

    static final class PublishObserver implements Observer, Disposable {
        static final InnerDisposable[] EMPTY;
        static final InnerDisposable[] TERMINATED;
        final AtomicReference current;
        final AtomicReference observers;
        final AtomicReference s;
        final AtomicBoolean shouldConnect;

        static {
        }

        PublishObserver(AtomicReference atomicReference0) {
            this.s = new AtomicReference();
            this.observers = new AtomicReference(PublishObserver.EMPTY);
            this.current = atomicReference0;
            this.shouldConnect = new AtomicBoolean();
        }

        boolean add(InnerDisposable observablePublish$InnerDisposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(this.observers.get() != PublishObserver.TERMINATED && ((InnerDisposable[])this.observers.getAndSet(PublishObserver.TERMINATED)) != PublishObserver.TERMINATED) {
                this.current.compareAndSet(this, null);
                DisposableHelper.dispose(this.s);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.observers.get() == PublishObserver.TERMINATED;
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

        void remove(InnerDisposable observablePublish$InnerDisposable0) {
        }
    }

    final AtomicReference current;
    final ObservableSource onSubscribe;
    final ObservableSource source;

    private ObservablePublish(ObservableSource observableSource0, ObservableSource observableSource1, AtomicReference atomicReference0) {
        this.onSubscribe = observableSource0;
        this.source = observableSource1;
        this.current = atomicReference0;
    }

    @Override  // dji.thirdparty.io.reactivex.observables.ConnectableObservable
    public void connect(Consumer consumer0) {
        PublishObserver observablePublish$PublishObserver1;
        PublishObserver observablePublish$PublishObserver0;
        do {
            observablePublish$PublishObserver0 = (PublishObserver)this.current.get();
            if(observablePublish$PublishObserver0 != null && !observablePublish$PublishObserver0.isDisposed()) {
                goto label_5;
            }
            observablePublish$PublishObserver1 = new PublishObserver(this.current);
        }
        while(!this.current.compareAndSet(observablePublish$PublishObserver0, observablePublish$PublishObserver1));
        observablePublish$PublishObserver0 = observablePublish$PublishObserver1;
    label_5:
        int v = !observablePublish$PublishObserver0.shouldConnect.get() && (observablePublish$PublishObserver0.shouldConnect.compareAndSet(false, true)) ? 1 : 0;
        try {
            consumer0.accept(observablePublish$PublishObserver0);
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            throw ExceptionHelper.wrapOrThrow(throwable0);
        }
        if(v != 0) {
            this.source.subscribe(observablePublish$PublishObserver0);
        }
    }

    public static ConnectableObservable create(ObservableSource observableSource0) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservablePublish.1 implements ObservableSource {
            final AtomicReference val$curr;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservablePublish.1(AtomicReference atomicReference0) {
            }

            @Override  // dji.thirdparty.io.reactivex.ObservableSource
            public void subscribe(Observer observer0) {
            }
        }

    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public ObservableSource source() {
        return this.source;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.onSubscribe.subscribe(observer0);
    }
}

