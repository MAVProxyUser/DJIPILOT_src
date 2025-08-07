package dji.thirdparty.retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

public interface Converter {
    public static abstract class Factory {
        public Converter requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, Retrofit retrofit0) {
            return null;
        }

        public Converter responseBodyConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
            return null;
        }

        public Converter stringConverter(Type type0, Annotation[] arr_annotation, Retrofit retrofit0) {
        }
    }

    Object convert(Object arg1) throws IOException;
}

