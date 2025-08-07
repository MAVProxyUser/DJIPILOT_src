package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Streaming;

final class BuiltInConverters extends Factory {
    static final class BufferingResponseBodyConverter implements Converter {
        static final BufferingResponseBodyConverter INSTANCE;

        static {
        }

        @Override  // retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }

        public ResponseBody convert(ResponseBody responseBody0) throws IOException {
            ResponseBody responseBody1;
            try {
                responseBody1 = Utils.buffer(responseBody0);
            }
            catch(Throwable throwable0) {
                responseBody0.close();
                throw throwable0;
            }
            responseBody0.close();
            return responseBody1;
        }
    }

    static final class RequestBodyConverter implements Converter {
        static final RequestBodyConverter INSTANCE;

        static {
        }

        @Override  // retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }

        public RequestBody convert(RequestBody requestBody0) {
            return requestBody0;
        }
    }

    static final class StreamingResponseBodyConverter implements Converter {
        static final StreamingResponseBodyConverter INSTANCE;

        static {
        }

        @Override  // retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }

        public ResponseBody convert(ResponseBody responseBody0) {
        }
    }

    static final class ToStringConverter implements Converter {
        static final ToStringConverter INSTANCE;

        static {
        }

        @Override  // retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }

        public String convert(Object object0) {
        }
    }

    static final class VoidResponseBodyConverter implements Converter {
        static final VoidResponseBodyConverter INSTANCE;

        static {
        }

        @Override  // retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }

        public Void convert(ResponseBody responseBody0) {
        }
    }

    @Override  // retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
    }

    @Override  // retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
        if(type0 == ResponseBody.class) {
            return Utils.isAnnotationPresent(arr_annotation, Streaming.class) ? StreamingResponseBodyConverter.INSTANCE : BufferingResponseBodyConverter.INSTANCE;
        }
        return type0 == Void.class ? VoidResponseBodyConverter.INSTANCE : null;
    }
}

