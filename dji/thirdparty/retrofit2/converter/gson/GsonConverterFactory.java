package dji.thirdparty.retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import dji.thirdparty.retrofit2.Converter.Factory;
import dji.thirdparty.retrofit2.Converter;
import dji.thirdparty.retrofit2.Retrofit;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

public final class GsonConverterFactory extends Factory {
    private final Gson gson;

    private GsonConverterFactory(Gson gson0) {
    }

    public static GsonConverterFactory create() {
    }

    public static GsonConverterFactory create(Gson gson0) {
    }

    @Override  // dji.thirdparty.retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
        TypeToken typeToken0 = TypeToken.get(type0);
        TypeAdapter typeAdapter0 = this.gson.getAdapter(typeToken0);
        return new GsonRequestBodyConverter(this.gson, typeAdapter0);
    }

    @Override  // dji.thirdparty.retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
    }
}

