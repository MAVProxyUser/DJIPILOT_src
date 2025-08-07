package dji.thirdparty.rx.internal.producers;

import dji.thirdparty.rx.Producer;

public final class ProducerArbiter implements Producer {
    static final Producer NULL_PRODUCER;
    Producer currentProducer;
    boolean emitting;
    long missedProduced;
    Producer missedProducer;
    long missedRequested;
    long requested;

    static {
        ProducerArbiter.NULL_PRODUCER = new Producer() {
            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        };
    }

    public void emitLoop() {
    }

    public void produced(long v) {
    }

    @Override  // dji.thirdparty.rx.Producer
    public void request(long v) {
    }

    public void setProducer(Producer producer0) {
    }
}

