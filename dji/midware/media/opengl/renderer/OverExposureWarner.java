package dji.midware.media.opengl.renderer;

public class OverExposureWarner extends GLRenderBase {
    public static class OverExposureWarnerStatus {
        public boolean enable;
        public int kZw;

        public OverExposureWarnerStatus(boolean z, int v) {
            this.enable = false;
            this.kZw = 0;
            this.enable = z;
            this.kZw = v;
        }
    }

    private static final String TAG;
    private static String kYH;
    private boolean kYu;
    private static String kZo;
    private int kZp;
    private int kZq;
    private int kZr;
    private int kZs;
    private int kZt;
    private long kZu;
    private int kZv;

    static {
    }

    public OverExposureWarner(boolean z, int v) {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected void Ry() {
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

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    public void release() {
    }
}

