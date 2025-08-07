package com.dji.analytics.e;

import com.dji.analytics.ReportConfig;
import dji.thirdparty.afinal.FinalHttp;
import java.util.HashMap;
import org.apache.http.Header;
import org.apache.http.HeaderElement;

public class a {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class com.dji.analytics.e.a.a extends Enum {
        public static final enum com.dji.analytics.e.a.a a;
        private static final com.dji.analytics.e.a.a[] bPY;

        static {
        }

        private com.dji.analytics.e.a.a(String s, int v) {
        }

        public static com.dji.analytics.e.a.a valueOf(String s) {
            return (com.dji.analytics.e.a.a)Enum.valueOf(com.dji.analytics.e.a.a.class, s);
        }

        public static com.dji.analytics.e.a.a[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static abstract class b extends Enum {
        public static final enum b a;
        private static final b[] bPZ;

        static {
            b.a = new b("MSGPACK", 0) {
                @Override  // com.dji.analytics.e.a$b
                public String a() {
                    return "application/x-msgpack";
                }
            };
            b.bPZ = new b[]{b.a};
        }

        private b(String s, int v) {
        }

        b(String s, int v, com.dji.analytics.e.a.1 a$10) {
        }

        public abstract String a();

        public static b valueOf(String s) {
            return (b)Enum.valueOf(b.class, s);
        }

        public static b[] values() {
            return (b[])b.bPZ.clone();
        }
    }

    private final String b;
    private final com.dji.analytics.e.a.a bPT;
    private final b bPU;
    private com.dji.analytics.ReportConfig.a bPV;
    FinalHttp bPW;

    public a(String s) {
    }

    private Header Kkkkkkkkkk(String s, String s1) {

        class com.dji.analytics.e.a.1 implements Header {
            final String a;
            final String b;
            final a bPX;

            com.dji.analytics.e.a.1(a a0, String s, String s1) {
            }

            public HeaderElement[] getElements() {
            }

            public String getName() {
            }

            public String getValue() {
            }
        }

    }

    private HashMap Wwwwwwwwwwww(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.analytics.ReportConfig.a reportConfig$a0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, ReportConfig reportConfig0) {
    }
}

