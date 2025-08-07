package retrofit2.converter.gson;

import com.google.gson.Gson;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.Converter.Factory;
import retrofit2.Converter;
import retrofit2.Retrofit;

public final class GsonConverterFactory extends Factory {
    private final Gson gson;

    private GsonConverterFactory(Gson gson0) {
    }

    public static GsonConverterFactory create() {
    }

    public static GsonConverterFactory create(Gson gson0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
    }
}

