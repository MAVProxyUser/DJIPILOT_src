package dji.midware.media.opengl.renderer;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import dji.midware.media.MediaLogger;
import dji.midware.media.opengl.GLUtil;
import dji.midware.media.opengl.extra.FrameBufferTexturePair;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public abstract class GLRenderBase {
    private static boolean DEBUG;
    private static String TAG;
    private float[] gaL;
    protected int gaX;
    protected static final int kYP;
    protected static final int kYQ;
    private static final int kYR;
    private static final int kYS;
    private static final int kYT;
    private static final int kYU;
    protected float[] kYV;
    protected float[] kYW;
    protected int[] kYX;
    protected FloatBuffer kYY;
    protected FloatBuffer kYZ;
    protected IntBuffer kZa;
    private int kZb;
    private int kZc;
    private int kZd;
    private int kZe;
    private int kZf;
    protected int kZg;
    protected int kZh;
    private float[] kZi;

    static {
    }

    protected void Illllllllllll(int v, int v1, int v2) {
    }

    protected void Kkkkkkkkkkkkkkkkkkkkk(int v, String s) {
    }

    private void Ry(int v) {
        GLES20.glDeleteShader(v);
    }

    protected abstract void Ry();

    private int Wwwwwwwwwww(int v, String s) {
        int v1 = GLES20.glCreateShader(v);
        GLUtil.zl(("glCreateShader type=" + v));
        GLES20.glShaderSource(v1, s);
        GLES20.glCompileShader(v1);
        int[] arr_v = new int[1];
        GLES20.glGetShaderiv(v1, 0x8B81, arr_v, 0);
        if(arr_v[0] == 0) {
            Log.e("GLRenderBase", "Could not compile shader " + v + ":");
            Log.e("GLRenderBase", " " + GLES20.glGetShaderInfoLog(v1));
            GLES20.glDeleteShader(v1);
            return 0;
        }
        return v1;
    }

    private float[] Wwwwwwwwwwwwww(float[] arr_f) {
    }

    protected void Wwwwwwwwwwwwwww(float[] arr_f) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float[] arr_f, boolean z, float f, int v2, int v3, int v4, int v5, int v6, int v7) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float[] arr_f, boolean z, float f, int v2, int v3, int v4, int v5, int v6, int v7) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float[] arr_f, boolean z, float f, int v2, int v3) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float[] arr_f, boolean z, float f, int v2, int v3, int v4, int v5) {
        float[] arr_f1 = arr_f;
        if(v < 0) {
            return;
        }
        if(arr_f1 == null || arr_f1.length != 16) {
            arr_f1 = new float[16];
            Matrix.setIdentityM(arr_f1, 0);
            MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLRenderBase.DEBUG, "GLRenderBase", "using default mSTMatrix");
        }
        GLES20.glViewport(v2, v3, v4, v5);
        this.kZg = v4;
        this.kZh = v5;
        GLUtil.zl("GLRenderBase draw: set viewPort");
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(0x4000);
        GLUtil.zl("GLRenderBase draw: after clear");
        GLES20.glUseProgram(this.gaX);
        GLUtil.zl("GLRenderBase draw: after glUseProgram");
        this.kYY.position(0);
        GLES20.glVertexAttribPointer(this.kZb, 3, 0x1406, false, 12, this.dCX());
        GLUtil.zl("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.kZb);
        GLUtil.zl("glEnableVertexAttribArray maPositionHandle");
        this.kYZ.position(0);
        GLES20.glVertexAttribPointer(this.kZc, 2, 0x1406, false, 8, this.dCY());
        GLUtil.zl("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.kZc);
        GLUtil.zl("glEnableVertexAttribArray maTextureHandle");
        Matrix.setRotateM(this.gaL, 0, f, 0.0f, 0.0f, 1.0f);
        GLES20.glUniformMatrix4fv(this.kZd, 1, false, this.gaL, 0);
        int v6 = this.kZe;
        if(z) {
            arr_f1 = this.Wwwwwwwwwwwwww(arr_f1);
        }
        GLES20.glUniformMatrix4fv(v6, 1, false, arr_f1, 0);
        this.Illllllllllll(0x84C0, v1, v);
        GLES20.glUniform1i(this.kZf, 0);
        this.dDd();
        GLES20.glDrawElements(4, this.dDa(), 0x1405, this.dCZ());
        GLUtil.zl("glDrawArrays");
        this.Illllllllllll(0x84C0, v1, 0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float[] arr_f, boolean z, float f, int v2, int v3, int v4, int v5, int v6, int v7) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float[] arr_f, float f, int v1, int v2, int v3, int v4) {
        if(v >= 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, 0xDE1, arr_f, false, f, v1, v2, v3, v4);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameBufferTexturePair frameBufferTexturePair0, int v, int v1, float[] arr_f, boolean z, float f, int v2, int v3, int v4, int v5) {
    }

    protected FloatBuffer dCX() {
    }

    protected FloatBuffer dCY() {
    }

    protected IntBuffer dCZ() {
    }

    protected int dDa() {
    }

    protected abstract String dDb();

    protected abstract String dDc();

    protected abstract void dDd();

    protected void dDe() {
    }

    private void dDf() {
    }

    public void init() {
    }

    public void release() {
    }
}

