package org.greenrobot.greendao.rx;

import java.util.concurrent.Callable;
import rx.Observable;
import rx.functions.Func0;

class RxUtils {
    static Observable fromCallable(Callable callable0) {
        return Observable.defer(new Func0(callable0) {
            final Callable val$callable;

            {
                this.val$callable = callable0;
                super();
            }

            public Object call() {
            }

            public Observable call() {
            }
        });
    }
}

