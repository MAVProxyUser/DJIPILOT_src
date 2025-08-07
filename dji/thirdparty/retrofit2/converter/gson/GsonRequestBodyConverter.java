package dji.thirdparty.retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.RequestBody;
import dji.thirdparty.retrofit2.Converter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okio.Buffer;
import okio.ByteString;

final class GsonRequestBodyConverter implements Converter {
    private static final MediaType MEDIA_TYPE;
    private static final Charset UTF_8;
    private final TypeAdapter adapter;
    private final Gson gson;

    static {
        GsonRequestBodyConverter.MEDIA_TYPE = MediaType.parse("application/json; charset=UTF-8");
        GsonRequestBodyConverter.UTF_8 = Charset.forName("UTF-8");
    }

    GsonRequestBodyConverter(Gson gson0, TypeAdapter typeAdapter0) {
    }

    public RequestBody convert(Object object0) throws IOException {
        Buffer buffer0 = new Buffer();
        OutputStreamWriter outputStreamWriter0 = new OutputStreamWriter(buffer0.outputStream(), GsonRequestBodyConverter.UTF_8);
        JsonWriter jsonWriter0 = this.gson.newJsonWriter(outputStreamWriter0);
        this.adapter.write(jsonWriter0, object0);
        jsonWriter0.close();
        ByteString byteString0 = buffer0.readByteString();
        return RequestBody.create(GsonRequestBodyConverter.MEDIA_TYPE, byteString0);
    }

    @Override  // dji.thirdparty.retrofit2.Converter
    public Object convert(Object object0) throws IOException {
    }
}

