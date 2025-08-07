package dji.midware.media.opengl.renderer;

import android.opengl.GLES20;
import java.nio.ByteBuffer;

public class GLGrayRender extends GLRenderBase {
    private static String TAG;
    private byte[] kYA;
    private int kYB;
    private int kYC;
    protected boolean kYt;
    final boolean kYu;
    final boolean kYv;
    private final String kYw;
    private final String kYx;
    private final String kYy;
    private byte[] kYz;

    static {
    }

    public GLGrayRender(boolean z, boolean z1) {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected void Ry() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1, int v2, int v3) {
        GLES20.glPixelStorei(0xD05, 4);
        GLES20.glReadPixels(v, v1, v2, v3, 6408, 0x1401, byteBuffer0);
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected String dDb() {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected String dDc() {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected void dDd() {
    }
}

