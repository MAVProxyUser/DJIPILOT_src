package dji.midware.ar;

import android.content.res.Resources;
import dji.midware.ar.min3d.core.Object3dContainer;
import dji.midware.ar.min3d.parser.IParser;
import dji.midware.ar.min3d.parser.Parser.Type;
import dji.midware.ar.min3d.parser.Parser;
import dji.midware.ar.min3d.vos.Number3d;
import java.io.InputStream;
import javax.microedition.khronos.opengles.GL11;

public class ArUtil {
    public static double IIlllllll(float f, float f1) {
        return Math.tan(f / 2.0f) * 2.0 * ((double)f1);
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[][] arr2_f, float[] arr_f) {
        if(arr2_f != null && arr_f != null && arr_f.length >= 4) {
            float f = arr2_f[0][0] + arr2_f[1][1] + arr2_f[2][2];
            if((f > 0.0f)) {
                float f1 = (float)(Math.sqrt(f + 1.0f) * 2.0);
                arr_f[0] = 0.25f * f1;
                arr_f[1] = (arr2_f[2][1] - arr2_f[1][2]) / f1;
                arr_f[2] = (arr2_f[0][2] - arr2_f[2][0]) / f1;
                arr_f[3] = (arr2_f[1][0] - arr2_f[0][1]) / f1;
                return;
            }
            if(((arr2_f[0][0] > arr2_f[1][1])) && ((arr2_f[0][0] > arr2_f[2][2]))) {
                float f2 = ((float)Math.sqrt(arr2_f[0][0] + 1.0f - arr2_f[1][1] - arr2_f[2][2])) * 2.0f;
                arr_f[0] = (arr2_f[2][1] - arr2_f[1][2]) / f2;
                arr_f[1] = 0.25f * f2;
                arr_f[2] = (arr2_f[0][1] + arr2_f[1][0]) / f2;
                arr_f[3] = (arr2_f[0][2] + arr2_f[2][0]) / f2;
                return;
            }
            if((arr2_f[1][1] > arr2_f[2][2])) {
                float f3 = ((float)Math.sqrt(arr2_f[1][1] + 1.0f - arr2_f[0][0] - arr2_f[2][2])) * 2.0f;
                arr_f[0] = (arr2_f[0][2] + arr2_f[2][0]) / f3;
                arr_f[1] = (arr2_f[0][1] + arr2_f[1][0]) / f3;
                arr_f[2] = 0.25f * f3;
                arr_f[0] = (arr2_f[1][2] - arr2_f[2][1]) / f3;
                return;
            }
            float f4 = ((float)Math.sqrt(arr2_f[2][2] + 1.0f - arr2_f[0][0] - arr2_f[1][1])) * 2.0f;
            arr_f[0] = (arr2_f[1][0] + arr2_f[0][1]) / f4;
            arr_f[1] = (arr2_f[0][2] + arr2_f[2][0]) / f4;
            arr_f[2] = (arr2_f[1][2] - arr2_f[2][1]) / f4;
            arr_f[3] = f4 * 0.25f;
        }
    }

    public static float[][] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[][] arr2_f, float[][] arr2_f1) {
    }

    public static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type parser$Type0, Resources resources0, InputStream inputStream0, boolean z, float f) {
        IParser iParser0 = Parser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parser$Type0, resources0, inputStream0, z);
        iParser0.parse();
        Object3dContainer object3dContainer0 = iParser0.dlQ();
        object3dContainer0.dkN().x = f;
        object3dContainer0.dkN().y = f;
        object3dContainer0.dkN().z = f;
        return object3dContainer0;
    }

    public static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type parser$Type0, Resources resources0, InputStream inputStream0, boolean z, float f, float f1, float f2, float f3) {
        Object3dContainer object3dContainer0 = ArUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parser$Type0, resources0, inputStream0, z, f);
        object3dContainer0.dkL().x = f1;
        object3dContainer0.dkL().y = f2;
        object3dContainer0.dkL().z = f3;
        return object3dContainer0;
    }

    public static Object3dContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type parser$Type0, Resources resources0, InputStream inputStream0, boolean z, float f, float f1, float f2, float f3, float f4, float f5, float f6) {
    }

    public static Number3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GL11 gL110, float f, float f1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v, float[] arr_f1) {
        if(arr_f != null && arr_f.length - v >= 4 && arr_f1 != null && arr_f1.length >= 3) {
            float f = arr_f[v];
            float f1 = arr_f[v + 1];
            float f2 = arr_f[v + 2];
            float f3 = arr_f[v + 3];
            float f4 = f2 * f2;
            arr_f1[0] = (float)Math.toDegrees(Math.atan2((f * f1 + f2 * f3) * 2.0f, 1.0f - (f1 * f1 + f4) * 2.0f));
            arr_f1[1] = (float)Math.toDegrees(Math.asin((f * f2 - f3 * f1) * 2.0f));
            arr_f1[2] = (float)Math.toDegrees(Math.atan2((f * f3 + f1 * f2) * 2.0f, 1.0f - (f4 + f3 * f3) * 2.0f));
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[][] arr2_f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[][] arr2_f, float[][] arr2_f1) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GL11 gL110, float f, float f1, float f2) {
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[][] arr2_f, float[] arr_f) {
    }

    public static void o(String s, String s1) {
    }

    public static void xs(String s) {
    }
}

