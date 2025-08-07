package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Call.Factory;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

public final class Retrofit {
    public static final class Builder {
        private HttpUrl baseUrl;
        private final List callAdapterFactories;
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
            this.callAdapterFactories = new ArrayList();
            this.platform = Platform.get();
            this.callFactory = retrofit0.callFactory;
            this.baseUrl = retrofit0.baseUrl;
            this.converterFactories.addAll(retrofit0.converterFactories);
            this.converterFactories.remove(0);
            this.callAdapterFactories.addAll(retrofit0.callAdapterFactories);
            this.callAdapterFactories.remove(this.callAdapterFactories.size() - 1);
            this.callbackExecutor = retrofit0.callbackExecutor;
            this.validateEagerly = retrofit0.validateEagerly;
        }

        public Builder addCallAdapterFactory(retrofit2.CallAdapter.Factory callAdapter$Factory0) {
        }

        public Builder addConverterFactory(retrofit2.Converter.Factory converter$Factory0) {
        }

        public Builder baseUrl(String s) {
        }

        public Builder baseUrl(HttpUrl httpUrl0) {
        }

        public Retrofit build() {
            if(this.baseUrl != null) {
                Factory call$Factory0 = this.callFactory;
                if(call$Factory0 == null) {
                    call$Factory0 = new OkHttpClient();
                }
                Executor executor0 = this.callbackExecutor == null ? this.platform.defaultCallbackExecutor() : this.callbackExecutor;
                ArrayList arrayList0 = new ArrayList(this.callAdapterFactories);
                arrayList0.add(this.platform.defaultCallAdapterFactory(executor0));
                ArrayList arrayList1 = new ArrayList(this.converterFactories.size() + 1);
                arrayList1.add(new BuiltInConverters());
                arrayList1.addAll(this.converterFactories);
                return new Retrofit(call$Factory0, this.baseUrl, Collections.unmodifiableList(arrayList1), Collections.unmodifiableList(arrayList0), executor0, this.validateEagerly);
            }
            throw new IllegalStateException("Base URL required.");
        }

        public List callAdapterFactories() {
        }

        public Builder callFactory(Factory call$Factory0) {
        }

        public Builder callbackExecutor(Executor executor0) {
            this.callbackExecutor = (Executor)Utils.checkNotNull(executor0, "executor == null");
            return this;
        }

        public Builder client(OkHttpClient okHttpClient0) {
        }

        public List converterFactories() {
        }

        public Builder validateEagerly(boolean z) {
        }
    }

    final HttpUrl baseUrl;
    final List callAdapterFactories;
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
    }

    public Executor callbackExecutor() {
    }

    public List converterFactories() {
    }

    public Object create(Class class0) {

        class retrofit2.Retrofit.1 implements InvocationHandler {
            private final Platform platform;
            final Class val$service;

            retrofit2.Retrofit.1(Class class0) {
                Retrofit.this = retrofit0;
                this.val$service = class0;
                super();
                this.platform = Platform.get();
            }

            @Override
            public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {
            }
        }

    }

    private void eagerlyValidateMethods(Class class0) {
    }

    ServiceMethod loadServiceMethod(Method method0) {
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public CallAdapter nextCallAdapter(@Nullable retrofit2.CallAdapter.Factory callAdapter$Factory0, Type type0, Annotation[] arr_annotation) {
        Utils.checkNotNull(type0, "returnType == null");
        Utils.checkNotNull(arr_annotation, "annotations == null");
        int v = this.callAdapterFactories.indexOf(callAdapter$Factory0) + 1;
        int v1 = this.callAdapterFactories.size();
        for(int v2 = v; v2 < v1; ++v2) {
            CallAdapter callAdapter0 = ((retrofit2.CallAdapter.Factory)this.callAdapterFactories.get(v2)).get(type0, arr_annotation, this);
            if(callAdapter0 != null) {
                return callAdapter0;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder("Could not locate call adapter for ");
        stringBuilder0.append(type0);
        stringBuilder0.append(".\n");
        if(callAdapter$Factory0 != null) {
            stringBuilder0.append("  Skipped:");
            for(int v3 = 0; v3 < v; ++v3) {
                stringBuilder0.append("\n   * ");
                stringBuilder0.append(((retrofit2.CallAdapter.Factory)this.callAdapterFactories.get(v3)).getClass().getName());
            }
            stringBuilder0.append('\n');
        }
        stringBuilder0.append("  Tried:");
        int v4 = this.callAdapterFactories.size();
        while(v < v4) {
            stringBuilder0.append("\n   * ");
            stringBuilder0.append(((retrofit2.CallAdapter.Factory)this.callAdapterFactories.get(v)).getClass().getName());
            ++v;
        }
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public Converter nextRequestBodyConverter(retrofit2.Converter.Factory converter$Factory0, Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1) {
    }

    public Converter nextResponseBodyConverter(@Nullable retrofit2.Converter.Factory converter$Factory0, Type type0, Annotation[] arr_annotation) {
        Utils.checkNotNull(type0, "type == null");
        Utils.checkNotNull(arr_annotation, "annotations == null");
        int v = this.converterFactories.indexOf(converter$Factory0) + 1;
        int v1 = this.converterFactories.size();
        for(int v2 = v; v2 < v1; ++v2) {
            Converter converter0 = ((retrofit2.Converter.Factory)this.converterFactories.get(v2)).responseBodyConverter(type0, arr_annotation, this);
            if(converter0 != null) {
                return converter0;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder("Could not locate ResponseBody converter for ");
        stringBuilder0.append(type0);
        stringBuilder0.append(".\n");
        if(converter$Factory0 != null) {
            stringBuilder0.append("  Skipped:");
            for(int v3 = 0; v3 < v; ++v3) {
                stringBuilder0.append("\n   * ");
                stringBuilder0.append(((retrofit2.Converter.Factory)this.converterFactories.get(v3)).getClass().getName());
            }
            stringBuilder0.append('\n');
        }
        stringBuilder0.append("  Tried:");
        int v4 = this.converterFactories.size();
        while(v < v4) {
            stringBuilder0.append("\n   * ");
            stringBuilder0.append(((retrofit2.Converter.Factory)this.converterFactories.get(v)).getClass().getName());
            ++v;
        }
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1) {
        return this.nextRequestBodyConverter(null, type0, arr_annotation, arr_annotation1);
    }

    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation) {
    }

    public Converter stringConverter(Type type0, Annotation[] arr_annotation) {
    }
}

