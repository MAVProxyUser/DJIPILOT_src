package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

public final class Charsets {
    public static final Charset ISO_8859_1;
    public static final Charset US_ASCII;
    public static final Charset UTF_16;
    public static final Charset UTF_16BE;
    public static final Charset UTF_16LE;
    public static final Charset UTF_8;
    private static Charset nCe;
    private static Charset nCf;
    private static Charset nCg;
    public static final Charsets nCh;

    static {
        Charsets.nCh = new Charsets();
        Charset charset0 = Charset.forName("UTF-8");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(charset0, "Charset.forName(\"UTF-8\")");
        Charsets.UTF_8 = charset0;
        Charset charset1 = Charset.forName("UTF-16");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(charset1, "Charset.forName(\"UTF-16\")");
        Charsets.UTF_16 = charset1;
        Charset charset2 = Charset.forName("UTF-16BE");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(charset2, "Charset.forName(\"UTF-16BE\")");
        Charsets.UTF_16BE = charset2;
        Charset charset3 = Charset.forName("UTF-16LE");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(charset3, "Charset.forName(\"UTF-16LE\")");
        Charsets.UTF_16LE = charset3;
        Charset charset4 = Charset.forName("US-ASCII");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(charset4, "Charset.forName(\"US-ASCII\")");
        Charsets.US_ASCII = charset4;
        Charset charset5 = Charset.forName("ISO-8859-1");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(charset5, "Charset.forName(\"ISO-8859-1\")");
        Charsets.ISO_8859_1 = charset5;
    }

    public final Charset etm() {
    }

    public final Charset etn() {
    }

    public final Charset eto() {
        Charset charset0 = Charsets.nCg;
        if(charset0 == null) {
            charset0 = Charset.forName("UTF-32BE");
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(charset0, "Charset.forName(\"UTF-32BE\")");
            Charsets.nCg = charset0;
        }
        return charset0;
    }
}

