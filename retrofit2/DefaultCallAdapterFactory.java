package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

final class DefaultCallAdapterFactory extends Factory {
    static final Factory INSTANCE;

    static {
    }

    @Override  // retrofit2.CallAdapter$Factory
    public CallAdapter get(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {

        class retrofit2.DefaultCallAdapterFactory.1 implements CallAdapter {
            final Type val$responseType;

            retrofit2.DefaultCallAdapterFactory.1(DefaultCallAdapterFactory defaultCallAdapterFactory0, Type type0) {
            }

            @Override  // retrofit2.CallAdapter
            public Object adapt(Call call0) {
            }

            public Call adapt(Call call0) {
            }

            @Override  // retrofit2.CallAdapter
            public Type responseType() {
            }
        }

    }
}

