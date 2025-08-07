package dji.midware.ar.min3d.objectPrimitives;

import dji.midware.ar.min3d.core.Object3dContainer;

public class HollowCylinder extends Object3dContainer {
    private float jYA;
    private float jYv;
    private double jYx;
    private int jYy;
    private float jYz;

    public HollowCylinder(float f, float f1, float f2, int v) {
        super(v * 4, v * 8);
        this.jYx = 0.017453;
        this.jYy = v;
        this.jYv = f2;
        this.jYz = f;
        this.jYA = f1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, this.jYv / 2.0f);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.jYv / -2.0f);
        this.qH(true);
        this.qH(false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, boolean z) {
        if(!z) {
            this.jXs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)v), ((short)v1), ((short)v2));
            this.jXs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)v1), ((short)v3), ((short)v2));
            return;
        }
        this.jXs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)v2), ((short)v3), ((short)v));
        this.jXs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)v3), ((short)v1), ((short)v));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, float f) {
    }

    private void qH(boolean z) {
        int v12;
        int v11;
        int v10;
        int v9;
        int v2;
        int v = this.jXq.size() / 2;
        for(int v1 = 0; true; ++v1) {
            v2 = this.jYy;
            if(v1 >= v2 - 1) {
                break;
            }
            int v3 = v1 * 2;
            int v4 = v3 + v;
            int v5 = v3 + 2;
            int v6 = v5 + v;
            if(!z) {
                ++v3;
                ++v4;
                ++v5;
                ++v6;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v3, v4, v5, v6, z);
        }
        int v7 = (v2 - 1) * 2;
        int v8 = v7 + v;
        if(z) {
            v9 = v;
            v10 = v7;
            v11 = v8;
            v12 = 0;
        }
        else {
            v9 = v + 1;
            v10 = v7 + 1;
            v11 = v8 + 1;
            v12 = 1;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v10, v11, v12, v9, z);
    }
}

