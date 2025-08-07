package dji.midware.ar.min3d;

import android.content.Context;
import android.graphics.Bitmap;
import dji.midware.ar.min3d.core.Object3d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class Utils {
    public static final float jWw;
    private static final int jWx;

    public static Bitmap HR(int v) {
    }

    public static Bitmap Illllllllllllllllllllllll(Context context0, int v) {
    }

    public static FloatBuffer Wwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(12);
        byteBuffer0.order(ByteOrder.nativeOrder());
        FloatBuffer floatBuffer0 = byteBuffer0.asFloatBuffer();
        floatBuffer0.put(f);
        floatBuffer0.put(f1);
        floatBuffer0.put(f2);
        floatBuffer0.position(0);
        return floatBuffer0;
    }

    public static FloatBuffer Wwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0, int v, int v1, int v2, int v3) {
    }
}

