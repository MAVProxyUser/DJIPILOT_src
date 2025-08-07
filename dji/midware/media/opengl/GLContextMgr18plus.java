package dji.midware.media.opengl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Log;

public class GLContextMgr18plus extends GLContextMgrBase {
    public static final String TAG;
    private EGLConfig[] kXH;
    private EGLDisplay kXI;
    private EGLContext kXJ;
    private EGLSurface kXK;
    private EGLSurface kXL;

    public GLContextMgr18plus() {
        this.kXI = EGL14.EGL_NO_DISPLAY;
        this.kXJ = EGL14.EGL_NO_CONTEXT;
        this.kXK = EGL14.EGL_NO_SURFACE;
        this.kXL = EGL14.EGL_NO_SURFACE;
        this.jKL = true;
        this.dCI();
        this.dCC();
        Log.i("GLContextMgr18", "GLContextMgr18 init successful!");
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void an(long v) {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public int bxq() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public int bxr() {
    }

    protected void dCC() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCE() {
    }

    protected void dCI() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCJ() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCK() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCL() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCM() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCN() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCO() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public boolean dCP() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public String dCQ() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void fg(Object object0) {
    }
}

