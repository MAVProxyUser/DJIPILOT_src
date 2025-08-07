package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.NoSuchElementException;

public final class SingleFromPublisher extends Single {
    static final class ToSingleObserver implements Disposable, Subscriber {
        final SingleObserver actual;
        volatile boolean disposed;
        boolean done;
        Subscription s;
        Object value;

        ToSingleObserver(SingleObserver singleObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            Object object0 = this.value;
            this.value = null;
            if(object0 == null) {
                NoSuchElementException noSuchElementException0 = new NoSuchElementException("The source Publisher is empty");
                this.actual.onError(noSuchElementException0);
                return;
            }
            this.actual.onSuccess(object0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Publisher publisher;

    public SingleFromPublisher(Publisher publisher0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        ToSingleObserver singleFromPublisher$ToSingleObserver0 = new ToSingleObserver(singleObserver0);
        this.publisher.subscribe(singleFromPublisher$ToSingleObserver0);
    }
}

