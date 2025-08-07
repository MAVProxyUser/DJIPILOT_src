package com.dji.industry.pilot.data.service.converter;

import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.lang.annotation.Annotation;
import okhttp3.ResponseBody;
import retrofit2.Converter;

final class ServiceGsonResponseBodyConverter implements Converter {
    private static final String DATA;
    private static final String MESSAGE;
    private static final String NULL;
    private TypeAdapter adapter;
    private static final String cTJ;
    private static final String cTK;
    private static final String cTL;
    private String cTM;
    private String cTN;
    private String cTO;

    ServiceGsonResponseBodyConverter(TypeAdapter typeAdapter0, Annotation[] arr_annotation) {
    }

    @Override  // retrofit2.Converter
    public Object convert(Object object0) throws IOException {
    }

    public Object convert(ResponseBody responseBody0) throws IOException {
    }
}

