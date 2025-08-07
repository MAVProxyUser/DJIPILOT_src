package androidx.core.graphics;

import android.graphics.Color;

public final class ColorUtils {
    private static final double QU;
    private static final double QV;
    private static final double QW;
    private static final double QX;
    private static final double QY;
    private static final int QZ;
    private static final int Ra;
    private static final ThreadLocal Rb;

    static {
    }

    public static int Kkkk(int v, int v1) {
        if(v1 >= 0 && v1 <= 0xFF) {
            return v & 0xFFFFFF | v1 << 24;
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    public static double Kkkkk(int v, int v1) {
    }

    private static int Kkkkkk(int v, int v1) {
    }

    public static int Kkkkkkk(int v, int v1) {
    }

    // String Decryptor: 3 succeeded, 0 failed
    private static int Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    public static Color Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0, Color color1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double[] arr_f) {
        double f3 = (f + 16.0) / 116.0;
        double f4 = f1 / 500.0 + f3;
        double f5 = f3 - f2 / 200.0;
        arr_f[0] = (Math.pow(f4, 3.0) > 0.008856 ? Math.pow(f4, 3.0) : (f4 * 116.0 - 16.0) / 903.3) * 95.047;
        arr_f[1] = (f > 7.999625 ? Math.pow(f3, 3.0) : f / 903.3) * 100.0;
        arr_f[2] = (Math.pow(f5, 3.0) > 0.008856 ? Math.pow(f5, 3.0) : (f5 * 116.0 - 16.0) / 903.3) * 108.883;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, double[] arr_f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double[] arr_f) {
    }

    private static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f) {
        float f = arr_f[0];
        float f1 = (1.0f - Math.abs(arr_f[2] * 2.0f - 1.0f)) * arr_f[1];
        float f2 = arr_f[2] - 0.5f * f1;
        float f3 = (1.0f - Math.abs(f / 60.0f % 2.0f - 1.0f)) * f1;
        switch(((int)f) / 60) {
            case 0: {
                return Color.rgb(ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f1 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f3 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round(f2 * 255.0f), 0, 0xFF));
            }
            case 1: {
                return Color.rgb(ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f3 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f1 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round(f2 * 255.0f), 0, 0xFF));
            }
            case 2: {
                return Color.rgb(ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round(f2 * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f1 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f3 + f2) * 255.0f), 0, 0xFF));
            }
            case 3: {
                return Color.rgb(ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round(f2 * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f3 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f1 + f2) * 255.0f), 0, 0xFF));
            }
            case 4: {
                return Color.rgb(ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f3 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round(f2 * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f1 + f2) * 255.0f), 0, 0xFF));
            }
            case 5: 
            case 6: {
                return Color.rgb(ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f1 + f2) * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round(f2 * 255.0f), 0, 0xFF), ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(Math.round((f3 + f2) * 255.0f), 0, 0xFF));
            }
            default: {
                return 0xFF000000;
            }
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double[] arr_f) {
        if(arr_f.length == 3) {
            double f3 = ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f1 / 100.0);
            arr_f[0] = Math.max(0.0, 116.0 * f3 - 16.0);
            arr_f[1] = (ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((long)f) / 0x4057C3020C49BA5EL) - f3) * 500.0;
            arr_f[2] = (f3 - ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f2 / 108.883)) * 200.0;
            return;
        }
        throw new IllegalArgumentException("outLab must have a length of 3.");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, double[] arr_f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, float[] arr_f) {
        float f5;
        float f4;
        float f = Math.max(((float)v) / 255.0f, Math.max(((float)v1) / 255.0f, ((float)v2) / 255.0f));
        float f1 = Math.min(((float)v) / 255.0f, Math.min(((float)v1) / 255.0f, ((float)v2) / 255.0f));
        float f2 = f - f1;
        float f3 = (f + f1) / 2.0f;
        if(f == f1) {
            f4 = 0.0f;
            f5 = 0.0f;
        }
        else {
            if(f == ((float)v) / 255.0f) {
                f4 = (((float)v1) / 255.0f - ((float)v2) / 255.0f) / f2 % 6.0f;
            }
            else {
                f4 = f == ((float)v1) / 255.0f ? (((float)v2) / 255.0f - ((float)v) / 255.0f) / f2 + 2.0f : (((float)v) / 255.0f - ((float)v1) / 255.0f) / f2 + 4.0f;
            }
            f5 = f2 / (1.0f - Math.abs(2.0f * f3 - 1.0f));
        }
        float f6 = f4 * 60.0f % 360.0f;
        arr_f[0] = ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((f6 < 0.0f ? f6 + 360.0f : f4 * 60.0f % 360.0f), 0.0f, 360.0f);
        arr_f[1] = ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f5, 0.0f, 1.0f);
        arr_f[2] = ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f3, 0.0f, 1.0f);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double[] arr_f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float[] arr_f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1, double f, double[] arr_f2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, float f, float[] arr_f2) {
    }

    public static double Zzzzz(int v) {
        double[] arr_f = ColorUtils.fZ();
        ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_f);
        return arr_f[1] / 100.0;
    }

    private static double[] fZ() {
    }
}

