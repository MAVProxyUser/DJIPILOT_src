package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Request;
import java.net.Proxy.Type;

public final class RequestLine {
    public static String get(Request request0, Proxy.Type proxy$Type0) {
    }

    private static boolean includeAuthorityInRequestLine(Request request0, Proxy.Type proxy$Type0) {
        return !request0.isHttps() && proxy$Type0 == Proxy.Type.HTTP;
    }

    public static String requestPath(HttpUrl httpUrl0) {
    }
}

