package com.dji.industry.pilot.data.service.converter;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import retrofit2.Converter.Factory;
import retrofit2.Converter;
import retrofit2.Retrofit;

public class ApiErrorAwareConverterFactory extends Factory {
    private final EmptyJsonLenientConverterFactory cTw;

    public ApiErrorAwareConverterFactory(EmptyJsonLenientConverterFactory emptyJsonLenientConverterFactory0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {

        class com.dji.industry.pilot.data.service.converter.ApiErrorAwareConverterFactory.1 implements Converter {
            final Converter cTx;
            final Converter cTy;
            final ApiErrorAwareConverterFactory cTz;

            com.dji.industry.pilot.data.service.converter.ApiErrorAwareConverterFactory.1(ApiErrorAwareConverterFactory apiErrorAwareConverterFactory0, Converter converter0, Converter converter1) {
            }

            @Override  // retrofit2.Converter
            public Object convert(Object object0) throws IOException {
                return this.convert(((ResponseBody)object0));
            }

            public Object convert(ResponseBody responseBody0) throws IOException {
            }
        }

    }
}

