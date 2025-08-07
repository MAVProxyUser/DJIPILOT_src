package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.Single;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.functions.FuncN;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class SingleOperatorZip {
    public static Single zip(Single[] arr_single, FuncN funcN0) {

        final class dji.thirdparty.rx.internal.operators.SingleOperatorZip.1 implements OnSubscribe {
            final Single[] val$singles;
            final FuncN val$zipper;

            dji.thirdparty.rx.internal.operators.SingleOperatorZip.1(Single[] arr_single, FuncN funcN0) {
                this.val$singles = arr_single;
                this.val$zipper = funcN0;
                super();
            }

            public void call(SingleSubscriber singleSubscriber0) {

                class dji.thirdparty.rx.internal.operators.SingleOperatorZip.1.1 extends SingleSubscriber {
                    final int val$j;
                    final AtomicBoolean val$once;
                    final SingleSubscriber val$subscriber;
                    final Object[] val$values;
                    final AtomicInteger val$wip;

                    dji.thirdparty.rx.internal.operators.SingleOperatorZip.1.1(dji.thirdparty.rx.internal.operators.SingleOperatorZip.1 singleOperatorZip$10, Object[] arr_object, int v, AtomicInteger atomicInteger0, SingleSubscriber singleSubscriber0, AtomicBoolean atomicBoolean0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }
}

