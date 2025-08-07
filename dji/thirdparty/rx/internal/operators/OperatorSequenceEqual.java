package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;

public final class OperatorSequenceEqual {
    static final Object LOCAL_ONCOMPLETED;

    static {
    }

    static Observable materializeLite(Observable observable0) {
        return Observable.concat(observable0.map(new Func1() {
            {
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }), Observable.just(OperatorSequenceEqual.LOCAL_ONCOMPLETED));
    }

    public static Observable sequenceEqual(Observable observable0, Observable observable1, Func2 func20) {

        final class dji.thirdparty.rx.internal.operators.OperatorSequenceEqual.2 implements Func2 {
            final Func2 val$equality;

            dji.thirdparty.rx.internal.operators.OperatorSequenceEqual.2(Func2 func20) {
            }

            public Boolean call(Object object0, Object object1) {
                int v = object0 == OperatorSequenceEqual.LOCAL_ONCOMPLETED ? 1 : 0;
                int v1 = object1 == OperatorSequenceEqual.LOCAL_ONCOMPLETED ? 1 : 0;
                if(v != 0 && v1 != 0) {
                    return Boolean.valueOf(true);
                }
                return v != 0 || v1 != 0 ? Boolean.valueOf(false) : ((Boolean)this.val$equality.call(object0, object1));
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }
        }

    }
}

