package dji.internal.flighthub.converter;

import com.google.gson.TypeAdapter;
import dji.thirdparty.okhttp3.ResponseBody;
import dji.thirdparty.retrofit2.Converter;
import java.io.IOException;
import java.lang.annotation.Annotation;

final class ServiceGsonResponseBodyConverter implements Converter {
    private static final String DATA;
    private static final String MESSAGE;
    private static final String NULL;
    private TypeAdapter adapter;
    private static final String cTJ;
    private static final String cTK;
    private String cTM;
    private String cTN;
    private String cTO;

    ServiceGsonResponseBodyConverter(TypeAdapter typeAdapter0, Annotation[] arr_annotation) {
    }

    public Object convert(ResponseBody responseBody0) throws IOException {
    }

    @Override  // dji.thirdparty.retrofit2.Converter
    public Object convert(Object object0) throws IOException {
        return this.convert(((ResponseBody)object0));
    }
}

