package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.http.HttpDate;
import dji.thirdparty.okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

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

        public Builder() {
            this.expiresAt = 0xE677D21FDBFFL;
            this.path = "/";
        }

        public Cookie build() {
        }

        private Builder domain(String s, boolean z) {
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

    Cookie(Builder cookie$Builder0) {
    }

    private Cookie(String s, String s1, long v, String s2, String s3, boolean z, boolean z1, boolean z2, boolean z3) {
        this.name = s;
        this.value = s1;
        this.expiresAt = v;
        this.domain = s2;
        this.path = s3;
        this.secure = z;
        this.httpOnly = z1;
        this.hostOnly = z2;
        this.persistent = z3;
    }

    private static int dateCharacterOffset(String s, int v, int v1, boolean z) {
    }

    public String domain() {
        return this.domain;
    }

    private static boolean domainMatch(String s, String s1) {
    }

    @Override
    public boolean equals(@Nullable Object object0) {
        return !(object0 instanceof Cookie) ? false : (((Cookie)object0).name.equals(this.name)) && (((Cookie)object0).value.equals(this.value)) && (((Cookie)object0).domain.equals(this.domain)) && (((Cookie)object0).path.equals(this.path)) && ((Cookie)object0).expiresAt == this.expiresAt && ((Cookie)object0).secure == this.secure && ((Cookie)object0).httpOnly == this.httpOnly && ((Cookie)object0).persistent == this.persistent && ((Cookie)object0).hostOnly == this.hostOnly;
    }

    public long expiresAt() {
    }

    @Override
    public int hashCode() {
    }

    public boolean hostOnly() {
    }

    public boolean httpOnly() {
    }

    public boolean matches(HttpUrl httpUrl0) {
    }

    public String name() {
        return this.name;
    }

    @Nullable
    static Cookie parse(long v, HttpUrl httpUrl0, String s) {
        String s9;
        long v11;
        long v10;
        long v9;
        int v1 = s.length();
        int v2 = Util.delimiterOffset(s, 0, v1, ';');
        int v3 = Util.delimiterOffset(s, 0, v2, '=');
        if(v3 == v2) {
            return null;
        }
        String s1 = Util.trimSubstring(s, 0, v3);
        if(!s1.isEmpty() && Util.indexOfControlOrNonAscii(s1) == -1) {
            String s2 = Util.trimSubstring(s, v3 + 1, v2);
            if(Util.indexOfControlOrNonAscii(s2) != -1) {
                return null;
            }
            int v4 = v2 + 1;
            String s3 = null;
            String s4 = null;
            long v5 = -1L;
            long v6 = 0xE677D21FDBFFL;
            boolean z = false;
            boolean z1 = false;
            boolean z2 = true;
            boolean z3 = false;
            while(v4 < v1) {
                int v7 = Util.delimiterOffset(s, v4, v1, ';');
                int v8 = Util.delimiterOffset(s, v4, v7, '=');
                String s5 = Util.trimSubstring(s, v4, v8);
                String s6 = v8 >= v7 ? "" : Util.trimSubstring(s, v8 + 1, v7);
                if(s5.equalsIgnoreCase("expires")) {
                    try {
                        v9 = Cookie.parseExpires(s6, 0, s6.length());
                    }
                    catch(IllegalArgumentException unused_ex) {
                        goto label_48;
                    }
                    v6 = v9;
                    z3 = true;
                }
                else if(s5.equalsIgnoreCase("max-age")) {
                    try {
                        v10 = Cookie.parseMaxAge(s6);
                    }
                    catch(NumberFormatException unused_ex) {
                        goto label_48;
                    }
                    v5 = v10;
                    z3 = true;
                }
                else if(s5.equalsIgnoreCase("domain")) {
                    try {
                        String s7 = Cookie.parseDomain(s6);
                        s3 = s7;
                        z2 = false;
                        goto label_48;
                    label_40:
                        if(s5.equalsIgnoreCase("path")) {
                            s4 = s6;
                        }
                        else if(s5.equalsIgnoreCase("secure")) {
                            z = true;
                        }
                        else if(s5.equalsIgnoreCase("httponly")) {
                            z1 = true;
                        }
                    }
                    catch(IllegalArgumentException unused_ex) {
                    }
                }
                else {
                    goto label_40;
                }
            label_48:
                v4 = v7 + 1;
            }
            if(v5 == 0x8000000000000000L) {
                v11 = 0x8000000000000000L;
            }
            else if(v5 == -1L) {
                v11 = v6;
            }
            else {
                long v12 = v + (v5 > 0x20C49BA5E353F7L ? 0x7FFFFFFFFFFFFFFFL : v5 * 1000L);
                v11 = v12 < v || v12 > 0xE677D21FDBFFL ? 0xE677D21FDBFFL : v12;
            }
            String s8 = httpUrl0.host();
            if(s3 == null) {
                s9 = s8;
            }
            else {
                if(!Cookie.domainMatch(s8, s3)) {
                    return null;
                }
                s9 = s3;
            }
            if(s8.length() != s9.length() && PublicSuffixDatabase.get().getEffectiveTldPlusOne(s9) == null) {
                return null;
            }
            String s10 = "/";
            if(s4 != null && (s4.startsWith("/"))) {
                return new Cookie(s1, s2, v11, s9, s4, z, z1, z2, z3);
            }
            String s11 = httpUrl0.encodedPath();
            int v13 = s11.lastIndexOf(0x2F);
            if(v13 != 0) {
                s10 = s11.substring(0, v13);
            }
            return new Cookie(s1, s2, v11, s9, s10, z, z1, z2, z3);
        }
        return null;
    }

    public static Cookie parse(HttpUrl httpUrl0, String s) {
    }

    public static List parseAll(HttpUrl httpUrl0, Headers headers0) {
    }

    private static String parseDomain(String s) {
    }

    private static long parseExpires(String s, int v, int v1) {
    }

    private static long parseMaxAge(String s) {
    }

    public String path() {
    }

    private static boolean pathMatch(HttpUrl httpUrl0, String s) {
    }

    public boolean persistent() {
    }

    public boolean secure() {
        return this.secure;
    }

    @Override
    public String toString() {
    }

    String toString(boolean z) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.name);
        stringBuilder0.append('=');
        stringBuilder0.append(this.value);
        if(this.persistent) {
            if(this.expiresAt == 0x8000000000000000L) {
                stringBuilder0.append("; max-age=0");
            }
            else {
                stringBuilder0.append("; expires=");
                stringBuilder0.append(HttpDate.format(new Date(this.expiresAt)));
            }
        }
        if(!this.hostOnly) {
            stringBuilder0.append("; domain=");
            if(z) {
                stringBuilder0.append(".");
            }
            stringBuilder0.append(this.domain);
        }
        stringBuilder0.append("; path=");
        stringBuilder0.append(this.path);
        if(this.secure) {
            stringBuilder0.append("; secure");
        }
        if(this.httpOnly) {
            stringBuilder0.append("; httponly");
        }
        return stringBuilder0.toString();
    }

    public String value() {
    }
}

