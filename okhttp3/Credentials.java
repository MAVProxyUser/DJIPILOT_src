package okhttp3;

import java.nio.charset.Charset;
import okhttp3.internal.Util;

public final class Credentials {
    public static String basic(String s, String s1) {
        return Credentials.basic(s, s1, Util.ISO_8859_1);
    }

    public static String basic(String s, String s1, Charset charset0) {
    }
}

