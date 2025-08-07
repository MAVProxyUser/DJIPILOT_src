package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

final class GsonRequestBodyConverter implements Converter {
    private static final MediaType MEDIA_TYPE;
    private static final Charset UTF_8;
    private final TypeAdapter adapter;
    private final Gson gson;

    static {
    }

    GsonRequestBodyConverter(Gson gson0, TypeAdapter typeAdapter0) {
    }

    @Override  // retrofit2.Converter
    public Object convert(Object object0) throws IOException {
    }

    public RequestBody convert(Object object0) throws IOException {
    }
}

