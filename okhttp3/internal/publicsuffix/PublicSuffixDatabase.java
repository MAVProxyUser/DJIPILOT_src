package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public final class PublicSuffixDatabase {
    private static final String[] EMPTY_RULE;
    private static final byte EXCEPTION_MARKER;
    private static final String[] PREVAILING_RULE;
    public static final String PUBLIC_SUFFIX_RESOURCE;
    private static final byte[] WILDCARD_LABEL;
    private static final PublicSuffixDatabase instance;
    private final AtomicBoolean listRead;
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;
    private final CountDownLatch readCompleteLatch;

    static {
    }

    private static String binarySearchBytes(byte[] arr_b, byte[][] arr2_b, int v) {
    }

    private String[] findMatchingRule(String[] arr_s) {
    }

    public static PublicSuffixDatabase get() {
    }

    public String getEffectiveTldPlusOne(String s) {
        int v1;
        int v;
        if(s != null) {
            String[] arr_s = IDN.toUnicode(s).split("\\.");
            String[] arr_s1 = this.findMatchingRule(arr_s);
            if(arr_s.length == arr_s1.length && arr_s1[0].charAt(0) != 33) {
                return null;
            }
            if(arr_s1[0].charAt(0) == 33) {
                v = arr_s.length;
                v1 = arr_s1.length;
            }
            else {
                v = arr_s.length;
                v1 = arr_s1.length + 1;
            }
            int v2 = v - v1;
            StringBuilder stringBuilder0 = new StringBuilder();
            String[] arr_s2 = s.split("\\.");
            while(v2 < arr_s2.length) {
                stringBuilder0.append(arr_s2[v2]);
                stringBuilder0.append('.');
                ++v2;
            }
            stringBuilder0.deleteCharAt(stringBuilder0.length() - 1);
            return stringBuilder0.toString();
        }
        throw new NullPointerException("domain == null");
    }

    private void readTheList() throws IOException {
    }

    private void readTheListUninterruptibly() {
    }

    void setListBytes(byte[] arr_b, byte[] arr_b1) {
    }
}

