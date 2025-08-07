package dji.midware.media.opengl;

import android.opengl.GLUtils;
import android.util.Log;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.MediaLogger;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Set;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

public class GLContextMgr extends GLContextMgrBase {
    public static class ExtraSurfaceInfo {
        public int height;
        public EGLSurface kXE;
        public EGLSurface kXF;
        public int kXG;
        public int width;

        public ExtraSurfaceInfo(EGLSurface eGLSurface0, EGLSurface eGLSurface1, int v, int v1, int v2) {
        }
    }

    private static final int EGL_RECORDABLE_ANDROID;
    public static final String TAG;
    private EGL10 ilk;
    private EGLDisplay ill;
    private EGLContext ilo;
    private EGLSurface kXA;
    private EGLSurface kXB;
    private Hashtable kXC;
    private Hashtable kXD;
    private EGLConfig[] kXz;

    private EGLConfig Kkkkkkkkkkkkkkkkkkkkk(boolean z, boolean z1) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(String s, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGLContext eGLContext0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, int v, int v1, int v2) {
        if(s != null && !"".equals(s)) {
            DJIVideoDecoder.log2File(("bind extra surface, name=" + s + " surface=" + object0 + " wid=" + v + " hei=" + v1 + " interval=" + v2));
            if(object0 != null && v > 0 && v1 > 0) {
                if(this.zm(s)) {
                    this.zp(s);
                }
                EGLSurface eGLSurface0 = this.ilk.eglCreateWindowSurface(this.ill, this.kXz[0], object0, null);
                this.kXC.put(s, new ExtraSurfaceInfo(eGLSurface0, eGLSurface0, v, v1, v2));
                this.zl("bind surface");
                if(!eGLSurface0.equals(EGL10.EGL_NO_SURFACE)) {
                    MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "GLContextMgr17", "initOnScreenSurface() done");
                    return true;
                }
                int v3 = this.ilk.eglGetError();
                if(v3 == 0x300B) {
                    DJIVideoDecoder.log2File("create pBuffer returned EGL_BAD_NATIVE_WINDOW!!!!!!!!!!!!!");
                }
                DJIVideoDecoder.log2File(("create pBuffer failed : " + GLUtils.getEGLErrorString(v3) + "!!!!!!!!!!!"));
                return false;
            }
            this.zp(s);
            MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "GLContextMgr17", "initOnScreenSurface() done");
            return true;
        }
        return false;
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

    public EGLContext dCD() {
        return this.ilo;
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCE() {
    }

    public int dCF() {
    }

    public Set dCG() {
    }

    public void dCH() {
    }

    protected void dCI() {
        this.ill = this.ilk.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if(!this.ill.equals(EGL10.EGL_NO_DISPLAY)) {
            if(this.ilk.eglInitialize(this.ill, new int[2])) {
                this.zl("initDisplay");
                MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "GLContextMgr17", "initDisplay() done");
                return;
            }
            throw new RuntimeException("eglInitialize failed : " + GLUtils.getEGLErrorString(this.ilk.eglGetError()));
        }
        throw new RuntimeException("eglGetdisplay failed : " + GLUtils.getEGLErrorString(this.ilk.eglGetError()));
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCJ() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCK() {
        if(this.ilk != null && (this.ill != null && !this.ill.equals(EGL10.EGL_NO_DISPLAY))) {
            this.ilk.eglMakeCurrent(this.ill, this.kXB, this.kXA, this.ilo);
            this.zl("make Current this context");
        }
        if(DJIVideoUtil.uF(false)) {
            Log.i("GLContextMgr17", "after make on-screen current() : time=" + System.currentTimeMillis());
        }
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void dCL() {
        this.kXA = this.ilk.eglGetCurrentSurface(0x305A);
        this.kXB = this.ilk.eglGetCurrentSurface(0x3059);
        this.ilo = this.ilk.eglGetCurrentContext();
        this.ill = this.ilk.eglGetCurrentDisplay();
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
        boolean z = this.ill != null && !this.ill.equals(EGL10.EGL_NO_DISPLAY);
        boolean z1 = this.ilo != null && !this.ilo.equals(EGL10.EGL_NO_CONTEXT);
        MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "GLContextMgr17", String.format(Locale.US, "_display=%b, _context=%b", Boolean.valueOf(z), Boolean.valueOf(z1)));
        return (z) && (z1);
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public String dCQ() {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    public void fg(Object object0) {
    }

    public long getLastExtraDrawTime(String s) {
    }

    @Override  // dji.midware.media.opengl.GLContextMgrBase
    protected void zl(String s) {
    }

    public boolean zm(String s) {
    }

    public ExtraSurfaceInfo zn(String s) {
    }

    public void zo(String s) {
    }

    public void zp(String s) {
    }

    public void zq(String s) {
    }
}

