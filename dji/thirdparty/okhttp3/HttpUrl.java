package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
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
        }

        public Builder addEncodedQueryParameter(String s, @Nullable String s1) {
            if(s != null) {
                if(this.encodedQueryNamesAndValues == null) {
                    this.encodedQueryNamesAndValues = new ArrayList();
                }
                this.encodedQueryNamesAndValues.add(HttpUrl.canonicalize(s, " \"\'<>#&=", true, false, true, true));
                this.encodedQueryNamesAndValues.add((s1 == null ? null : HttpUrl.canonicalize(s1, " \"\'<>#&=", true, false, true, true)));
                return this;
            }
            throw new NullPointerException("encodedName == null");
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
        }

        int effectivePort() {
        }

        public Builder encodedFragment(@Nullable String s) {
            this.encodedFragment = s == null ? null : HttpUrl.canonicalize(s, "", true, false, false, false);
            return this;
        }

        public Builder encodedPassword(String s) {
            if(s != null) {
                this.encodedPassword = HttpUrl.canonicalize(s, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedPassword == null");
        }

        public Builder encodedPath(String s) {
        }

        public Builder encodedQuery(String s) {
        }

        public Builder encodedUsername(String s) {
        }

        public Builder fragment(String s) {
        }

        public Builder host(String s) {
        }

        private boolean isDot(String s) {
        }

        private boolean isDotDot(String s) {
        }

        Builder parse(HttpUrl httpUrl0, String s) {
        }

        private static int parsePort(String s, int v, int v1) {
        }

        public Builder password(String s) {
        }

        private void pop() {
            if((((String)this.encodedPathSegments.remove(this.encodedPathSegments.size() - 1)).isEmpty()) && !this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.set(this.encodedPathSegments.size() - 1, "");
                return;
            }
            this.encodedPathSegments.add("");
        }

        public Builder port(int v) {
        }

        private static int portColonOffset(String s, int v, int v1) {
            while(v < v1) {
                switch(s.charAt(v)) {
                    case 58: {
                        return v;
                    }
                    case 91: {
                        do {
                        label_4:
                            ++v;
                            if(v < v1 && s.charAt(v) != 93) {
                                goto label_4;
                            }
                            break;
                        }
                        while(true);
                    }
                }
                ++v;
            }
            return v1;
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
            this.encodedPathSegments.remove(v);
            if(this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add("");
            }
            return this;
        }

        private void resolvePath(String s, int v, int v1) {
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
            if(v1 - v < 2) {
                return -1;
            }
            int v2 = s.charAt(v);
            if(v2 >= 97 && v2 <= 0x7A || v2 >= 65 && v2 <= 90) {
                do {
                label_4:
                    ++v;
                    if(v >= v1) {
                        return -1;
                    }
                    int v3 = s.charAt(v);
                    if(v3 >= 97 && v3 <= 0x7A || v3 >= 65 && v3 <= 90 || v3 >= 0x30 && v3 <= 57) {
                        goto label_4;
                    }
                    switch(v3) {
                        case 43: 
                        case 45: 
                        case 46: {
                            goto label_4;
                        }
                        case 58: {
                            return v;
                        }
                    }
                    return -1;
                }
                while(true);
                return v;
            }
            return -1;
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
    }

    HttpUrl(Builder httpUrl$Builder0) {
        this.scheme = httpUrl$Builder0.scheme;
        this.username = HttpUrl.percentDecode(httpUrl$Builder0.encodedUsername, false);
        this.password = HttpUrl.percentDecode(httpUrl$Builder0.encodedPassword, false);
        this.host = httpUrl$Builder0.host;
        this.port = httpUrl$Builder0.effectivePort();
        this.pathSegments = this.percentDecode(httpUrl$Builder0.encodedPathSegments, false);
        String s = null;
        this.queryNamesAndValues = httpUrl$Builder0.encodedQueryNamesAndValues == null ? null : this.percentDecode(httpUrl$Builder0.encodedQueryNamesAndValues, true);
        if(httpUrl$Builder0.encodedFragment != null) {
            s = HttpUrl.percentDecode(httpUrl$Builder0.encodedFragment, false);
        }
        this.fragment = s;
        this.url = httpUrl$Builder0.toString();
    }

    static String canonicalize(String s, int v, int v1, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0) {
    }

    static String canonicalize(String s, String s1, boolean z, boolean z1, boolean z2, boolean z3) {
    }

    static String canonicalize(String s, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0) {
    }

    static void canonicalize(Buffer buffer0, String s, int v, int v1, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0) {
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
    }

    @Nullable
    public String encodedQuery() {
        if(this.queryNamesAndValues == null) {
            return null;
        }
        int v = this.url.indexOf(0x3F) + 1;
        return this.url.substring(v, Util.delimiterOffset(this.url, v, this.url.length(), '#'));
    }

    public String encodedUsername() {
    }

    @Override
    public boolean equals(@Nullable Object object0) {
        return ((object0 instanceof HttpUrl)) && (((HttpUrl)object0).url.equals(this.url));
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
        return this.scheme.equals("https");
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
    }

    public List pathSegments() {
    }

    static void pathSegmentsToString(StringBuilder stringBuilder0, List list0) {
    }

    public int pathSize() {
        return this.pathSegments.size();
    }

    static String percentDecode(String s, int v, int v1, boolean z) {
    }

    static String percentDecode(String s, boolean z) {
    }

    private List percentDecode(List list0, boolean z) {
        int v = list0.size();
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            String s = (String)list0.get(v1);
            arrayList0.add((s == null ? null : HttpUrl.percentDecode(s, z)));
        }
        return Collections.unmodifiableList(arrayList0);
    }

    static void percentDecode(Buffer buffer0, String s, int v, int v1, boolean z) {
    }

    static boolean percentEncoded(String s, int v, int v1) {
    }

    public int port() {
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
        return this.newBuilder("/...").username("").password("").build().toString();
    }

    public HttpUrl resolve(String s) {
    }

    public String scheme() {
    }

    @Override
    public String toString() {
    }

    @Nullable
    public String topPrivateDomain() {
        return Util.verifyAsIpAddress(this.host) ? null : PublicSuffixDatabase.get().getEffectiveTldPlusOne(this.host);
    }

    public URI uri() {
    }

    public URL url() {
    }

    public String username() {
    }
}

