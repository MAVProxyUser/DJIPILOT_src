package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.functions.Func3;
import dji.thirdparty.rx.functions.Func4;
import dji.thirdparty.rx.functions.Func5;
import dji.thirdparty.rx.functions.Func6;
import dji.thirdparty.rx.functions.Func7;
import dji.thirdparty.rx.functions.Func8;
import dji.thirdparty.rx.functions.Func9;
import dji.thirdparty.rx.functions.FuncN;
import dji.thirdparty.rx.functions.Functions;
import dji.thirdparty.rx.internal.util.RxRingBuffer;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorZip implements Operator {
    static final class Zip extends AtomicLong {
        final class InnerSubscriber extends Subscriber {
            final RxRingBuffer items;

            InnerSubscriber(Zip operatorZip$Zip0) {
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

            @Override  // dji.thirdparty.rx.Subscriber
            public void onStart() {
            }

            public void requestMore(long v) {
            }
        }

        static final int THRESHOLD;
        final Observer child;
        private final CompositeSubscription childSubscription;
        int emitted;
        private AtomicLong requested;
        private static final long serialVersionUID;
        private volatile Object[] subscribers;
        private final FuncN zipFunction;

        static {
        }

        public Zip(Subscriber subscriber0, FuncN funcN0) {
        }

        public void start(Observable[] arr_observable, AtomicLong atomicLong0) {
        }

        void tick() {
        }
    }

    static final class ZipProducer extends AtomicLong implements Producer {
        private static final long serialVersionUID;
        private Zip zipper;

        public ZipProducer(Zip operatorZip$Zip0) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }
    }

    final class ZipSubscriber extends Subscriber {
        final Subscriber child;
        final ZipProducer producer;
        boolean started;
        final Zip zipper;

        public ZipSubscriber(OperatorZip operatorZip0, Subscriber subscriber0, Zip operatorZip$Zip0, ZipProducer operatorZip$ZipProducer0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            this.child.onError(throwable0);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        public void onNext(Observable[] arr_observable) {
        }
    }

    final FuncN zipFunction;

    public OperatorZip(Func2 func20) {
    }

    public OperatorZip(Func3 func30) {
        this.zipFunction = Functions.fromFunc(func30);
    }

    public OperatorZip(Func4 func40) {
    }

    public OperatorZip(Func5 func50) {
    }

    public OperatorZip(Func6 func60) {
    }

    public OperatorZip(Func7 func70) {
    }

    public OperatorZip(Func8 func80) {
    }

    public OperatorZip(Func9 func90) {
        this.zipFunction = Functions.fromFunc(func90);
    }

    public OperatorZip(FuncN funcN0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

