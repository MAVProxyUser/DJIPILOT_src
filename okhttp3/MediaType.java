package okhttp3;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

public final class MediaType {
    private static final Pattern PARAMETER;
    private static final String QUOTED;
    private static final String TOKEN;
    private static final Pattern TYPE_SUBTYPE;
    private final String charset;
    private final String mediaType;
    private final String subtype;
    private final String type;

    static {
    }

    private MediaType(String s, String s1, String s2, String s3) {
    }

    public Charset charset() {
    }

    @Nullable
    public Charset charset(@Nullable Charset charset0) {
        try {
            if(this.charset != null) {
                return Charset.forName(this.charset);
            }
        }
        catch(IllegalArgumentException unused_ex) {
        }
        return charset0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static MediaType get(String s) {
    }

    @Override
    public int hashCode() {
    }

    public static MediaType parse(String s) {
    }

    public String subtype() {
        return this.subtype;
    }

    @Override
    public String toString() {
    }

    public String type() {
    }
}

