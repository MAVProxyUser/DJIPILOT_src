package dji.thirdparty.okhttp3;

import java.nio.charset.Charset;
import java.util.regex.Pattern;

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
        MediaType.TYPE_SUBTYPE = Pattern.compile("([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)");
        MediaType.PARAMETER = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    private MediaType(String s, String s1, String s2, String s3) {
    }

    public Charset charset() {
    }

    public Charset charset(Charset charset0) {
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
    }

    @Override
    public String toString() {
    }

    public String type() {
    }
}

