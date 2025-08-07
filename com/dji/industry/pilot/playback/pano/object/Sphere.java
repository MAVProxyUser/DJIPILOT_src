package com.dji.industry.pilot.playback.pano.object;

import com.dji.industry.pilot.playback.pano.util.BufferUtils;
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
        int v3 = v1 + 1;
        int v4 = v2 + 1;
        int v5 = v3 * v4;
        float[] arr_f = new float[v5 * 3];
        float[] arr_f1 = new float[v5 * 2];
        short[] arr_v = new short[v5 * 6];
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        while(v6 < v3) {
            int v9 = v8;
            int v10 = v7;
            int v11 = 0;
            while(v11 < v4) {
                double f = ((double)v11) * 6.283185 * ((double)(1.0f / ((float)v2)));
                double f1 = ((double)v6) * 3.141593 * ((double)(1.0f / ((float)v1)));
                int v12 = v10 + 1;
                arr_f1[v10] = ((float)v11) * (1.0f / ((float)v2));
                v10 = v12 + 1;
                arr_f1[v12] = 1.0f - ((float)v6) * (1.0f / ((float)v1));
                arr_f[v9] = ((float)(Math.cos(f) * Math.sin(f1))) * ((float)v);
                int v13 = v9 + 2;
                arr_f[v9 + 1] = ((float)Math.sin(-1.570796 + f1)) * ((float)v);
                v9 = v13 + 1;
                arr_f[v13] = ((float)(Math.sin(f) * Math.sin(f1))) * ((float)v);
                v11 = (short)(v11 + 1);
                v6 = v6;
                v3 = v3;
                v4 = v4;
                arr_f = arr_f;
                arr_v = arr_v;
            }
            v6 = (short)(v6 + 1);
            v7 = v10;
            v8 = v9;
            arr_f = arr_f;
            arr_v = arr_v;
        }
        int v14 = 0;
        for(int v15 = 0; v14 < v1; v15 = v16) {
            int v16 = v15;
            for(int v17 = 0; v17 < v2; v17 = (short)(v17 + 1)) {
                int v18 = v14 * v4;
                arr_v[v16] = (short)(v18 + v17);
                int v19 = (v14 + 1) * v4;
                short v20 = (short)(v19 + v17);
                arr_v[v16 + 1] = v20;
                short v21 = (short)(v18 + (v17 + 1));
                arr_v[v16 + 2] = v21;
                int v22 = v16 + 4;
                arr_v[v16 + 3] = v21;
                arr_v[v22] = v20;
                v16 = v22 + 2;
                arr_v[v22 + 1] = (short)(v19 + (v17 + 1));
            }
            v14 = (short)(v14 + 1);
        }
        this.gaP = BufferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f, 0);
        this.gaQ = BufferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f1, 0);
        this.gaS = BufferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, 0);
        this.gaT = arr_v.length;
    }

    public void bxy() {
    }

    public void uG(int v) {
    }

    public void uH(int v) {
    }
}

