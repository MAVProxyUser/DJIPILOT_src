package dji.thirdparty.rx.internal.producers;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.List;

public final class ProducerObserverArbiter implements Observer, Producer {
    static final Producer NULL_PRODUCER;
    final Subscriber child;
    Producer currentProducer;
    boolean emitting;
    volatile boolean hasError;
    Producer missedProducer;
    long missedRequested;
    Object missedTerminal;
    List queue;
    long requested;

    static {
    }

    public ProducerObserverArbiter(Subscriber subscriber0) {
        this.child = subscriber0;
    }

    void emitLoop() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.rx.Producer
    public void request(long v) {
    }

    public void setProducer(Producer producer0) {
    }

    final class dji.thirdparty.rx.internal.producers.ProducerObserverArbiter.1 implements Producer {
        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }
    }

}

