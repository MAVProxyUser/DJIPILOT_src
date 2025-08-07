package dji.thirdparty.retrofit2.adapter.rxjava2;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.retrofit2.Call;
import dji.thirdparty.retrofit2.CallAdapter;
import java.lang.reflect.Type;

final class RxJava2CallAdapter implements CallAdapter {
    private final boolean isAsync;
    private final boolean isBody;
    private final boolean isCompletable;
    private final boolean isFlowable;
    private final boolean isMaybe;
    private final boolean isResult;
    private final boolean isSingle;
    private final Type responseType;
    private final Scheduler scheduler;

    RxJava2CallAdapter(Type type0, Scheduler scheduler0, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.responseType = type0;
        this.scheduler = scheduler0;
        this.isAsync = z;
        this.isResult = z1;
        this.isBody = z2;
        this.isFlowable = z3;
        this.isSingle = z4;
        this.isMaybe = z5;
        this.isCompletable = z6;
    }

    @Override  // dji.thirdparty.retrofit2.CallAdapter
    public Object adapt(Call call0) {
    }

    @Override  // dji.thirdparty.retrofit2.CallAdapter
    public Type responseType() {
        return this.responseType;
    }
}

