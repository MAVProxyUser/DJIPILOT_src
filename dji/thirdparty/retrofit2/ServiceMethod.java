package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.Call.Factory;
import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.ResponseBody;
import dji.thirdparty.retrofit2.http.Body;
import dji.thirdparty.retrofit2.http.Field;
import dji.thirdparty.retrofit2.http.FieldMap;
import dji.thirdparty.retrofit2.http.Header;
import dji.thirdparty.retrofit2.http.HeaderMap;
import dji.thirdparty.retrofit2.http.Part;
import dji.thirdparty.retrofit2.http.PartMap;
import dji.thirdparty.retrofit2.http.Path;
import dji.thirdparty.retrofit2.http.Query;
import dji.thirdparty.retrofit2.http.QueryMap;
import dji.thirdparty.retrofit2.http.QueryName;
import dji.thirdparty.retrofit2.http.Url;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

final class ServiceMethod {
    static final class Builder {
        CallAdapter callAdapter;
        MediaType contentType;
        boolean gotBody;
        boolean gotField;
        boolean gotPart;
        boolean gotPath;
        boolean gotQuery;
        boolean gotUrl;
        boolean hasBody;
        Headers headers;
        String httpMethod;
        boolean isFormEncoded;
        boolean isMultipart;
        final Method method;
        final Annotation[] methodAnnotations;
        final Annotation[][] parameterAnnotationsArray;
        ParameterHandler[] parameterHandlers;
        final Type[] parameterTypes;
        String relativeUrl;
        Set relativeUrlParamNames;
        Converter responseConverter;
        Type responseType;
        final Retrofit retrofit;

        Builder(Retrofit retrofit0, Method method0) {
        }

        public ServiceMethod build() {
        }

        private CallAdapter createCallAdapter() {
        }

        private Converter createResponseConverter() {
            Annotation[] arr_annotation = this.method.getAnnotations();
            try {
                return this.retrofit.responseBodyConverter(this.responseType, arr_annotation);
            }
            catch(RuntimeException runtimeException0) {
                throw this.methodError(runtimeException0, "Unable to create converter for %s", new Object[]{this.responseType});
            }
        }

        private RuntimeException methodError(String s, Object[] arr_object) {
        }

        private RuntimeException methodError(Throwable throwable0, String s, Object[] arr_object) {
        }

        private RuntimeException parameterError(int v, String s, Object[] arr_object) {
        }

        private RuntimeException parameterError(Throwable throwable0, int v, String s, Object[] arr_object) {
        }

        private Headers parseHeaders(String[] arr_s) {
        }

        private void parseHttpMethodAndPath(String s, String s1, boolean z) {
            String s2 = this.httpMethod;
            if(s2 == null) {
                this.httpMethod = s;
                this.hasBody = z;
                if(s1.isEmpty()) {
                    return;
                }
                int v = s1.indexOf(0x3F);
                if(v != -1 && v < s1.length() - 1) {
                    String s3 = s1.substring(v + 1);
                    if(!ServiceMethod.PARAM_URL_REGEX.matcher(s3).find()) {
                        this.relativeUrl = s1;
                        this.relativeUrlParamNames = ServiceMethod.parsePathParameters(s1);
                        return;
                    }
                    throw this.methodError("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", new Object[]{s3});
                }
                this.relativeUrl = s1;
                this.relativeUrlParamNames = ServiceMethod.parsePathParameters(s1);
                return;
            }
            throw this.methodError("Only one HTTP method is allowed. Found: %s and %s.", new Object[]{s2, s});
        }

        private void parseMethodAnnotation(Annotation annotation0) {
        }

        private ParameterHandler parseParameter(int v, Type type0, Annotation[] arr_annotation) {
        }

        private ParameterHandler parseParameterAnnotation(int v, Type type0, Annotation[] arr_annotation, Annotation annotation0) {
            Converter converter1;
            if((annotation0 instanceof Url)) {
                if(!this.gotUrl) {
                    if(!this.gotPath) {
                        if(!this.gotQuery) {
                            if(this.relativeUrl == null) {
                                this.gotUrl = true;
                                if(type0 != HttpUrl.class && type0 != String.class && type0 != URI.class && (!(type0 instanceof Class) || !"android.net.Uri".equals(((Class)type0).getName()))) {
                                    throw this.parameterError(v, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                return new RelativeUrl();
                            }
                            throw this.parameterError(v, "@Url cannot be used with @%s URL", new Object[]{this.httpMethod});
                        }
                        throw this.parameterError(v, "A @Url parameter must not come after a @Query", new Object[0]);
                    }
                    throw this.parameterError(v, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw this.parameterError(v, "Multiple @Url method annotations found.", new Object[0]);
            }
            if((annotation0 instanceof Path)) {
                if(!this.gotQuery) {
                    if(!this.gotUrl) {
                        if(this.relativeUrl != null) {
                            this.gotPath = true;
                            String s = ((Path)annotation0).value();
                            this.validatePathName(v, s);
                            return new dji.thirdparty.retrofit2.ParameterHandler.Path(s, this.retrofit.stringConverter(type0, arr_annotation), ((Path)annotation0).encoded());
                        }
                        throw this.parameterError(v, "@Path can only be used with relative url on @%s", new Object[]{this.httpMethod});
                    }
                    throw this.parameterError(v, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw this.parameterError(v, "A @Path parameter must not come after a @Query.", new Object[0]);
            }
            if((annotation0 instanceof Query)) {
                String s1 = ((Query)annotation0).value();
                boolean z = ((Query)annotation0).encoded();
                Class class0 = Utils.getRawType(type0);
                this.gotQuery = true;
                if(Iterable.class.isAssignableFrom(class0)) {
                    if((type0 instanceof ParameterizedType)) {
                        Type type1 = Utils.getParameterUpperBound(0, ((ParameterizedType)type0));
                        return new dji.thirdparty.retrofit2.ParameterHandler.Query(s1, this.retrofit.stringConverter(type1, arr_annotation), z).iterable();
                    }
                    throw this.parameterError(v, class0.getSimpleName() + " must include generic type (e.g., " + class0.getSimpleName() + "<String>)", new Object[0]);
                }
                return class0.isArray() ? new dji.thirdparty.retrofit2.ParameterHandler.Query(s1, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(class0.getComponentType()), arr_annotation), z).array() : new dji.thirdparty.retrofit2.ParameterHandler.Query(s1, this.retrofit.stringConverter(type0, arr_annotation), z);
            }
            if((annotation0 instanceof QueryName)) {
                boolean z1 = ((QueryName)annotation0).encoded();
                Class class1 = Utils.getRawType(type0);
                this.gotQuery = true;
                if(Iterable.class.isAssignableFrom(class1)) {
                    if((type0 instanceof ParameterizedType)) {
                        Type type2 = Utils.getParameterUpperBound(0, ((ParameterizedType)type0));
                        return new dji.thirdparty.retrofit2.ParameterHandler.QueryName(this.retrofit.stringConverter(type2, arr_annotation), z1).iterable();
                    }
                    throw this.parameterError(v, class1.getSimpleName() + " must include generic type (e.g., " + class1.getSimpleName() + "<String>)", new Object[0]);
                }
                return class1.isArray() ? new dji.thirdparty.retrofit2.ParameterHandler.QueryName(this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(class1.getComponentType()), arr_annotation), z1).array() : new dji.thirdparty.retrofit2.ParameterHandler.QueryName(this.retrofit.stringConverter(type0, arr_annotation), z1);
            }
            if((annotation0 instanceof QueryMap)) {
                Class class2 = Utils.getRawType(type0);
                if(Map.class.isAssignableFrom(class2)) {
                    Type type3 = Utils.getSupertype(type0, class2, Map.class);
                    if((type3 instanceof ParameterizedType)) {
                        Type type4 = Utils.getParameterUpperBound(0, ((ParameterizedType)type3));
                        if(String.class == type4) {
                            Type type5 = Utils.getParameterUpperBound(1, ((ParameterizedType)type3));
                            return new dji.thirdparty.retrofit2.ParameterHandler.QueryMap(this.retrofit.stringConverter(type5, arr_annotation), ((QueryMap)annotation0).encoded());
                        }
                        throw this.parameterError(v, "@QueryMap keys must be of type String: " + type4, new Object[0]);
                    }
                    throw this.parameterError(v, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw this.parameterError(v, "@QueryMap parameter type must be Map.", new Object[0]);
            }
            if((annotation0 instanceof Header)) {
                String s2 = ((Header)annotation0).value();
                Class class3 = Utils.getRawType(type0);
                if(Iterable.class.isAssignableFrom(class3)) {
                    if((type0 instanceof ParameterizedType)) {
                        Type type6 = Utils.getParameterUpperBound(0, ((ParameterizedType)type0));
                        return new dji.thirdparty.retrofit2.ParameterHandler.Header(s2, this.retrofit.stringConverter(type6, arr_annotation)).iterable();
                    }
                    throw this.parameterError(v, class3.getSimpleName() + " must include generic type (e.g., " + class3.getSimpleName() + "<String>)", new Object[0]);
                }
                return class3.isArray() ? new dji.thirdparty.retrofit2.ParameterHandler.Header(s2, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(class3.getComponentType()), arr_annotation)).array() : new dji.thirdparty.retrofit2.ParameterHandler.Header(s2, this.retrofit.stringConverter(type0, arr_annotation));
            }
            if((annotation0 instanceof HeaderMap)) {
                Class class4 = Utils.getRawType(type0);
                if(Map.class.isAssignableFrom(class4)) {
                    Type type7 = Utils.getSupertype(type0, class4, Map.class);
                    if((type7 instanceof ParameterizedType)) {
                        Type type8 = Utils.getParameterUpperBound(0, ((ParameterizedType)type7));
                        if(String.class == type8) {
                            Type type9 = Utils.getParameterUpperBound(1, ((ParameterizedType)type7));
                            return new dji.thirdparty.retrofit2.ParameterHandler.HeaderMap(this.retrofit.stringConverter(type9, arr_annotation));
                        }
                        throw this.parameterError(v, "@HeaderMap keys must be of type String: " + type8, new Object[0]);
                    }
                    throw this.parameterError(v, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw this.parameterError(v, "@HeaderMap parameter type must be Map.", new Object[0]);
            }
            if((annotation0 instanceof Field)) {
                if(this.isFormEncoded) {
                    String s3 = ((Field)annotation0).value();
                    boolean z2 = ((Field)annotation0).encoded();
                    this.gotField = true;
                    Class class5 = Utils.getRawType(type0);
                    if(Iterable.class.isAssignableFrom(class5)) {
                        if((type0 instanceof ParameterizedType)) {
                            Type type10 = Utils.getParameterUpperBound(0, ((ParameterizedType)type0));
                            return new dji.thirdparty.retrofit2.ParameterHandler.Field(s3, this.retrofit.stringConverter(type10, arr_annotation), z2).iterable();
                        }
                        throw this.parameterError(v, class5.getSimpleName() + " must include generic type (e.g., " + class5.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return class5.isArray() ? new dji.thirdparty.retrofit2.ParameterHandler.Field(s3, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(class5.getComponentType()), arr_annotation), z2).array() : new dji.thirdparty.retrofit2.ParameterHandler.Field(s3, this.retrofit.stringConverter(type0, arr_annotation), z2);
                }
                throw this.parameterError(v, "@Field parameters can only be used with form encoding.", new Object[0]);
            }
            if((annotation0 instanceof FieldMap)) {
                if(this.isFormEncoded) {
                    Class class6 = Utils.getRawType(type0);
                    if(Map.class.isAssignableFrom(class6)) {
                        Type type11 = Utils.getSupertype(type0, class6, Map.class);
                        if((type11 instanceof ParameterizedType)) {
                            Type type12 = Utils.getParameterUpperBound(0, ((ParameterizedType)type11));
                            if(String.class == type12) {
                                Type type13 = Utils.getParameterUpperBound(1, ((ParameterizedType)type11));
                                Converter converter0 = this.retrofit.stringConverter(type13, arr_annotation);
                                this.gotField = true;
                                return new dji.thirdparty.retrofit2.ParameterHandler.FieldMap(converter0, ((FieldMap)annotation0).encoded());
                            }
                            throw this.parameterError(v, "@FieldMap keys must be of type String: " + type12, new Object[0]);
                        }
                        throw this.parameterError(v, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw this.parameterError(v, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw this.parameterError(v, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            }
            if((annotation0 instanceof Part)) {
                if(this.isMultipart) {
                    this.gotPart = true;
                    String s4 = ((Part)annotation0).value();
                    Class class7 = Utils.getRawType(type0);
                    if(s4.isEmpty()) {
                        if(Iterable.class.isAssignableFrom(class7)) {
                            if((type0 instanceof ParameterizedType)) {
                                Class class8 = Utils.getRawType(Utils.getParameterUpperBound(0, ((ParameterizedType)type0)));
                                if(dji.thirdparty.okhttp3.MultipartBody.Part.class.isAssignableFrom(class8)) {
                                    return RawPart.INSTANCE.iterable();
                                }
                                throw this.parameterError(v, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            throw this.parameterError(v, class7.getSimpleName() + " must include generic type (e.g., " + class7.getSimpleName() + "<String>)", new Object[0]);
                        }
                        if(class7.isArray()) {
                            if(dji.thirdparty.okhttp3.MultipartBody.Part.class.isAssignableFrom(class7.getComponentType())) {
                                return RawPart.INSTANCE.array();
                            }
                            throw this.parameterError(v, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if(dji.thirdparty.okhttp3.MultipartBody.Part.class.isAssignableFrom(class7)) {
                            return RawPart.INSTANCE;
                        }
                        throw this.parameterError(v, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    Headers headers0 = Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + s4 + "\"", "Content-Transfer-Encoding", ((Part)annotation0).encoding()});
                    if(Iterable.class.isAssignableFrom(class7)) {
                        if((type0 instanceof ParameterizedType)) {
                            Type type14 = Utils.getParameterUpperBound(0, ((ParameterizedType)type0));
                            Class class9 = Utils.getRawType(type14);
                            if(!dji.thirdparty.okhttp3.MultipartBody.Part.class.isAssignableFrom(class9)) {
                                return new dji.thirdparty.retrofit2.ParameterHandler.Part(headers0, this.retrofit.requestBodyConverter(type14, arr_annotation, this.methodAnnotations)).iterable();
                            }
                            throw this.parameterError(v, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        throw this.parameterError(v, class7.getSimpleName() + " must include generic type (e.g., " + class7.getSimpleName() + "<String>)", new Object[0]);
                    }
                    if(class7.isArray()) {
                        Class class10 = ServiceMethod.boxIfPrimitive(class7.getComponentType());
                        if(!dji.thirdparty.okhttp3.MultipartBody.Part.class.isAssignableFrom(class10)) {
                            return new dji.thirdparty.retrofit2.ParameterHandler.Part(headers0, this.retrofit.requestBodyConverter(class10, arr_annotation, this.methodAnnotations)).array();
                        }
                        throw this.parameterError(v, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    if(!dji.thirdparty.okhttp3.MultipartBody.Part.class.isAssignableFrom(class7)) {
                        return new dji.thirdparty.retrofit2.ParameterHandler.Part(headers0, this.retrofit.requestBodyConverter(type0, arr_annotation, this.methodAnnotations));
                    }
                    throw this.parameterError(v, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                throw this.parameterError(v, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            if((annotation0 instanceof PartMap)) {
                if(this.isMultipart) {
                    this.gotPart = true;
                    Class class11 = Utils.getRawType(type0);
                    if(Map.class.isAssignableFrom(class11)) {
                        Type type15 = Utils.getSupertype(type0, class11, Map.class);
                        if((type15 instanceof ParameterizedType)) {
                            Type type16 = Utils.getParameterUpperBound(0, ((ParameterizedType)type15));
                            if(String.class == type16) {
                                Type type17 = Utils.getParameterUpperBound(1, ((ParameterizedType)type15));
                                Class class12 = Utils.getRawType(type17);
                                if(!dji.thirdparty.okhttp3.MultipartBody.Part.class.isAssignableFrom(class12)) {
                                    return new dji.thirdparty.retrofit2.ParameterHandler.PartMap(this.retrofit.requestBodyConverter(type17, arr_annotation, this.methodAnnotations), ((PartMap)annotation0).encoding());
                                }
                                throw this.parameterError(v, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            throw this.parameterError(v, "@PartMap keys must be of type String: " + type16, new Object[0]);
                        }
                        throw this.parameterError(v, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw this.parameterError(v, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw this.parameterError(v, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            }
            if((annotation0 instanceof Body)) {
                if(!this.isFormEncoded && !this.isMultipart) {
                    if(!this.gotBody) {
                        try {
                            converter1 = this.retrofit.requestBodyConverter(type0, arr_annotation, this.methodAnnotations);
                        }
                        catch(RuntimeException runtimeException0) {
                            throw this.parameterError(runtimeException0, v, "Unable to create @Body converter for %s", new Object[]{type0});
                        }
                        this.gotBody = true;
                        return new dji.thirdparty.retrofit2.ParameterHandler.Body(converter1);
                    }
                    throw this.parameterError(v, "Multiple @Body method annotations found.", new Object[0]);
                }
                throw this.parameterError(v, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            }
            return null;
        }

        private void validatePathName(int v, String s) {
        }
    }

    static final String PARAM;
    static final Pattern PARAM_NAME_REGEX;
    static final Pattern PARAM_URL_REGEX;
    private final HttpUrl baseUrl;
    final CallAdapter callAdapter;
    final Factory callFactory;
    private final MediaType contentType;
    private final boolean hasBody;
    private final Headers headers;
    private final String httpMethod;
    private final boolean isFormEncoded;
    private final boolean isMultipart;
    private final ParameterHandler[] parameterHandlers;
    private final String relativeUrl;
    private final Converter responseConverter;

    static {
    }

    ServiceMethod(Builder serviceMethod$Builder0) {
    }

    static Class boxIfPrimitive(Class class0) {
        if(Boolean.TYPE == class0) {
            return Boolean.class;
        }
        if(Byte.TYPE == class0) {
            return Byte.class;
        }
        if(Character.TYPE == class0) {
            return Character.class;
        }
        if(Double.TYPE == class0) {
            return Double.class;
        }
        if(Float.TYPE == class0) {
            return Float.class;
        }
        if(Integer.TYPE == class0) {
            return Integer.class;
        }
        if(Long.TYPE == class0) {
            return Long.class;
        }
        return Short.TYPE == class0 ? Short.class : class0;
    }

    static Set parsePathParameters(String s) {
    }

    Request toRequest(Object[] arr_object) throws IOException {
    }

    Object toResponse(ResponseBody responseBody0) throws IOException {
    }
}

