package com.google.zxing.pdf417.encoder;

import com.google.zxing.WriterException;

final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS;

    static {
    }

    static String generateErrorCorrection(CharSequence charSequence0, int v) {
        int v1 = PDF417ErrorCorrection.getErrorCorrectionCodewordCount(v);
        char[] arr_c = new char[v1];
        int v2 = charSequence0.length();
        for(int v3 = 0; v3 < v2; ++v3) {
            int v4 = v1 - 1;
            int v5 = (charSequence0.charAt(v3) + arr_c[v4]) % 929;
            while(v4 > 0) {
                arr_c[v4] = (char)((arr_c[v4 - 1] + (929 - PDF417ErrorCorrection.EC_COEFFICIENTS[v][v4] * v5 % 929)) % 929);
                --v4;
            }
            arr_c[0] = (char)((929 - v5 * PDF417ErrorCorrection.EC_COEFFICIENTS[v][0] % 929) % 929);
        }
        StringBuilder stringBuilder0 = new StringBuilder(v1);
        for(int v6 = v1 - 1; v6 >= 0; --v6) {
            if(arr_c[v6] != 0) {
                arr_c[v6] = (char)(929 - arr_c[v6]);
            }
            stringBuilder0.append(arr_c[v6]);
        }
        return stringBuilder0.toString();
    }

    static int getErrorCorrectionCodewordCount(int v) {
    }

    static int getRecommendedMinimumErrorCorrectionLevel(int v) throws WriterException {
    }
}

