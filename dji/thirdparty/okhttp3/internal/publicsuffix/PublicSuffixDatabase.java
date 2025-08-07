package dji.thirdparty.okhttp3.internal.publicsuffix;

import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.platform.Platform;
import java.io.IOException;
import java.io.InterruptedIOException;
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
        int v11;
        int v5;
        int v1 = arr_b.length;
        int v2 = 0;
        while(v2 < v1) {
            int v3;
            for(v3 = (v2 + v1) / 2; v3 > -1 && arr_b[v3] != 10; --v3) {
            }
            for(int v4 = 1; true; ++v4) {
                v5 = v3 + 1 + v4;
                if(arr_b[v5] == 10) {
                    break;
                }
            }
            int v6 = v5 - (v3 + 1);
            int v7 = v;
            int v8 = 0;
            int v9 = 0;
            int v10 = 0;
            while(true) {
            label_17:
                if(v10 == 0) {
                    v11 = arr2_b[v7][v8] & 0xFF;
                }
                else {
                    v10 = 0;
                    v11 = 46;
                }
                int v12 = v11 - (arr_b[v3 + 1 + v9] & 0xFF);
                if(v12 != 0) {
                    break;
                }
                ++v9;
                ++v8;
                if(v9 == v6) {
                    break;
                }
                if(arr2_b[v7].length != v8) {
                    goto label_17;
                }
                if(v7 == arr2_b.length - 1) {
                    break;
                }
                ++v7;
                v10 = 1;
                v8 = -1;
            }
            if(v12 >= 0) {
                if(v12 <= 0) {
                    int v13 = v6 - v9;
                    int v14;
                    for(v14 = arr2_b[v7].length - v8; true; v14 += arr2_b[v7].length) {
                        ++v7;
                        if(v7 >= arr2_b.length) {
                            break;
                        }
                    }
                    if(v14 < v13) {
                        goto label_49;
                    }
                    if(v14 <= v13) {
                        return new String(arr_b, v3 + 1, v6, Util.UTF_8);
                    }
                }
                v2 = v5 + 1;
                continue;
            }
        label_49:
            v1 = v3;
        }
        return null;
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
        int v = 0;
        try {
            while(true) {
            label_1:
                this.readTheList();
                break;
            }
        }
        catch(InterruptedIOException unused_ex) {
            v = 1;
            goto label_1;
        }
        catch(IOException iOException0) {
            try {
                Platform.get().log(5, "Failed to read public suffix list", iOException0);
            }
            catch(Throwable throwable0) {
                goto label_12;
            }
            if(v != 0) {
                Thread.currentThread().interrupt();
            }
            return;
        }
        catch(Throwable throwable0) {
        label_12:
            if(v != 0) {
                Thread.currentThread().interrupt();
            }
            throw throwable0;
        }
        if(v != 0) {
            Thread.currentThread().interrupt();
        }
    }

    void setListBytes(byte[] arr_b, byte[] arr_b1) {
    }
}

