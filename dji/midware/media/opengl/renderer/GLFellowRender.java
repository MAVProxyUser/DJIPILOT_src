package dji.midware.media.opengl.renderer;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class GLFellowRender extends GLIdentityRender {
    private GLRenderBase kYs;

    public GLFellowRender(boolean z, GLRenderBase gLRenderBase0) {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected FloatBuffer dCX() {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected FloatBuffer dCY() {
        return this.kYs.dCY();
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected IntBuffer dCZ() {
    }

    @Override  // dji.midware.media.opengl.renderer.GLRenderBase
    protected int dDa() {
    }
}

