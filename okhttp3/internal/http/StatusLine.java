package okhttp3.internal.http;

import java.io.IOException;
import okhttp3.Protocol;
import okhttp3.Response;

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
        return new StatusLine(response0.protocol(), response0.code(), response0.message());
    }

    public static StatusLine parse(String s) throws IOException {
    }

    @Override
    public String toString() {
    }
}

