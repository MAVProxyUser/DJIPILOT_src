package dji.midware.ar.min3d.objectPrimitives;

import dji.midware.ar.min3d.Utils;
import dji.midware.ar.min3d.core.Object3dContainer;
import dji.midware.ar.min3d.vos.Color4;

public class Box extends Object3dContainer {
    private Color4[] jYt;
    private float jYu;
    private float jYv;
    private float jYw;

    public Box(float f, float f1, float f2) {
    }

    public Box(float f, float f1, float f2, Color4 color40) {
    }

    public Box(float f, float f1, float f2, Color4[] arr_color4) {
    }

    public Box(float f, float f1, float f2, Color4[] arr_color4, Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    private void dlP() {
        float f = this.jYu / 2.0f;
        float f1 = this.jYv / 2.0f;
        float f2 = this.jYw / 2.0f;
        Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, f1, f2, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, this.jYt[0].kaw, this.jYt[0].g, this.jYt[0].b, this.jYt[0].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, this.jYt[0].kaw, this.jYt[0].g, this.jYt[0].b, this.jYt[0].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, -f1, f2, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, this.jYt[0].kaw, this.jYt[0].g, this.jYt[0].b, this.jYt[0].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, -f1, f2, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, this.jYt[0].kaw, this.jYt[0].g, this.jYt[0].b, this.jYt[0].kax));
        Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, this.jYt[1].kaw, this.jYt[1].g, this.jYt[1].b, this.jYt[1].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, -f2, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, this.jYt[1].kaw, this.jYt[1].g, this.jYt[1].b, this.jYt[1].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, -f1, -f2, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, this.jYt[1].kaw, this.jYt[1].g, this.jYt[1].b, this.jYt[1].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, -f1, f2, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, this.jYt[1].kaw, this.jYt[1].g, this.jYt[1].b, this.jYt[1].kax));
        Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, -f2, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.jYt[2].kaw, this.jYt[2].g, this.jYt[2].b, this.jYt[2].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, f1, -f2, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.jYt[2].kaw, this.jYt[2].g, this.jYt[2].b, this.jYt[2].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, -f1, -f2, 1.0f, 1.0f, 0.0f, 0.0f, -1.0f, this.jYt[2].kaw, this.jYt[2].g, this.jYt[2].b, this.jYt[2].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, -f1, -f2, 0.0f, 1.0f, 0.0f, 0.0f, -1.0f, this.jYt[2].kaw, this.jYt[2].g, this.jYt[2].b, this.jYt[2].kax));
        Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, f1, -f2, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, this.jYt[3].kaw, this.jYt[3].g, this.jYt[3].b, this.jYt[3].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, f1, f2, 1.0f, 0.0f, -1.0f, 0.0f, 0.0f, this.jYt[3].kaw, this.jYt[3].g, this.jYt[3].b, this.jYt[3].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, -f1, f2, 1.0f, 1.0f, -1.0f, 0.0f, 0.0f, this.jYt[3].kaw, this.jYt[3].g, this.jYt[3].b, this.jYt[3].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, -f1, -f2, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, this.jYt[3].kaw, this.jYt[3].g, this.jYt[3].b, this.jYt[3].kax));
        Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, f1, -f2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, this.jYt[4].kaw, this.jYt[4].g, this.jYt[4].b, this.jYt[4].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, -f2, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, this.jYt[4].kaw, this.jYt[4].g, this.jYt[4].b, this.jYt[4].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, this.jYt[4].kaw, this.jYt[4].g, this.jYt[4].b, this.jYt[4].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, f1, f2, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, this.jYt[4].kaw, this.jYt[4].g, this.jYt[4].b, this.jYt[4].kax));
        Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, -f1, f2, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, this.jYt[5].kaw, this.jYt[5].g, this.jYt[5].b, this.jYt[5].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, -f1, f2, 1.0f, 0.0f, 0.0f, -1.0f, 0.0f, this.jYt[5].kaw, this.jYt[5].g, this.jYt[5].b, this.jYt[5].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, -f1, -f2, 1.0f, 1.0f, 0.0f, -1.0f, 0.0f, this.jYt[5].kaw, this.jYt[5].g, this.jYt[5].b, this.jYt[5].kax), this.dkq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f, -f1, -f2, 0.0f, 1.0f, 0.0f, -1.0f, 0.0f, this.jYt[5].kaw, this.jYt[5].g, this.jYt[5].b, this.jYt[5].kax));
    }
}

