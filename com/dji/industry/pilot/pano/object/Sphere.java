package com.dji.industry.pilot.pano.object;

import android.opengl.GLES30;
import com.dji.industry.pilot.pano.util.GLUtils;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

public class Sphere {
    private static final double PI;
    private final FloatBuffer gaP;
    private final FloatBuffer gaQ;
    private static final double gaR;
    private final ShortBuffer gaS;
    private final int gaT;

    public Sphere(int v, int v1, int v2) {
    }

    public void bxy() {
        this.gaS.position(0);
        GLES30.glDrawElements(4, this.gaT, 0x1403, this.gaS);
    }

    public void uG(int v) {
        this.gaP.position(0);
        GLES30.glVertexAttribPointer(v, 3, 0x1406, false, 0, this.gaP);
        GLUtils.kE("glVertexAttribPointer(Vertices)");
        GLES30.glEnableVertexAttribArray(v);
        GLUtils.kE("glEnableVertexAttribArray(Vertices)");
    }

    public void uH(int v) {
    }
}

