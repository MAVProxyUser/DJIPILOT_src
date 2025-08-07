package retrofit2.adapter.rxjava2;

import io.reactivex.Scheduler;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.CallAdapter.Factory;
import retrofit2.CallAdapter;
import retrofit2.Retrofit;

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

    @Override  // retrofit2.CallAdapter$Factory
    public CallAdapter get(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
    }
}

