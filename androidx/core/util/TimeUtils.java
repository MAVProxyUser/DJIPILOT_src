package androidx.core.util;

import java.io.PrintWriter;

public final class TimeUtils {
    public static final int WL;
    private static final int WM;
    private static final int WN;
    private static final int WO;
    private static final Object WP;
    private static char[] WQ;

    static {
        TimeUtils.WP = new Object();
        TimeUtils.WQ = new char[24];
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, int v2) {
        if(v <= 99 && (!z || v2 < 3)) {
            if(v <= 9 && (!z || v2 < 2)) {
                return (z) || v > 0 ? v1 + 1 : 0;
            }
            return v1 + 2;
        }
        return v1 + 3;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v, char c, int v1, boolean z, int v2) {
        int v3;
        if((z) || v > 0) {
            if((z) && v2 >= 3 || v > 99) {
                arr_c[v1] = (char)(v / 100 + 0x30);
                v3 = v1 + 1;
                v -= v / 100 * 100;
            }
            else {
                v3 = v1;
            }
            if((z) && v2 >= 2 || v > 9 || v1 != v3) {
                arr_c[v3] = (char)(v / 10 + 0x30);
                ++v3;
                v -= v / 10 * 10;
            }
            arr_c[v3] = (char)(v + 0x30);
            arr_c[v3 + 1] = c;
            return v3 + 2;
        }
        return v1;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, PrintWriter printWriter0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, PrintWriter printWriter0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, PrintWriter printWriter0, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, StringBuilder stringBuilder0) {
    }
}

