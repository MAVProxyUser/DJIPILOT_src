package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.Single;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func1;

public class SingleOperatorOnErrorResumeNext implements OnSubscribe {
    private final Single originalSingle;
    private final Func1 resumeFunctionInCaseOfError;

    private SingleOperatorOnErrorResumeNext(Single single0, Func1 func10) {
    }

    public void call(SingleSubscriber singleSubscriber0) {

        class dji.thirdparty.rx.internal.operators.SingleOperatorOnErrorResumeNext.2 extends SingleSubscriber {
            final SingleSubscriber val$child;

            dji.thirdparty.rx.internal.operators.SingleOperatorOnErrorResumeNext.2(SingleSubscriber singleSubscriber0) {
                SingleOperatorOnErrorResumeNext.this = singleOperatorOnErrorResumeNext0;
                this.val$child = singleSubscriber0;
                super();
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onError(Throwable throwable0) {
                try {
                    ((Single)SingleOperatorOnErrorResumeNext.this.resumeFunctionInCaseOfError.call(throwable0)).subscribe(this.val$child);
                }
                catch(Throwable throwable1) {
                    Exceptions.throwOrReport(throwable1, this.val$child);
                }
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    public static SingleOperatorOnErrorResumeNext withFunction(Single single0, Func1 func10) {
    }

    public static SingleOperatorOnErrorResumeNext withOther(Single single0, Single single1) {

        final class dji.thirdparty.rx.internal.operators.SingleOperatorOnErrorResumeNext.1 implements Func1 {
            final Single val$resumeSingleInCaseOfError;

            dji.thirdparty.rx.internal.operators.SingleOperatorOnErrorResumeNext.1(Single single0) {
            }

            public Single call(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }
}

