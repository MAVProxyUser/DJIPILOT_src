package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.Headers;
import java.io.IOException;
import java.util.Map;

abstract class ParameterHandler {
    static final class Body extends ParameterHandler {
        private final Converter converter;

        Body(Converter converter0) {
            this.converter = converter0;
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) {
        }
    }

    static final class Field extends ParameterHandler {
        private final boolean encoded;
        private final String name;
        private final Converter valueConverter;

        Field(String s, Converter converter0, boolean z) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class FieldMap extends ParameterHandler {
        private final boolean encoded;
        private final Converter valueConverter;

        FieldMap(Converter converter0, boolean z) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }

        void apply(RequestBuilder requestBuilder0, Map map0) throws IOException {
        }
    }

    static final class Header extends ParameterHandler {
        private final String name;
        private final Converter valueConverter;

        Header(String s, Converter converter0) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
            if(object0 == null) {
                return;
            }
            String s = (String)this.valueConverter.convert(object0);
            requestBuilder0.addHeader(this.name, s);
        }
    }

    static final class HeaderMap extends ParameterHandler {
        private final Converter valueConverter;

        HeaderMap(Converter converter0) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }

        void apply(RequestBuilder requestBuilder0, Map map0) throws IOException {
        }
    }

    static final class Part extends ParameterHandler {
        private final Converter converter;
        private final Headers headers;

        Part(Headers headers0, Converter converter0) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) {
        }
    }

    static final class PartMap extends ParameterHandler {
        private final String transferEncoding;
        private final Converter valueConverter;

        PartMap(Converter converter0, String s) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }

        void apply(RequestBuilder requestBuilder0, Map map0) throws IOException {
        }
    }

    static final class Path extends ParameterHandler {
        private final boolean encoded;
        private final String name;
        private final Converter valueConverter;

        Path(String s, Converter converter0, boolean z) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class Query extends ParameterHandler {
        private final boolean encoded;
        private final String name;
        private final Converter valueConverter;

        Query(String s, Converter converter0, boolean z) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class QueryMap extends ParameterHandler {
        private final boolean encoded;
        private final Converter valueConverter;

        QueryMap(Converter converter0, boolean z) {
            this.valueConverter = converter0;
            this.encoded = z;
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }

        void apply(RequestBuilder requestBuilder0, Map map0) throws IOException {
        }
    }

    static final class QueryName extends ParameterHandler {
        private final boolean encoded;
        private final Converter nameConverter;

        QueryName(Converter converter0, boolean z) {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class RawPart extends ParameterHandler {
        static final RawPart INSTANCE;

        static {
        }

        void apply(RequestBuilder requestBuilder0, dji.thirdparty.okhttp3.MultipartBody.Part multipartBody$Part0) throws IOException {
        }

        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class RelativeUrl extends ParameterHandler {
        @Override  // dji.thirdparty.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) {
        }
    }

    abstract void apply(RequestBuilder arg1, Object arg2) throws IOException;

    final ParameterHandler array() {

        class dji.thirdparty.retrofit2.ParameterHandler.2 extends ParameterHandler {
            dji.thirdparty.retrofit2.ParameterHandler.2(ParameterHandler parameterHandler0) {
            }

            @Override  // dji.thirdparty.retrofit2.ParameterHandler
            void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
            }
        }

    }

    final ParameterHandler iterable() {

        class dji.thirdparty.retrofit2.ParameterHandler.1 extends ParameterHandler {
            dji.thirdparty.retrofit2.ParameterHandler.1(ParameterHandler parameterHandler0) {
            }

            void apply(RequestBuilder requestBuilder0, Iterable iterable0) throws IOException {
            }

            @Override  // dji.thirdparty.retrofit2.ParameterHandler
            void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
            }
        }

    }
}

