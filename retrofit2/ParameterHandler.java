package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Map.Entry;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.Headers;

abstract class ParameterHandler {
    static final class Body extends ParameterHandler {
        private final Converter converter;

        Body(Converter converter0) {
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) {
        }
    }

    static final class Field extends ParameterHandler {
        private final boolean encoded;
        private final String name;
        private final Converter valueConverter;

        Field(String s, Converter converter0, boolean z) {
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class FieldMap extends ParameterHandler {
        private final boolean encoded;
        private final Converter valueConverter;

        FieldMap(Converter converter0, boolean z) {
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, @Nullable Object object0) throws IOException {
            this.apply(requestBuilder0, ((Map)object0));
        }

        void apply(RequestBuilder requestBuilder0, Map map0) throws IOException {
        }
    }

    static final class Header extends ParameterHandler {
        private final String name;
        private final Converter valueConverter;

        Header(String s, Converter converter0) {
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class HeaderMap extends ParameterHandler {
        private final Converter valueConverter;

        HeaderMap(Converter converter0) {
            this.valueConverter = converter0;
        }

        @Override  // retrofit2.ParameterHandler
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

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) {
        }
    }

    static final class PartMap extends ParameterHandler {
        private final String transferEncoding;
        private final Converter valueConverter;

        PartMap(Converter converter0, String s) {
        }

        @Override  // retrofit2.ParameterHandler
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

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class Query extends ParameterHandler {
        private final boolean encoded;
        private final String name;
        private final Converter valueConverter;

        Query(String s, Converter converter0, boolean z) {
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class QueryMap extends ParameterHandler {
        private final boolean encoded;
        private final Converter valueConverter;

        QueryMap(Converter converter0, boolean z) {
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }

        void apply(RequestBuilder requestBuilder0, @Nullable Map map0) throws IOException {
            if(map0 != null) {
                for(Object object0: map0.entrySet()) {
                    String s = (String)((Map.Entry)object0).getKey();
                    if(s != null) {
                        Object object1 = ((Map.Entry)object0).getValue();
                        if(object1 != null) {
                            String s1 = (String)this.valueConverter.convert(object1);
                            if(s1 != null) {
                                requestBuilder0.addQueryParam(s, s1, this.encoded);
                                continue;
                            }
                            throw new IllegalArgumentException("Query map value \'" + object1 + "\' converted to null by " + this.valueConverter.getClass().getName() + " for key \'" + s + "\'.");
                        }
                        throw new IllegalArgumentException("Query map contained null value for key \'" + s + "\'.");
                    }
                    throw new IllegalArgumentException("Query map contained null key.");
                }
                return;
            }
            throw new IllegalArgumentException("Query map was null.");
        }
    }

    static final class QueryName extends ParameterHandler {
        private final boolean encoded;
        private final Converter nameConverter;

        QueryName(Converter converter0, boolean z) {
            this.nameConverter = converter0;
            this.encoded = z;
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }
    }

    static final class RawPart extends ParameterHandler {
        static final RawPart INSTANCE;

        static {
        }

        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
        }

        void apply(RequestBuilder requestBuilder0, okhttp3.MultipartBody.Part multipartBody$Part0) {
        }
    }

    static final class RelativeUrl extends ParameterHandler {
        @Override  // retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder0, Object object0) {
        }
    }

    abstract void apply(RequestBuilder arg1, Object arg2) throws IOException;

    final ParameterHandler array() {

        class retrofit2.ParameterHandler.2 extends ParameterHandler {
            retrofit2.ParameterHandler.2(ParameterHandler parameterHandler0) {
            }

            @Override  // retrofit2.ParameterHandler
            void apply(RequestBuilder requestBuilder0, @Nullable Object object0) throws IOException {
                if(object0 == null) {
                    return;
                }
                int v1 = Array.getLength(object0);
                for(int v = 0; v < v1; ++v) {
                    Object object1 = Array.get(object0, v);
                    ParameterHandler.this.apply(requestBuilder0, object1);
                }
            }
        }

    }

    final ParameterHandler iterable() {

        class retrofit2.ParameterHandler.1 extends ParameterHandler {
            retrofit2.ParameterHandler.1(ParameterHandler parameterHandler0) {
            }

            void apply(RequestBuilder requestBuilder0, @Nullable Iterable iterable0) throws IOException {
                if(iterable0 == null) {
                    return;
                }
                for(Object object0: iterable0) {
                    ParameterHandler.this.apply(requestBuilder0, object0);
                }
            }

            @Override  // retrofit2.ParameterHandler
            void apply(RequestBuilder requestBuilder0, Object object0) throws IOException {
            }
        }

    }
}

