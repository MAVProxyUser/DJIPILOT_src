package dji.midware.ar;

import android.opengl.Matrix;

public class ArMatrixUtils {
    private static float[] Wwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwww(float[] arr_f) {
        float[] arr_f1 = new float[4];
        Matrix.multiplyMV(arr_f1, 0, arr_f, 0, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, 0);
        return arr_f1;
    }

    public static float[] Wwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
        float[] arr_f = new float[16];
        Matrix.setIdentityM(arr_f, 0);
        float[] arr_f1 = new float[16];
        float[] arr_f2 = new float[16];
        Matrix.setIdentityM(arr_f2, 0);
        float[] arr_f3 = new float[16];
        Matrix.setIdentityM(arr_f3, 0);
        float[] arr_f4 = new float[16];
        Matrix.setIdentityM(arr_f4, 0);
        Matrix.rotateM(arr_f2, 0, f, 1.0f, 0.0f, 0.0f);
        Matrix.rotateM(arr_f3, 0, f1, 0.0f, 1.0f, 0.0f);
        Matrix.rotateM(arr_f4, 0, f2, 0.0f, 0.0f, -1.0f);
        Matrix.multiplyMM(arr_f, 0, arr_f3, 0, arr_f4, 0);
        Matrix.multiplyMM(arr_f1, 0, arr_f, 0, arr_f2, 0);
        return arr_f1;
    }

    public static float[] Wwwwwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float f, float f1, float f2) {
    }
}

