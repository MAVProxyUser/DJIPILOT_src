package dji.thirdparty.retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import dji.thirdparty.okhttp3.ResponseBody;
import dji.thirdparty.retrofit2.Converter;
import java.io.IOException;

final class GsonResponseBodyConverter implements Converter {
    private final TypeAdapter adapter;
    private final Gson gson;

    GsonResponseBodyConverter(Gson gson0, TypeAdapter typeAdapter0) {
    }

    public Object convert(ResponseBody responseBody0) throws IOException {
    }

    @Override  // dji.thirdparty.retrofit2.Converter
    public Object convert(Object object0) throws IOException {
    }
}

