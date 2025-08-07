package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Set;
import java.util.regex.Pattern;
import okhttp3.Call.Factory;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.http.DELETE;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;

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
            if((annotation0 instanceof DELETE)) {
                this.parseHttpMethodAndPath("DELETE", ((DELETE)annotation0).value(), false);
                return;
            }
            if((annotation0 instanceof GET)) {
                this.parseHttpMethodAndPath("GET", ((GET)annotation0).value(), false);
                return;
            }
            if((annotation0 instanceof HEAD)) {
                this.parseHttpMethodAndPath("HEAD", ((HEAD)annotation0).value(), false);
                if(!Void.class.equals(this.responseType)) {
                    throw this.methodError("HEAD method must use Void as response type.", new Object[0]);
                }
            }
            else {
                if((annotation0 instanceof PATCH)) {
                    this.parseHttpMethodAndPath("PATCH", ((PATCH)annotation0).value(), true);
                    return;
                }
                if((annotation0 instanceof POST)) {
                    this.parseHttpMethodAndPath("POST", ((POST)annotation0).value(), true);
                    return;
                }
                if((annotation0 instanceof PUT)) {
                    this.parseHttpMethodAndPath("PUT", ((PUT)annotation0).value(), true);
                    return;
                }
                if((annotation0 instanceof OPTIONS)) {
                    this.parseHttpMethodAndPath("OPTIONS", ((OPTIONS)annotation0).value(), false);
                    return;
                }
                if((annotation0 instanceof HTTP)) {
                    this.parseHttpMethodAndPath(((HTTP)annotation0).method(), ((HTTP)annotation0).path(), ((HTTP)annotation0).hasBody());
                    return;
                }
                if((annotation0 instanceof retrofit2.http.Headers)) {
                    String[] arr_s = ((retrofit2.http.Headers)annotation0).value();
                    if(arr_s.length != 0) {
                        this.headers = this.parseHeaders(arr_s);
                        return;
                    }
                    throw this.methodError("@Headers annotation is empty.", new Object[0]);
                }
                if((annotation0 instanceof Multipart)) {
                    if(!this.isFormEncoded) {
                        this.isMultipart = true;
                        return;
                    }
                    throw this.methodError("Only one encoding annotation is allowed.", new Object[0]);
                }
                if((annotation0 instanceof FormUrlEncoded)) {
                    if(!this.isMultipart) {
                        this.isFormEncoded = true;
                        return;
                    }
                    throw this.methodError("Only one encoding annotation is allowed.", new Object[0]);
                }
            }
        }

        private ParameterHandler parseParameter(int v, Type type0, Annotation[] arr_annotation) {
        }

        private ParameterHandler parseParameterAnnotation(int v, Type type0, Annotation[] arr_annotation, Annotation annotation0) {
        }

        private void validatePathName(int v, String s) {
            if(ServiceMethod.PARAM_NAME_REGEX.matcher(s).matches()) {
                if(this.relativeUrlParamNames.contains(s)) {
                    return;
                }
                throw this.parameterError(v, "URL \"%s\" does not contain \"{%s}\".", new Object[]{this.relativeUrl, s});
            }
            throw this.parameterError(v, "@Path parameter name must match %s. Found: %s", new Object[]{ServiceMethod.PARAM_URL_REGEX.pattern(), s});
        }
    }

    static final String PARAM;
    static final Pattern PARAM_NAME_REGEX;
    static final Pattern PARAM_URL_REGEX;
    private final HttpUrl baseUrl;
    private final CallAdapter callAdapter;
    private final Factory callFactory;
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

    Object adapt(Call call0) {
    }

    static Class boxIfPrimitive(Class class0) {
    }

    static Set parsePathParameters(String s) {
    }

    okhttp3.Call toCall(Object[] arr_object) throws IOException {
    }

    Object toResponse(ResponseBody responseBody0) throws IOException {
        return this.responseConverter.convert(responseBody0);
    }
}

