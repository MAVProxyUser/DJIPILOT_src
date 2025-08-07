package okhttp3;

import java.util.ArrayList;
import java.util.Collections;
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
    }

    static List forJavaNames(String[] arr_s) {
        ArrayList arrayList0 = new ArrayList(arr_s.length);
        for(int v = 0; v < arr_s.length; ++v) {
            arrayList0.add(TlsVersion.forJavaName(arr_s[v]));
        }
        return Collections.unmodifiableList(arrayList0);
    }

    public String javaName() {
    }

    public static TlsVersion valueOf(String s) {
    }

    public static TlsVersion[] values() {
    }
}

