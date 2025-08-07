package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

final class GsonResponseBodyConverter implements Converter {
    private final TypeAdapter adapter;
    private final Gson gson;

    GsonResponseBodyConverter(Gson gson0, TypeAdapter typeAdapter0) {
    }

    @Override  // retrofit2.Converter
    public Object convert(Object object0) throws IOException {
    }

    public Object convert(ResponseBody responseBody0) throws IOException {
    }
}

