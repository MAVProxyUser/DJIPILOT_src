package dji.midware.natives;

import android.graphics.Bitmap;

public class Vision {
    static {
    }

    public static native void HDBokeh(Bitmap arg0) {
    }

    public static native void decodeYUV420SP(byte[] arg0, int arg1, int arg2, String arg3) {
    }

    public static native int getDenseDepth(Bitmap arg0, Bitmap[] arg1, String arg2, String arg3, double arg4, double arg5, double arg6) {
    }

    public static native void initCallback() {
    }

    public static void loadLibrary() {
    }

    public static native void pano180(String[] arg0, float[] arg1, float[] arg2, String arg3) {
    }

    public static native void pano1x3(String[] arg0, float[] arg1, float[] arg2, String arg3) {
    }

    public static native void pano3x3(String[] arg0, float[] arg1, float[] arg2, String arg3) {
    }

    public static native void panoSphere(String[] arg0, float[] arg1, float[] arg2, String arg3) {
    }

    public static native int poseFromImages(Bitmap[] arg0, double arg1, double arg2, double arg3) {
    }

    public static native int[] render(String arg0, Bitmap arg1, Bitmap arg2, int arg3, int arg4, double arg5) {
    }

    public static native void saveResult(String arg0) {
    }

    public static native void setParams(int arg0, int arg1, float arg2, int arg3, int arg4, float arg5, float arg6) {
    }

    public static native void test() {
    }
}

