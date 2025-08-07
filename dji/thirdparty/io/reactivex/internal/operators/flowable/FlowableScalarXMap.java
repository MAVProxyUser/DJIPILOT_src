package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableScalarXMap {
    static final class ScalarXMapFlowable extends Flowable {
        final Function mapper;
        final Object value;

        ScalarXMapFlowable(Object object0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Flowable
        public void subscribeActual(Subscriber subscriber0) {
        }
    }

    private FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    public static Flowable scalarXMap(Object object0, Function function0) {
    }

    public static boolean tryScalarXMapSubscribe(Publisher publisher0, Subscriber subscriber0, Function function0) {
    }
}

