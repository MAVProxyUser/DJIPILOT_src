package com.dji.industry.pilot.data.service.converter;

import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.lang.annotation.Annotation;
import okhttp3.ResponseBody;
import retrofit2.Converter;

public class FlightRecordResponseBodyConverter implements Converter {
    private static final String DATA;
    private static final String MESSAGE;
    private TypeAdapter adapter;
    private static final String cTJ;

    FlightRecordResponseBodyConverter(TypeAdapter typeAdapter0, Annotation[] arr_annotation) {
    }

    @Override  // retrofit2.Converter
    public Object convert(Object object0) throws IOException {
    }

    public Object convert(ResponseBody responseBody0) throws IOException {
    }
}

