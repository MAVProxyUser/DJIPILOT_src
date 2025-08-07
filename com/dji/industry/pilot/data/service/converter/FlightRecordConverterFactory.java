package com.dji.industry.pilot.data.service.converter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.Converter.Factory;
import retrofit2.Converter;
import retrofit2.Retrofit;

public final class FlightRecordConverterFactory extends Factory {
    private final Gson gson;

    private FlightRecordConverterFactory(Gson gson0) {
    }

    public static FlightRecordConverterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gson gson0) {
    }

    public static FlightRecordConverterFactory ajn() {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
        TypeToken typeToken0 = TypeToken.get(type0);
        return new FlightRecordResponseBodyConverter(this.gson.getAdapter(typeToken0), arr_annotation);
    }
}

