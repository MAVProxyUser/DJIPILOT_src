package com.dji.industry.pilot.flightbase.livevideo;

public class MatrixUtils {
    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
        return new float[]{f, 0.0f, f2, 0.0f, f1, f3, 0.0f, 0.0f, 1.0f};
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float f) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1) {
        return new float[]{arr_f[0] * arr_f1[0] + arr_f[1] * arr_f1[3] + arr_f[2] * arr_f1[6], arr_f[0] * arr_f1[1] + arr_f[1] * arr_f1[4] + arr_f[2] * arr_f1[7], arr_f[0] * arr_f1[2] + arr_f[1] * arr_f1[5] + arr_f[2] * arr_f1[8], arr_f[3] * arr_f1[0] + arr_f[4] * arr_f1[3] + arr_f[5] * arr_f1[6], arr_f[3] * arr_f1[1] + arr_f[4] * arr_f1[4] + arr_f[5] * arr_f1[7], arr_f[3] * arr_f1[2] + arr_f[4] * arr_f1[5] + arr_f[5] * arr_f1[8], arr_f[6] * arr_f1[0] + arr_f[7] * arr_f1[3] + arr_f[8] * arr_f1[6], arr_f[6] * arr_f1[1] + arr_f[7] * arr_f1[4] + arr_f[8] * arr_f1[7], arr_f[6] * arr_f1[2] + arr_f[7] * arr_f1[5] + arr_f[8] * arr_f1[8]};
    }
}

