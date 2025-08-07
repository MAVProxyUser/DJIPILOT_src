package io.reactivex.internal.operators.observable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class ObservableFromPublisher extends Observable {
    static final class PublisherSubscriber implements FlowableSubscriber, Disposable {
        final Observer downstream;
        Subscription upstream;

        PublisherSubscriber(Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Publisher source;

    public ObservableFromPublisher(Publisher publisher0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        PublisherSubscriber observableFromPublisher$PublisherSubscriber0 = new PublisherSubscriber(observer0);
        this.source.subscribe(observableFromPublisher$PublisherSubscriber0);
    }
}

