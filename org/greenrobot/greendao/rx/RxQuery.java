package org.greenrobot.greendao.rx;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.greenrobot.greendao.query.LazyList;
import org.greenrobot.greendao.query.Query;
import rx.Observable.OnSubscribe;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;
import rx.exceptions.Exceptions;

public class RxQuery extends RxBase {
    private final Query query;

    public RxQuery(Query query0) {
    }

    public RxQuery(Query query0, Scheduler scheduler0) {
    }

    static Query access$000(RxQuery rxQuery0) {
    }

    @Override  // org.greenrobot.greendao.rx.RxBase
    public Scheduler getScheduler() {
    }

    public Observable list() {
        return this.wrap(new Callable() {
            {
                RxQuery.this = rxQuery0;
                super();
            }

            @Override
            public Object call() throws Exception {
                return this.call();
            }

            public List call() throws Exception {
                return RxQuery.access$000(RxQuery.this).forCurrentThread().list();
            }
        });
    }

    public Observable oneByOne() {

        class org.greenrobot.greendao.rx.RxQuery.3 implements Observable.OnSubscribe {
            org.greenrobot.greendao.rx.RxQuery.3(RxQuery rxQuery0) {
            }

            public void call(Object object0) {
            }

            public void call(Subscriber subscriber0) {
                LazyList lazyList0;
                try {
                    lazyList0 = RxQuery.access$000(RxQuery.this).forCurrentThread().listLazyUncached();
                }
                catch(Throwable throwable0) {
                    goto label_16;
                }
                try {
                    Iterator iterator0 = lazyList0.iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            goto label_11;
                        }
                        Object object0 = iterator0.next();
                        if(subscriber0.isUnsubscribed()) {
                            goto label_11;
                        }
                        subscriber0.onNext(object0);
                    }
                }
                catch(Throwable throwable1) {
                }
                try {
                    lazyList0.close();
                    throw throwable1;
                label_11:
                    lazyList0.close();
                    if(!subscriber0.isUnsubscribed()) {
                        subscriber0.onCompleted();
                        return;
                    }
                    return;
                }
                catch(Throwable throwable0) {
                }
            label_16:
                Exceptions.throwIfFatal(throwable0);
                subscriber0.onError(throwable0);
            }
        }

    }

    public Observable unique() {

        class org.greenrobot.greendao.rx.RxQuery.2 implements Callable {
            org.greenrobot.greendao.rx.RxQuery.2(RxQuery rxQuery0) {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }
}

