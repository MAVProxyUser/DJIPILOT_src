package dji.thirdparty.retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

final class DefaultCallAdapterFactory extends Factory {
    static final Factory INSTANCE;

    static {
        DefaultCallAdapterFactory.INSTANCE = new DefaultCallAdapterFactory();
    }

    @Override  // dji.thirdparty.retrofit2.CallAdapter$Factory
    public CallAdapter get(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {

        class dji.thirdparty.retrofit2.DefaultCallAdapterFactory.1 implements CallAdapter {
            final Type val$responseType;

            dji.thirdparty.retrofit2.DefaultCallAdapterFactory.1(DefaultCallAdapterFactory defaultCallAdapterFactory0, Type type0) {
            }

            public Call adapt(Call call0) {
            }

            @Override  // dji.thirdparty.retrofit2.CallAdapter
            public Object adapt(Call call0) {
            }

            @Override  // dji.thirdparty.retrofit2.CallAdapter
            public Type responseType() {
            }
        }

    }
}

