package org.xeustechnologies.jtar;

public class Octal {
    public static int getCheckSumOctalBytes(long v, byte[] arr_b, int v1, int v2) {
    }

    public static int getLongOctalBytes(long v, byte[] arr_b, int v1, int v2) {
    }

    public static int getOctalBytes(long v, byte[] arr_b, int v1, int v2) {
        arr_b[v1 + (v2 - 1)] = 0;
        arr_b[v1 + (v2 - 2)] = 0x20;
        int v3 = v2 - 3;
        if(v == 0L) {
            arr_b[v1 + v3] = 0x30;
            --v3;
        }
        else {
            while(v3 >= 0 && v > 0L) {
                arr_b[v1 + v3] = (byte)(((byte)(((int)(7L & v)))) + 0x30);
                v >>= 3;
                --v3;
            }
        }
    label_11:
        if(v3 >= 0) {
            arr_b[v1 + v3] = 0x20;
            --v3;
            goto label_11;
        }
        return v1 + v2;
    }

    public static long parseOctal(byte[] arr_b, int v, int v1) {
    }
}

