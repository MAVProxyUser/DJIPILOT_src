package dji.midware.media.opengl;

import android.opengl.GLES20;
import java.nio.ByteBuffer;

public class GLUtil {
    public static boolean DEBUG;
    public static String TAG;
    public static final int kXM;

    static {
    }

    public static int Kkkkkkkkk(int v, boolean z) {
        int[] arr_v = new int[1];
        GLES20.glGenTextures(1, arr_v, 0);
        int v1 = arr_v[0];
        GLES20.glBindTexture(v, v1);
        GLUtil.zl("glBindTexture mTextureID");
        GLES20.glTexParameterf(v, 0x2801, 9728.0f);
        GLES20.glTexParameterf(v, 0x2800, 9729.0f);
        if(z) {
            GLES20.glTexParameteri(v, 0x2802, 0x2901);
            GLES20.glTexParameteri(v, 0x2803, 0x2901);
        }
        else {
            GLES20.glTexParameteri(v, 0x2802, 0x812F);
            GLES20.glTexParameteri(v, 0x2803, 0x812F);
        }
        GLUtil.zl("glTexParameter");
        return v1;
    }

    public static int Rt(int v) {
        return GLUtil.Kkkkkkkkk(v, false);
    }

    public static void Ru(int v) {
    }

    public static void Rv(int v) {
        if(v >= 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{v}, 0);
        }
    }

    public static void Rw(int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, ByteBuffer byteBuffer0, int v2, int v3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1, int v2) {
    }

    public static void clearError() {
    }

    public static int dCS() {
    }

    public static void zl(String s) {
    }
}

