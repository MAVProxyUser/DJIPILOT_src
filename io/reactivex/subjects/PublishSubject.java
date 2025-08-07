package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class PublishSubject extends Subject {
    static final class PublishDisposable extends AtomicBoolean implements Disposable {
        final Observer downstream;
        final PublishSubject parent;
        private static final long serialVersionUID;

        PublishDisposable(Observer observer0, PublishSubject publishSubject0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
            if(!this.get()) {
                this.downstream.onNext(object0);
            }
        }
    }

    Throwable error;
    static final PublishDisposable[] npY;
    static final PublishDisposable[] npZ;
    final AtomicReference subscribers;

    static {
        PublishSubject.npY = new PublishDisposable[0];
        PublishSubject.npZ = new PublishDisposable[0];
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PublishDisposable publishSubject$PublishDisposable0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PublishDisposable publishSubject$PublishDisposable0) {
    }

    public static PublishSubject ekT() {
    }

    @Override  // io.reactivex.subjects.Subject
    public Throwable getThrowable() {
        return this.subscribers.get() == PublishSubject.npY ? this.error : null;
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // io.reactivex.subjects.Subject
    public boolean hasThrowable() {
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

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        PublishDisposable publishSubject$PublishDisposable0 = new PublishDisposable(observer0, this);
        observer0.onSubscribe(publishSubject$PublishDisposable0);
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(publishSubject$PublishDisposable0)) {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                observer0.onError(throwable0);
                return;
            }
            observer0.onComplete();
        }
        else if(publishSubject$PublishDisposable0.isDisposed()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(publishSubject$PublishDisposable0);
            return;
        }
    }
}

