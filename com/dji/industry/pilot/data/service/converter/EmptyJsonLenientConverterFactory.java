package com.dji.industry.pilot.data.service.converter;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import retrofit2.Converter.Factory;
import retrofit2.Converter;
import retrofit2.Retrofit;

public class EmptyJsonLenientConverterFactory extends Factory {
    private final ServiceGsonConverterFactory cTA;

    public EmptyJsonLenientConverterFactory(ServiceGsonConverterFactory serviceGsonConverterFactory0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
        return new Converter(this.cTA.responseBodyConverter(type0, arr_annotation, retrofit0)) {
            final EmptyJsonLenientConverterFactory cTB;
            final Converter cTy;

            {
                EmptyJsonLenientConverterFactory.this = emptyJsonLenientConverterFactory0;
                this.cTy = converter0;
                super();
            }

            @Override  // retrofit2.Converter
            public Object convert(Object object0) throws IOException {
            }

            public Object convert(ResponseBody responseBody0) throws IOException {
            }
        };
    }
}

