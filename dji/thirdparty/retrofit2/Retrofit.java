package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.Call.Factory;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.OkHttpClient;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

public final class Retrofit {
    public static final class Builder {
        private final List adapterFactories;
        private HttpUrl baseUrl;
        private Factory callFactory;
        private Executor callbackExecutor;
        private final List converterFactories;
        private final Platform platform;
        private boolean validateEagerly;

        public Builder() {
        }

        Builder(Platform platform0) {
        }

        Builder(Retrofit retrofit0) {
            this.converterFactories = new ArrayList();
            this.adapterFactories = new ArrayList();
            this.platform = Platform.get();
            this.callFactory = retrofit0.callFactory;
            this.baseUrl = retrofit0.baseUrl;
            this.converterFactories.addAll(retrofit0.converterFactories);
            this.adapterFactories.addAll(retrofit0.adapterFactories);
            this.adapterFactories.remove(this.adapterFactories.size() - 1);
            this.callbackExecutor = retrofit0.callbackExecutor;
            this.validateEagerly = retrofit0.validateEagerly;
        }

        public Builder addCallAdapterFactory(dji.thirdparty.retrofit2.CallAdapter.Factory callAdapter$Factory0) {
        }

        public Builder addConverterFactory(dji.thirdparty.retrofit2.Converter.Factory converter$Factory0) {
        }

        public Builder baseUrl(HttpUrl httpUrl0) {
            Utils.checkNotNull(httpUrl0, "baseUrl == null");
            List list0 = httpUrl0.pathSegments();
            if("".equals(list0.get(list0.size() - 1))) {
                this.baseUrl = httpUrl0;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl0);
        }

        public Builder baseUrl(String s) {
        }

        public Retrofit build() {
        }

        public Builder callFactory(Factory call$Factory0) {
        }

        public Builder callbackExecutor(Executor executor0) {
        }

        public Builder client(OkHttpClient okHttpClient0) {
        }

        public Builder validateEagerly(boolean z) {
        }
    }

    final List adapterFactories;
    final HttpUrl baseUrl;
    final Factory callFactory;
    final Executor callbackExecutor;
    final List converterFactories;
    private final Map serviceMethodCache;
    final boolean validateEagerly;

    Retrofit(Factory call$Factory0, HttpUrl httpUrl0, List list0, List list1, Executor executor0, boolean z) {
    }

    public HttpUrl baseUrl() {
    }

    public CallAdapter callAdapter(Type type0, Annotation[] arr_annotation) {
    }

    public List callAdapterFactories() {
    }

    public Factory callFactory() {
        return this.callFactory;
    }

    public Executor callbackExecutor() {
    }

    public List converterFactories() {
        return this.converterFactories;
    }

    public Object create(Class class0) {

        class dji.thirdparty.retrofit2.Retrofit.1 implements InvocationHandler {
            private final Platform platform;
            final Class val$service;

            dji.thirdparty.retrofit2.Retrofit.1(Retrofit retrofit0, Class class0) {
            }

            @Override
            public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {
                if(method0.getDeclaringClass() == Object.class) {
                    return method0.invoke(this, arr_object);
                }
                if(this.platform.isDefaultMethod(method0)) {
                    return this.platform.invokeDefaultMethod(method0, this.val$service, object0, arr_object);
                }
                ServiceMethod serviceMethod0 = Retrofit.this.loadServiceMethod(method0);
                OkHttpCall okHttpCall0 = new OkHttpCall(serviceMethod0, arr_object);
                return serviceMethod0.callAdapter.adapt(okHttpCall0);
            }
        }

    }

    private void eagerlyValidateMethods(Class class0) {
    }

    ServiceMethod loadServiceMethod(Method method0) {
    }

    public Builder newBuilder() {
    }

    public CallAdapter nextCallAdapter(dji.thirdparty.retrofit2.CallAdapter.Factory callAdapter$Factory0, Type type0, Annotation[] arr_annotation) {
    }

    public Converter nextRequestBodyConverter(dji.thirdparty.retrofit2.Converter.Factory converter$Factory0, Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1) {
        Utils.checkNotNull(type0, "type == null");
        Utils.checkNotNull(arr_annotation, "parameterAnnotations == null");
        Utils.checkNotNull(arr_annotation1, "methodAnnotations == null");
        int v = this.converterFactories.indexOf(converter$Factory0) + 1;
        int v1 = this.converterFactories.size();
        for(int v2 = v; v2 < v1; ++v2) {
            Converter converter0 = ((dji.thirdparty.retrofit2.Converter.Factory)this.converterFactories.get(v2)).requestBodyConverter(type0, arr_annotation, arr_annotation1, this);
            if(converter0 != null) {
                return converter0;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder("Could not locate RequestBody converter for ");
        stringBuilder0.append(type0);
        stringBuilder0.append(".\n");
        if(converter$Factory0 != null) {
            stringBuilder0.append("  Skipped:");
            for(int v3 = 0; v3 < v; ++v3) {
                stringBuilder0.append("\n   * ");
                stringBuilder0.append(((dji.thirdparty.retrofit2.Converter.Factory)this.converterFactories.get(v3)).getClass().getName());
            }
            stringBuilder0.append('\n');
        }
        stringBuilder0.append("  Tried:");
        int v4 = this.converterFactories.size();
        while(v < v4) {
            stringBuilder0.append("\n   * ");
            stringBuilder0.append(((dji.thirdparty.retrofit2.Converter.Factory)this.converterFactories.get(v)).getClass().getName());
            ++v;
        }
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public Converter nextResponseBodyConverter(dji.thirdparty.retrofit2.Converter.Factory converter$Factory0, Type type0, Annotation[] arr_annotation) {
    }

    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1) {
    }

    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation) {
    }

    public Converter stringConverter(Type type0, Annotation[] arr_annotation) {
    }
}

