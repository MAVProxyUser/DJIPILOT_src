package dji.thirdparty.io.reactivex.subjects;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class PublishSubject extends Subject {
    static final class PublishDisposable extends AtomicBoolean implements Disposable {
        final Observer actual;
        final PublishSubject parent;
        private static final long serialVersionUID;

        PublishDisposable(Observer observer0, PublishSubject publishSubject0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
            if(!this.get()) {
                this.actual.onNext(object0);
            }
        }
    }

    static final PublishDisposable[] EMPTY;
    static final PublishDisposable[] TERMINATED;
    Throwable error;
    final AtomicReference subscribers;

    static {
    }

    PublishSubject() {
        this.subscribers = new AtomicReference(PublishSubject.EMPTY);
    }

    boolean add(PublishDisposable publishSubject$PublishDisposable0) {
        do {
            PublishDisposable[] arr_publishSubject$PublishDisposable = (PublishDisposable[])this.subscribers.get();
            if(arr_publishSubject$PublishDisposable == PublishSubject.TERMINATED) {
                return false;
            }
            PublishDisposable[] arr_publishSubject$PublishDisposable1 = new PublishDisposable[arr_publishSubject$PublishDisposable.length + 1];
            System.arraycopy(arr_publishSubject$PublishDisposable, 0, arr_publishSubject$PublishDisposable1, 0, arr_publishSubject$PublishDisposable.length);
            arr_publishSubject$PublishDisposable1[arr_publishSubject$PublishDisposable.length] = publishSubject$PublishDisposable0;
        }
        while(!this.subscribers.compareAndSet(arr_publishSubject$PublishDisposable, arr_publishSubject$PublishDisposable1));
        return true;
    }

    public static PublishSubject create() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public Throwable getThrowable() {
        return this.subscribers.get() == PublishSubject.TERMINATED ? this.error : null;
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // dji.thirdparty.io.reactivex.subjects.Subject
    public boolean hasThrowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
        Object object0 = this.subscribers.get();
        PublishDisposable[] arr_publishSubject$PublishDisposable = PublishSubject.TERMINATED;
        if(object0 == arr_publishSubject$PublishDisposable) {
            return;
        }
        PublishDisposable[] arr_publishSubject$PublishDisposable1 = (PublishDisposable[])this.subscribers.getAndSet(arr_publishSubject$PublishDisposable);
        for(int v = 0; v < arr_publishSubject$PublishDisposable1.length; ++v) {
            arr_publishSubject$PublishDisposable1[v].onComplete();
        }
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

    void remove(PublishDisposable publishSubject$PublishDisposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

