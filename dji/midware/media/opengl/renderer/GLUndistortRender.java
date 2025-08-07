package dji.midware.media.opengl.renderer;

public class GLUndistortRender extends GLRenderBase {
    protected static final String gaY;
    private float k1;
    private float k2;
    private float k3;
    protected static final String kYD;
    protected static final String kYE;
    protected final boolean kYu;
    private int kZj;
    private int kZk;
    private int kZl;
    private int kZm;
    private int kZn;
    private float p1;
    private float p2;

    public GLUndistortRender(boolean z) {
    }

    public GLUndistortRender(boolean z, float f) {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected void Ry() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4) {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected String dDb() {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected String dDc() {
        return this.kYu ? "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform float k1;\nuniform float k2;\nuniform float k3;\nuniform float p1;\nuniform float p2;\nvoid main() {\n \tfloat xd=vTextureCoord.x*2.0-1.0; \n    float yd=vTextureCoord.y*2.0-1.0; \n    float rd2=xd*xd+yd*yd;    \n    float xc=xd*(1.0-k1*rd2+k2*rd2*rd2+k3*rd2*rd2*rd2)-2.0*p1*xd*yd+p2*(rd2+2.0*xd*xd); \n   float yc=yd*(1.0-k1*rd2+k2*rd2*rd2+k3*rd2*rd2*rd2)+p1*(rd2+2.0*yd*yd)+2.0*p2*xd*yd; \n   if (xc>1.0||yc>1.0||xc<-1.0||yc<-1.0) { \n   \tgl_FragColor = vec4(0.0, 0.0, 0.0, 1.0); \n   } else { \n\t\tgl_FragColor = texture2D(sTexture, vec2(xc*0.5+0.5, yc*0.5+0.5));\n   } \n }\n" : "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected void dDd() {
    }
}

