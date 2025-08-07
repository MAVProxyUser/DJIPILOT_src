package dji.thirdparty.com.squareup.sqlbrite;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;

final class QueryToOneOperator implements Operator {
    Object defaultValue;
    boolean emitDefault;
    final Func1 mapper;

    QueryToOneOperator(Func1 func10, boolean z, Object object0) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.com.squareup.sqlbrite.QueryToOneOperator.1 extends Subscriber {
            final Subscriber val$subscriber;

            dji.thirdparty.com.squareup.sqlbrite.QueryToOneOperator.1(Subscriber subscriber0, Subscriber subscriber1) {
                QueryToOneOperator.this = queryToOneOperator0;
                this.val$subscriber = subscriber1;
                super(subscriber0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            public void onNext(Query sqlBrite$Query0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

