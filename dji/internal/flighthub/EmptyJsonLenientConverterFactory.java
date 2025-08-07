package dji.internal.flighthub;

import dji.internal.flighthub.converter.ServiceGsonConverterFactory;
import dji.thirdparty.okhttp3.ResponseBody;
import dji.thirdparty.retrofit2.Converter.Factory;
import dji.thirdparty.retrofit2.Converter;
import dji.thirdparty.retrofit2.Retrofit;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

public class EmptyJsonLenientConverterFactory extends Factory {
    private final ServiceGsonConverterFactory jwL;

    public EmptyJsonLenientConverterFactory(ServiceGsonConverterFactory serviceGsonConverterFactory0) {
    }

    @Override  // dji.thirdparty.retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
        return this.jwL.requestBodyConverter(type0, arr_annotation, arr_annotation1, retrofit0);
    }

    @Override  // dji.thirdparty.retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {

        class dji.internal.flighthub.EmptyJsonLenientConverterFactory.1 implements Converter {
            final Converter jwM;
            final EmptyJsonLenientConverterFactory jwN;

            dji.internal.flighthub.EmptyJsonLenientConverterFactory.1(EmptyJsonLenientConverterFactory emptyJsonLenientConverterFactory0, Converter converter0) {
            }

            public Object convert(ResponseBody responseBody0) throws IOException {
            }

            @Override  // dji.thirdparty.retrofit2.Converter
            public Object convert(Object object0) throws IOException {
            }
        }

    }
}

