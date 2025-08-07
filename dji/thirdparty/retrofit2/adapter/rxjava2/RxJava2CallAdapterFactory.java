package dji.thirdparty.retrofit2.adapter.rxjava2;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.retrofit2.CallAdapter.Factory;
import dji.thirdparty.retrofit2.CallAdapter;
import dji.thirdparty.retrofit2.Response;
import dji.thirdparty.retrofit2.Retrofit;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public final class RxJava2CallAdapterFactory extends Factory {
    private final boolean isAsync;
    private final Scheduler scheduler;

    private RxJava2CallAdapterFactory(Scheduler scheduler0, boolean z) {
    }

    public static RxJava2CallAdapterFactory create() {
    }

    public static RxJava2CallAdapterFactory createAsync() {
    }

    public static RxJava2CallAdapterFactory createWithScheduler(Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.retrofit2.CallAdapter$Factory
    public CallAdapter get(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
        String s;
        Class class0 = RxJava2CallAdapterFactory.getRawType(type0);
        if(class0 == Completable.class) {
            return new RxJava2CallAdapter(Void.class, this.scheduler, this.isAsync, false, true, false, false, false, true);
        }
        boolean z = class0 == Flowable.class;
        boolean z1 = class0 == Single.class;
        boolean z2 = class0 == Maybe.class;
        if(class0 != Observable.class && !z && !z1 && !z2) {
            return null;
        }
        if(!(type0 instanceof ParameterizedType)) {
            if(z) {
                s = "Flowable";
            }
            else if(z1) {
                s = "Single";
            }
            else if(z2) {
                s = "Maybe";
            }
            else {
                s = "Observable";
            }
            throw new IllegalStateException(s + " return type must be parameterized as " + s + "<Foo> or " + s + "<? extends Foo>");
        }
        Type type1 = RxJava2CallAdapterFactory.getParameterUpperBound(0, ((ParameterizedType)type0));
        Class class1 = RxJava2CallAdapterFactory.getRawType(type1);
        if(class1 == Response.class) {
            if((type1 instanceof ParameterizedType)) {
                return new RxJava2CallAdapter(RxJava2CallAdapterFactory.getParameterUpperBound(0, ((ParameterizedType)type1)), this.scheduler, this.isAsync, false, false, z, z1, z2, false);
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        if(class1 == Result.class) {
            if((type1 instanceof ParameterizedType)) {
                return new RxJava2CallAdapter(RxJava2CallAdapterFactory.getParameterUpperBound(0, ((ParameterizedType)type1)), this.scheduler, this.isAsync, true, false, z, z1, z2, false);
            }
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        return new RxJava2CallAdapter(type1, this.scheduler, this.isAsync, false, true, z, z1, z2, false);
    }
}

