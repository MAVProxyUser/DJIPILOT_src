package okhttp3;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import okhttp3.internal.Util;
import okio.Buffer;

public final class HttpUrl {
    public static final class Builder {
        static final String INVALID_HOST;
        String encodedFragment;
        String encodedPassword;
        final List encodedPathSegments;
        List encodedQueryNamesAndValues;
        String encodedUsername;
        String host;
        int port;
        String scheme;

        public Builder addEncodedPathSegment(String s) {
        }

        public Builder addEncodedPathSegments(String s) {
            if(s != null) {
                return this.addPathSegments(s, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public Builder addEncodedQueryParameter(String s, String s1) {
        }

        public Builder addPathSegment(String s) {
        }

        private Builder addPathSegments(String s, boolean z) {
        }

        public Builder addPathSegments(String s) {
        }

        public Builder addQueryParameter(String s, String s1) {
        }

        public HttpUrl build() {
        }

        private static String canonicalizeHost(String s, int v, int v1) {
            return Util.canonicalizeHost(HttpUrl.percentDecode(s, v, v1, false));
        }

        int effectivePort() {
        }

        public Builder encodedFragment(String s) {
        }

        public Builder encodedPassword(String s) {
        }

        public Builder encodedPath(String s) {
        }

        public Builder encodedQuery(String s) {
        }

        public Builder encodedUsername(String s) {
            if(s != null) {
                this.encodedUsername = HttpUrl.canonicalize(s, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedUsername == null");
        }

        public Builder fragment(String s) {
        }

        public Builder host(String s) {
        }

        private boolean isDot(String s) {
        }

        private boolean isDotDot(String s) {
        }

        Builder parse(@Nullable HttpUrl httpUrl0, String s) {
            int v11;
            int v7;
            int v = Util.skipLeadingAsciiWhitespace(s, 0, s.length());
            int v1 = Util.skipTrailingAsciiWhitespace(s, v, s.length());
            int v2 = Builder.schemeDelimiterOffset(s, v, v1);
            if(v2 != -1) {
                if(s.regionMatches(true, v, "https:", 0, 6)) {
                    this.scheme = "https";
                    v += 6;
                    goto label_15;
                }
                if(s.regionMatches(true, v, "http:", 0, 5)) {
                    this.scheme = "http";
                    v += 5;
                    goto label_15;
                }
                throw new IllegalArgumentException("Expected URL scheme \'http\' or \'https\' but was \'" + s.substring(0, v2) + "\'");
            }
            if(httpUrl0 != null) {
                this.scheme = httpUrl0.scheme;
            label_15:
                int v3 = Builder.slashCount(s, v, v1);
                if(v3 >= 2 || httpUrl0 == null || !httpUrl0.scheme.equals(this.scheme)) {
                    goto label_27;
                }
                this.encodedUsername = httpUrl0.encodedUsername();
                this.encodedPassword = httpUrl0.encodedPassword();
                this.host = httpUrl0.host;
                this.port = httpUrl0.port;
                this.encodedPathSegments.clear();
                List list0 = httpUrl0.encodedPathSegments();
                this.encodedPathSegments.addAll(list0);
                if(v == v1 || s.charAt(v) == 35) {
                    this.encodedQuery(httpUrl0.encodedQuery());
                    goto label_63;
                label_27:
                    int v4 = v + v3;
                    int v5 = 0;
                    int v6 = 0;
                alab1:
                    while(true) {
                    label_30:
                        v7 = Util.delimiterOffset(s, v4, v1, "@/\\?#");
                        int v8 = v7 == v1 ? -1 : s.charAt(v7);
                        switch(v8) {
                            case -1: 
                            case 35: {
                                break alab1;
                            }
                        }
                        if(v8 == 0x2F) {
                            break;
                        }
                        switch(v8) {
                            case 0x3F: 
                            case 92: {
                                break alab1;
                            }
                        }
                        if(v8 != 0x40) {
                            goto label_30;
                        }
                        if(v5 == 0) {
                            int v9 = Util.delimiterOffset(s, v4, v7, ':');
                            int v10 = v9;
                            v11 = v7;
                            String s1 = HttpUrl.canonicalize(s, v4, v9, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if(v6 != 0) {
                                s1 = this.encodedUsername + "%40" + s1;
                            }
                            this.encodedUsername = s1;
                            if(v10 != v11) {
                                this.encodedPassword = HttpUrl.canonicalize(s, v10 + 1, v11, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                v5 = 1;
                            }
                            v6 = 1;
                        }
                        else {
                            v11 = v7;
                            this.encodedPassword = this.encodedPassword + "%40" + HttpUrl.canonicalize(s, v4, v11, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        v4 = v11 + 1;
                    }
                    int v12 = Builder.portColonOffset(s, v4, v7);
                    if(v12 + 1 < v7) {
                        this.host = Builder.canonicalizeHost(s, v4, v12);
                        this.port = Builder.parsePort(s, v12 + 1, v7);
                        if(this.port != -1) {
                            goto label_61;
                        }
                        throw new IllegalArgumentException("Invalid URL port: \"" + s.substring(v12 + 1, v7) + '\"');
                    }
                    this.host = Builder.canonicalizeHost(s, v4, v12);
                    this.port = HttpUrl.defaultPort(this.scheme);
                label_61:
                    if(this.host == null) {
                        throw new IllegalArgumentException("Invalid URL host: \"" + s.substring(v4, v12) + '\"');
                    }
                    v = v7;
                }
            label_63:
                int v13 = Util.delimiterOffset(s, v, v1, "?#");
                this.resolvePath(s, v, v13);
                if(v13 < v1 && s.charAt(v13) == 0x3F) {
                    int v14 = Util.delimiterOffset(s, v13, v1, '#');
                    this.encodedQueryNamesAndValues = HttpUrl.queryStringToNamesAndValues(HttpUrl.canonicalize(s, v13 + 1, v14, " \"\'<>#", true, false, true, true, null));
                    v13 = v14;
                }
                if(v13 < v1 && s.charAt(v13) == 35) {
                    this.encodedFragment = HttpUrl.canonicalize(s, 1 + v13, v1, "", true, false, false, false, null);
                }
                return this;
            }
            throw new IllegalArgumentException("Expected URL scheme \'http\' or \'https\' but no colon was found");
        }

        private static int parsePort(String s, int v, int v1) {
        }

        public Builder password(String s) {
        }

        private void pop() {
        }

        public Builder port(int v) {
            if(v > 0 && v <= 0xFFFF) {
                this.port = v;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + v);
        }

        private static int portColonOffset(String s, int v, int v1) {
        }

        private void push(String s, int v, int v1, boolean z, boolean z1) {
        }

        public Builder query(String s) {
        }

        Builder reencodeForUri() {
        }

        private void removeAllCanonicalQueryParameters(String s) {
        }

        public Builder removeAllEncodedQueryParameters(String s) {
        }

        public Builder removeAllQueryParameters(String s) {
        }

        public Builder removePathSegment(int v) {
        }

        private void resolvePath(String s, int v, int v1) {
            if(v == v1) {
                return;
            }
            switch(s.charAt(v)) {
                case 0x2F: 
                case 92: {
                    this.encodedPathSegments.clear();
                    this.encodedPathSegments.add("");
                    ++v;
                    break;
                }
                default: {
                    this.encodedPathSegments.set(this.encodedPathSegments.size() - 1, "");
                }
            }
            while(true) {
            label_10:
                int v2 = v;
                if(v2 >= v1) {
                    return;
                }
                v = Util.delimiterOffset(s, v2, v1, "/\\");
                boolean z = v < v1;
                this.push(s, v2, v, z, true);
                if(!z) {
                    goto label_10;
                }
                ++v;
            }
        }

        public Builder scheme(String s) {
            if(s != null) {
                if(s.equalsIgnoreCase("http")) {
                    this.scheme = "http";
                    return this;
                }
                if(s.equalsIgnoreCase("https")) {
                    this.scheme = "https";
                    return this;
                }
                throw new IllegalArgumentException("unexpected scheme: " + s);
            }
            throw new NullPointerException("scheme == null");
        }

        private static int schemeDelimiterOffset(String s, int v, int v1) {
        }

        public Builder setEncodedPathSegment(int v, String s) {
        }

        public Builder setEncodedQueryParameter(String s, String s1) {
        }

        public Builder setPathSegment(int v, String s) {
        }

        public Builder setQueryParameter(String s, String s1) {
        }

        private static int slashCount(String s, int v, int v1) {
        }

        @Override
        public String toString() {
        }

        public Builder username(String s) {
        }
    }

    static final String FORM_ENCODE_SET;
    static final String FRAGMENT_ENCODE_SET;
    static final String FRAGMENT_ENCODE_SET_URI;
    private static final char[] HEX_DIGITS;
    static final String PASSWORD_ENCODE_SET;
    static final String PATH_SEGMENT_ENCODE_SET;
    static final String PATH_SEGMENT_ENCODE_SET_URI;
    static final String QUERY_COMPONENT_ENCODE_SET;
    static final String QUERY_COMPONENT_ENCODE_SET_URI;
    static final String QUERY_COMPONENT_REENCODE_SET;
    static final String QUERY_ENCODE_SET;
    static final String USERNAME_ENCODE_SET;
    private final String fragment;
    final String host;
    private final String password;
    private final List pathSegments;
    final int port;
    private final List queryNamesAndValues;
    final String scheme;
    private final String url;
    private final String username;

    static {
        HttpUrl.HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    HttpUrl(Builder httpUrl$Builder0) {
    }

    static String canonicalize(String s, int v, int v1, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0) {
        int v2 = v;
        while(v2 < v1) {
            int v3 = s.codePointAt(v2);
            if(v3 >= 0x20 && v3 != 0x7F && (v3 < 0x80 || !z3) && s1.indexOf(v3) == -1 && (v3 != 37 || (z) && (!z1 || (HttpUrl.percentEncoded(s, v2, v1)))) && (v3 != 43 || !z2)) {
                v2 += Character.charCount(v3);
                continue;
            }
            Buffer buffer0 = new Buffer();
            buffer0.writeUtf8(s, v, v2);
            HttpUrl.canonicalize(buffer0, s, v2, v1, s1, z, z1, z2, z3, charset0);
            return buffer0.readUtf8();
        }
        return s.substring(v, v1);
    }

    static String canonicalize(String s, String s1, boolean z, boolean z1, boolean z2, boolean z3) {
        return HttpUrl.canonicalize(s, 0, s.length(), s1, z, z1, z2, z3, null);
    }

    static String canonicalize(String s, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0) {
    }

    static void canonicalize(Buffer buffer0, String s, int v, int v1, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0) {
        Buffer buffer1 = null;
        while(v < v1) {
            int v2 = s.codePointAt(v);
            if(z) {
                switch(v2) {
                    case 9: 
                    case 10: 
                    case 12: 
                    case 13: {
                        goto label_23;
                    }
                }
                goto label_5;
            }
            else {
            label_5:
                if(v2 == 43 && (z2)) {
                    buffer0.writeUtf8((z ? "+" : "%2B"));
                }
                else if(v2 >= 0x20 && v2 != 0x7F && (v2 < 0x80 || !z3) && s1.indexOf(v2) == -1 && (v2 != 37 || (z) && (!z1 || (HttpUrl.percentEncoded(s, v, v1))))) {
                    buffer0.writeUtf8CodePoint(v2);
                }
                else {
                    if(buffer1 == null) {
                        buffer1 = new Buffer();
                    }
                    if(charset0 != null && !charset0.equals(Util.UTF_8)) {
                        buffer1.writeString(s, v, Character.charCount(v2) + v, charset0);
                    }
                    else {
                        buffer1.writeUtf8CodePoint(v2);
                    }
                    while(!buffer1.exhausted()) {
                        int v3 = buffer1.readByte() & 0xFF;
                        buffer0.writeByte(37);
                        buffer0.writeByte(((int)HttpUrl.HEX_DIGITS[v3 >> 4 & 15]));
                        buffer0.writeByte(((int)HttpUrl.HEX_DIGITS[v3 & 15]));
                    }
                }
            }
        label_23:
            v += Character.charCount(v2);
        }
    }

    public static int defaultPort(String s) {
    }

    public String encodedFragment() {
    }

    public String encodedPassword() {
    }

    public String encodedPath() {
    }

    public List encodedPathSegments() {
        int v = this.url.indexOf(0x2F, this.scheme.length() + 3);
        int v1 = Util.delimiterOffset(this.url, v, this.url.length(), "?#");
        List list0 = new ArrayList();
        while(v < v1) {
            int v2 = Util.delimiterOffset(this.url, v + 1, v1, '/');
            list0.add(this.url.substring(v + 1, v2));
            v = v2;
        }
        return list0;
    }

    public String encodedQuery() {
    }

    public String encodedUsername() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String fragment() {
    }

    public static HttpUrl get(String s) {
    }

    public static HttpUrl get(URI uRI0) {
    }

    public static HttpUrl get(URL uRL0) {
    }

    @Override
    public int hashCode() {
    }

    public String host() {
    }

    public boolean isHttps() {
    }

    static void namesAndValuesToQueryString(StringBuilder stringBuilder0, List list0) {
    }

    public Builder newBuilder() {
    }

    public Builder newBuilder(String s) {
    }

    public static HttpUrl parse(String s) {
    }

    public String password() {
        return this.password;
    }

    public List pathSegments() {
    }

    static void pathSegmentsToString(StringBuilder stringBuilder0, List list0) {
    }

    public int pathSize() {
    }

    static String percentDecode(String s, int v, int v1, boolean z) {
        int v2 = v;
    label_1:
        while(v2 < v1) {
            switch(s.charAt(v2)) {
                case 37: {
                    break;
                }
                case 43: {
                    if(z) {
                        break;
                    }
                    ++v2;
                    continue label_1;
                }
                default: {
                    ++v2;
                    continue label_1;
                }
            }
            Buffer buffer0 = new Buffer();
            buffer0.writeUtf8(s, v, v2);
            HttpUrl.percentDecode(buffer0, s, v2, v1, z);
            return "";
        }
        return s.substring(v, v1);
    }

    static String percentDecode(String s, boolean z) {
    }

    private List percentDecode(List list0, boolean z) {
    }

    static void percentDecode(Buffer buffer0, String s, int v, int v1, boolean z) {
    }

    static boolean percentEncoded(String s, int v, int v1) {
        return v + 2 < v1 && s.charAt(v) == 37 && Util.decodeHexDigit(s.charAt(v + 1)) != -1 && Util.decodeHexDigit(s.charAt(v + 2)) != -1;
    }

    public int port() {
        return this.port;
    }

    public String query() {
    }

    public String queryParameter(String s) {
    }

    public String queryParameterName(int v) {
    }

    public Set queryParameterNames() {
    }

    public String queryParameterValue(int v) {
    }

    public List queryParameterValues(String s) {
    }

    public int querySize() {
    }

    static List queryStringToNamesAndValues(String s) {
    }

    public String redact() {
    }

    public HttpUrl resolve(String s) {
    }

    public String scheme() {
    }

    @Override
    public String toString() {
    }

    public String topPrivateDomain() {
    }

    public URI uri() {
    }

    public URL url() {
        try {
            return new URL(this.url);
        }
        catch(MalformedURLException malformedURLException0) {
            throw new RuntimeException(malformedURLException0);
        }
    }

    public String username() {
    }
}

