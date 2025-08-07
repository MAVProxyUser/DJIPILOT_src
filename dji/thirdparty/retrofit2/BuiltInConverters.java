package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.RequestBody;
import dji.thirdparty.okhttp3.ResponseBody;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

final class BuiltInConverters extends Factory {
    static final class BufferingResponseBodyConverter implements Converter {
        static final BufferingResponseBodyConverter INSTANCE;

        static {
        }

        public ResponseBody convert(ResponseBody responseBody0) throws IOException {
        }

        @Override  // dji.thirdparty.retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }
    }

    static final class RequestBodyConverter implements Converter {
        static final RequestBodyConverter INSTANCE;

        static {
        }

        public RequestBody convert(RequestBody requestBody0) throws IOException {
        }

        @Override  // dji.thirdparty.retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }
    }

    static final class StreamingResponseBodyConverter implements Converter {
        static final StreamingResponseBodyConverter INSTANCE;

        static {
        }

        public ResponseBody convert(ResponseBody responseBody0) throws IOException {
            return responseBody0;
        }

        @Override  // dji.thirdparty.retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }
    }

    static final class ToStringConverter implements Converter {
        static final ToStringConverter INSTANCE;

        static {
        }

        @Override  // dji.thirdparty.retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }

        public String convert(Object object0) {
            return object0.toString();
        }
    }

    static final class VoidResponseBodyConverter implements Converter {
        static final VoidResponseBodyConverter INSTANCE;

        static {
            VoidResponseBodyConverter.INSTANCE = new VoidResponseBodyConverter();
        }

        @Override  // dji.thirdparty.retrofit2.Converter
        public Object convert(Object object0) throws IOException {
        }

        public Void convert(ResponseBody responseBody0) throws IOException {
        }
    }

    @Override  // dji.thirdparty.retrofit2.Converter$Factory
    public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
        Class class0 = Utils.getRawType(type0);
        return RequestBody.class.isAssignableFrom(class0) ? RequestBodyConverter.INSTANCE : null;
    }

    @Override  // dji.thirdparty.retrofit2.Converter$Factory
    public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
    }
}

