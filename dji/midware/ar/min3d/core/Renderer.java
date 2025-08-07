package dji.midware.ar.min3d.core;

import android.app.ActivityManager.MemoryInfo;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView.Renderer;
import android.opengl.GLU;
import android.util.Log;
import dji.midware.ar.min3d.vos.TexEnvxVo;
import dji.midware.ar.min3d.vos.TextureVo;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class Renderer implements GLSurfaceView.Renderer {
    private TextureManager jWv;
    public static final int jXJ;
    private GL10 jXK;
    private float jXL;
    private IntBuffer jXM;
    private FloatBuffer jXN;
    private boolean jXO;
    public static final int jXP;
    private boolean jXQ;
    private long jXR;
    private float jXS;
    private long jXT;
    private ActivityManager jXU;
    private ActivityManager.MemoryInfo jXV;
    private Scene jXu;

    public Renderer(Scene scene0) {
    }

    void Im(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0) {
        for(int v = 0; v < RenderCaps.dla(); ++v) {
            this.jXK.glActiveTexture(0x84C0 + v);
            this.jXK.glClientActiveTexture(0x84C0 + v);
            if((object3d0.dkH()) && (object3d0.dky())) {
                object3d0.dkq().dkE().dko().position(0);
                this.jXK.glTexCoordPointer(2, 0x1406, 0, object3d0.dkq().dkE().dko());
                TextureVo textureVo0 = v >= object3d0.dks().size() ? null : object3d0.dks().In(v);
                if(textureVo0 == null) {
                    this.jXK.glBindTexture(0xDE1, 0);
                    this.jXK.glDisable(0xDE1);
                    this.jXK.glDisableClientState(0x8078);
                }
                else {
                    int v1 = this.jWv.xA(textureVo0.kbe);
                    this.jXK.glBindTexture(0xDE1, v1);
                    this.jXK.glEnable(0xDE1);
                    this.jXK.glEnableClientState(0x8078);
                    int v2 = this.jWv.xB(textureVo0.kbe) ? 0x2701 : 0x2600;
                    this.jXK.glTexParameterf(0xDE1, 0x2801, ((float)v2));
                    this.jXK.glTexParameterf(0xDE1, 0x2800, 9729.0f);
                    for(int v3 = 0; v3 < textureVo0.kbj.size(); ++v3) {
                        this.jXK.glTexEnvx(0x2300, ((TexEnvxVo)textureVo0.kbj.get(v3)).kbd, ((TexEnvxVo)textureVo0.kbj.get(v3)).cMw);
                    }
                    int v4 = 0x2901;
                    this.jXK.glTexParameterx(0xDE1, 0x2802, (textureVo0.kbf ? 0x2901 : 0x812F));
                    GL10 gL100 = this.jXK;
                    if(!textureVo0.kbg) {
                        v4 = 0x812F;
                    }
                    gL100.glTexParameterx(0xDE1, 0x2803, v4);
                    if(((textureVo0.kbh != 0.0f)) || textureVo0.kbi != 0.0f) {
                        this.jXK.glMatrixMode(5890);
                        this.jXK.glLoadIdentity();
                        this.jXK.glTranslatef(textureVo0.kbh, textureVo0.kbi, 0.0f);
                        this.jXK.glMatrixMode(0x1700);
                    }
                }
            }
            else {
                this.jXK.glBindTexture(0xDE1, 0);
                this.jXK.glDisable(0xDE1);
                this.jXK.glDisableClientState(0x8078);
            }
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GL10 gL100) {
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, boolean z) {
    }

    public float dlk() {
    }

    public GL10 dll() {
    }

    public float dlm() {
        return this.jXS;
    }

    public long dln() {
        this.jXU.getMemoryInfo(this.jXV);
        return this.jXV.availMem;
    }

    protected void dlo() {
        if(this.jXu.dlw().kat.isDirty()) {
            this.dlr();
        }
        this.jXK.glMatrixMode(0x1700);
        this.jXK.glLoadIdentity();
        GLU.gluLookAt(this.jXK, this.jXu.dlw().kaq.x, this.jXu.dlw().kaq.y, this.jXu.dlw().kaq.z, this.jXu.dlw().kar.x, this.jXu.dlw().kar.y, this.jXu.dlw().kar.z, this.jXu.dlw().kas.x, this.jXu.dlw().kas.y, this.jXu.dlw().kas.z);
        if(this.jXu.dlx().isDirty()) {
            this.jXK.glClearColor(((float)this.jXu.dlx().dlW()) / 255.0f, ((float)this.jXu.dlx().dlX()) / 255.0f, ((float)this.jXu.dlx().dlY()) / 255.0f, ((float)this.jXu.dlx().dlZ()) / 255.0f);
            this.jXu.dlx().dlO();
        }
        this.jXK.glClear(0x4100);
        this.dlp();
        this.jXK.glEnableClientState(0x8074);
    }

    protected void dlp() {
    }

    protected void dlq() {
    }

    protected void dlr() {
    }

    private void dls() {
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gL100) {
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gL100, int v, int v1) {
        Log.i("Min3D", "Renderer.onSurfaceChanged()");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jXK);
        this.jXL = ((float)v) / ((float)v1);
        this.jXK.glViewport(0, 0, v, v1);
        this.jXK.glMatrixMode(0x1701);
        this.jXK.glLoadIdentity();
        this.dlr();
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
    }

    public void qE(boolean z) {
    }

    private void reset() {
    }
}

