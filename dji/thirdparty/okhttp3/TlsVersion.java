package dji.thirdparty.okhttp3;

import java.util.List;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TlsVersion extends Enum {
    private static final TlsVersion[] $VALUES;
    public static final enum TlsVersion SSL_3_0;
    public static final enum TlsVersion TLS_1_0;
    public static final enum TlsVersion TLS_1_1;
    public static final enum TlsVersion TLS_1_2;
    public static final enum TlsVersion TLS_1_3;
    final String javaName;

    static {
    }

    private TlsVersion(String s, int v, String s1) {
    }

    public static TlsVersion forJavaName(String s) {
        switch(s) {
            case "SSLv3": {
                return TlsVersion.SSL_3_0;
            }
            case "TLSv1": {
                return TlsVersion.TLS_1_0;
            }
            case "TLSv1.1": {
                return TlsVersion.TLS_1_1;
            }
            case "TLSv1.2": {
                return TlsVersion.TLS_1_2;
            }
            case "TLSv1.3": {
                return TlsVersion.TLS_1_3;
            }
            default: {
                throw new IllegalArgumentException("Unexpected TLS version: " + s);
            }
        }
    }

    static List forJavaNames(String[] arr_s) {
    }

    public String javaName() {
    }

    public static TlsVersion valueOf(String s) {
    }

    public static TlsVersion[] values() {
    }
}

