package okhttp3;

import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.Util;

public final class Cookie {
    public static final class Builder {
        String domain;
        long expiresAt;
        boolean hostOnly;
        boolean httpOnly;
        String name;
        String path;
        boolean persistent;
        boolean secure;
        String value;

        public Cookie build() {
        }

        private Builder domain(String s, boolean z) {
            if(s != null) {
                String s1 = Util.canonicalizeHost(s);
                if(s1 != null) {
                    this.domain = s1;
                    this.hostOnly = z;
                    return this;
                }
                throw new IllegalArgumentException("unexpected domain: " + s);
            }
            throw new NullPointerException("domain == null");
        }

        public Builder domain(String s) {
        }

        public Builder expiresAt(long v) {
        }

        public Builder hostOnlyDomain(String s) {
        }

        public Builder httpOnly() {
        }

        public Builder name(String s) {
        }

        public Builder path(String s) {
        }

        public Builder secure() {
        }

        public Builder value(String s) {
            if(s != null) {
                if(s.trim().equals(s)) {
                    this.value = s;
                    return this;
                }
                throw new IllegalArgumentException("value is not trimmed");
            }
            throw new NullPointerException("value == null");
        }
    }

    private static final Pattern DAY_OF_MONTH_PATTERN;
    private static final Pattern MONTH_PATTERN;
    private static final Pattern TIME_PATTERN;
    private static final Pattern YEAR_PATTERN;
    private final String domain;
    private final long expiresAt;
    private final boolean hostOnly;
    private final boolean httpOnly;
    private final String name;
    private final String path;
    private final boolean persistent;
    private final boolean secure;
    private final String value;

    static {
    }

    private Cookie(String s, String s1, long v, String s2, String s3, boolean z, boolean z1, boolean z2, boolean z3) {
    }

    Cookie(Builder cookie$Builder0) {
    }

    private static int dateCharacterOffset(String s, int v, int v1, boolean z) {
    }

    public String domain() {
    }

    private static boolean domainMatch(String s, String s1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public long expiresAt() {
    }

    @Override
    public int hashCode() {
    }

    public boolean hostOnly() {
        return this.hostOnly;
    }

    public boolean httpOnly() {
    }

    public boolean matches(HttpUrl httpUrl0) {
    }

    public String name() {
    }

    static Cookie parse(long v, HttpUrl httpUrl0, String s) {
    }

    public static Cookie parse(HttpUrl httpUrl0, String s) {
    }

    public static List parseAll(HttpUrl httpUrl0, Headers headers0) {
    }

    private static String parseDomain(String s) {
        if(!s.endsWith(".")) {
            if(s.startsWith(".")) {
                s = s.substring(1);
            }
            String s1 = Util.canonicalizeHost(s);
            if(s1 != null) {
                return s1;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    private static long parseExpires(String s, int v, int v1) {
    }

    private static long parseMaxAge(String s) {
    }

    public String path() {
        return this.path;
    }

    private static boolean pathMatch(HttpUrl httpUrl0, String s) {
    }

    public boolean persistent() {
    }

    public boolean secure() {
    }

    @Override
    public String toString() {
    }

    String toString(boolean z) {
    }

    public String value() {
    }
}

