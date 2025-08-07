package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorBufferWithSize implements Operator {
    static final class BufferExact extends Subscriber {
        final Subscriber actual;
        List buffer;
        final int count;

        public BufferExact(Subscriber subscriber0, int v) {
        }

        static void access$000(BufferExact operatorBufferWithSize$BufferExact0, long v) {
        }

        Producer createProducer() {

            class dji.thirdparty.rx.internal.operators.OperatorBufferWithSize.BufferExact.1 implements Producer {
                dji.thirdparty.rx.internal.operators.OperatorBufferWithSize.BufferExact.1() {
                    BufferExact.this = operatorBufferWithSize$BufferExact0;
                    super();
                }

                @Override  // dji.thirdparty.rx.Producer
                public void request(long v) {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            this.buffer = null;
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }
    }

    static final class BufferOverlap extends Subscriber {
        final class BufferOverlapProducer extends AtomicBoolean implements Producer {
            private static final long serialVersionUID;

            BufferOverlapProducer(BufferOverlap operatorBufferWithSize$BufferOverlap0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

        final Subscriber actual;
        final int count;
        long index;
        long produced;
        final ArrayDeque queue;
        final AtomicLong requested;
        final int skip;

        public BufferOverlap(Subscriber subscriber0, int v, int v1) {
        }

        static void access$300(BufferOverlap operatorBufferWithSize$BufferOverlap0, long v) {
            operatorBufferWithSize$BufferOverlap0.request(v);
        }

        static void access$400(BufferOverlap operatorBufferWithSize$BufferOverlap0, long v) {
        }

        Producer createProducer() {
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
    }

    static final class BufferSkip extends Subscriber {
        final class BufferSkipProducer extends AtomicBoolean implements Producer {
            private static final long serialVersionUID;

            BufferSkipProducer(BufferSkip operatorBufferWithSize$BufferSkip0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

        final Subscriber actual;
        List buffer;
        final int count;
        long index;
        final int skip;

        public BufferSkip(Subscriber subscriber0, int v, int v1) {
        }

        static void access$100(BufferSkip operatorBufferWithSize$BufferSkip0, long v) {
        }

        static void access$200(BufferSkip operatorBufferWithSize$BufferSkip0, long v) {
            operatorBufferWithSize$BufferSkip0.request(v);
        }

        Producer createProducer() {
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
    }

    final int count;
    final int skip;

    public OperatorBufferWithSize(int v, int v1) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

