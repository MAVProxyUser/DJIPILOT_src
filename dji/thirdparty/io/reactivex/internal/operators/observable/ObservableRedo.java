package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.subjects.Subject;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRedo extends AbstractObservableWithUpstream {
    static final class RedoObserver extends AtomicBoolean implements Observer {
        final Observer actual;
        final SequentialDisposable arbiter;
        private static final long serialVersionUID;
        final ObservableSource source;
        final Subject subject;
        final AtomicInteger wip;

        RedoObserver(Observer observer0, Subject subject0, ObservableSource observableSource0) {
            this.wip = new AtomicInteger();
            this.actual = observer0;
            this.subject = subject0;
            this.source = observableSource0;
            this.arbiter = new SequentialDisposable();
            this.lazySet(true);
        }

        void handle(Notification notification0) {
            int v = 1;
            if(this.compareAndSet(true, false)) {
                if(notification0.isOnError()) {
                    this.arbiter.dispose();
                    this.actual.onError(notification0.getError());
                    return;
                }
                if(!notification0.isOnNext()) {
                    this.arbiter.dispose();
                    this.actual.onComplete();
                }
                else if(this.wip.getAndIncrement() == 0) {
                    do {
                        if(this.arbiter.isDisposed()) {
                            return;
                        }
                        this.source.subscribe(this);
                        v = this.wip.addAndGet(-v);
                    }
                    while(v != 0);
                    return;
                }
            }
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

    final Function manager;

    public ObservableRedo(ObservableSource observableSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRedo.1 implements Consumer {
            final RedoObserver val$parent;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRedo.1(RedoObserver observableRedo$RedoObserver0) {
                ObservableRedo.this = observableRedo0;
                this.val$parent = observableRedo$RedoObserver0;
                super();
            }

            public void accept(Notification notification0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }
}

