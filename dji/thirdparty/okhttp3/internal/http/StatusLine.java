package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.Protocol;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;

public final class StatusLine {
    public static final int HTTP_CONTINUE;
    public static final int HTTP_PERM_REDIRECT;
    public static final int HTTP_TEMP_REDIRECT;
    public final int code;
    public final String message;
    public final Protocol protocol;

    public StatusLine(Protocol protocol0, int v, String s) {
    }

    public static StatusLine get(Response response0) {
    }

    public static StatusLine parse(String s) throws IOException {
    }

    @Override
    public String toString() {
    }
}

