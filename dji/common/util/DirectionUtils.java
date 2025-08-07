package dji.common.util;

import dji.midware.data.model.P3.DataCameraGetImageSize.RatioType;

public class DirectionUtils {
    public static final float DEG2RAD;
    public static final float RAD2DEG;
    private static float[] e;
    private static float[] mCurrMovingDir;
    private static float[] r;

    static {
    }

    public static void adjustXY(float[] arr_f, float f, float f1) {
    }

    public static float[] calculateCurrMovingDir(float[] arr_f) {
        float f3;
        RatioType dataCameraGetImageSize$RatioType0 = DirectionUtils.getRatio();
        float[] arr_f1 = DirectionUtils.r;
        float f = (float)(((double)(arr_f1[0] * arr_f[0] + arr_f1[3] * arr_f[1] + arr_f1[6] * arr_f[2])) + 1.000000E-08);
        float f1 = arr_f1[1] * arr_f[0] + arr_f1[4] * arr_f[1] + arr_f1[7] * arr_f[2];
        float f2 = arr_f1[2] * arr_f[0] + arr_f1[5] * arr_f[1] + arr_f1[8] * arr_f[2];
        if(dataCameraGetImageSize$RatioType0 == RatioType.R_4_3) {
            f3 = 0.75f;
        }
        else {
            f3 = dataCameraGetImageSize$RatioType0 == RatioType.R_3_2 ? 0.666667f : 0.5625f;
        }
        float f4 = VisualUtils.cameraHorizontalFov();
        DirectionUtils.mCurrMovingDir[0] = (float)((((double)(f1 / f)) / Math.tan(((double)f4) * 0.5 * 0.017453) + 1.0) * 0.5);
        DirectionUtils.mCurrMovingDir[1] = (float)((((double)(f2 / f)) / Math.tan(Math.atan(Math.tan(0.5f * f4 * 0.017453f) * ((double)f3)) * 57.29578 * 2.0 * 0.5 * 0.017453) + 1.0) * 0.5);
        return DirectionUtils.mCurrMovingDir;
    }

    public static void e2rGimbal(float[] arr_f, float[] arr_f1) {
    }

    private static RatioType getRatio() {
    }

    public static void updateGimbalParam(float f, float f1, float f2) {
        float[] arr_f = DirectionUtils.e;
        arr_f[0] = f;
        arr_f[1] = f1;
        arr_f[2] = f2;
        DirectionUtils.e2rGimbal(arr_f, DirectionUtils.r);
    }
}

