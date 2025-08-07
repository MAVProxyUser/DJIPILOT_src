package dji.midware.ar.min3d.animation;

import dji.midware.ar.min3d.core.FacesBufferedList;
import dji.midware.ar.min3d.core.Object3d;
import dji.midware.ar.min3d.core.TextureList;
import dji.midware.ar.min3d.core.Vertices;

public class AnimationObject3d extends Object3d {
    private long currentTime;
    private float interpolation;
    private int jWA;
    private boolean jWB;
    private float jWC;
    private boolean jWD;
    private String jWE;
    private int jWF;
    private int jWy;
    private KeyFrame[] jWz;
    private boolean loop;
    private long startTime;

    public AnimationObject3d(int v, int v1, int v2) {
    }

    public AnimationObject3d(Vertices vertices0, FacesBufferedList facesBufferedList0, TextureList textureList0, KeyFrame[] arr_keyFrame) {
    }

    public void Wwww(String s, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyFrame keyFrame0) {
        int v = this.jWA;
        this.jWA = v + 1;
        this.jWz[v] = keyFrame0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyFrame[] arr_keyFrame) {
    }

    public void cB(float f) {
    }

    public int djW() {
    }

    public float djX() {
    }

    public KeyFrame[] djY() {
    }

    public boolean djZ() {
    }

    public void pause() {
    }

    public void play() {
    }

    public final Object3d qt(boolean z) {
    }

    public void qu(boolean z) {
    }

    public void stop() {
    }

    public void update() {
        if((this.jWB) && (this.jWD)) {
            this.currentTime = System.currentTimeMillis();
            KeyFrame[] arr_keyFrame = this.jWz;
            int v = this.jWA;
            KeyFrame keyFrame0 = arr_keyFrame[v];
            KeyFrame keyFrame1 = arr_keyFrame[(v + 1) % this.jWy];
            if(this.jWE != null && !this.jWE.equals(keyFrame0.getName())) {
                if(!this.loop) {
                    this.stop();
                    return;
                }
                this.jWA = this.jWF;
                return;
            }
            float[] arr_f = keyFrame0.dka();
            float[] arr_f1 = keyFrame1.dka();
            float[] arr_f2 = keyFrame0.dkc();
            float[] arr_f3 = keyFrame1.dkc();
            float[] arr_f4 = new float[arr_f.length];
            float[] arr_f5 = new float[arr_f.length];
            for(int v1 = 0; v1 < arr_f.length; v1 += 3) {
                float f = this.interpolation;
                arr_f4[v1] = arr_f[v1] + (arr_f1[v1] - arr_f[v1]) * f;
                arr_f4[v1 + 1] = arr_f[v1 + 1] + (arr_f1[v1 + 1] - arr_f[v1 + 1]) * f;
                arr_f4[v1 + 2] = arr_f[v1 + 2] + (arr_f1[v1 + 2] - arr_f[v1 + 2]) * f;
                arr_f5[v1] = arr_f2[v1] + (arr_f3[v1] - arr_f2[v1]) * f;
                arr_f5[v1 + 1] = arr_f2[v1 + 1] + (arr_f3[v1 + 1] - arr_f2[v1 + 1]) * f;
                arr_f5[v1 + 2] = arr_f2[v1 + 2] + f * (arr_f3[v1 + 2] - arr_f2[v1 + 2]);
            }
            this.interpolation += this.jWC * ((float)(this.currentTime - this.startTime)) / 1000.0f;
            this.dkq().Wwwwwwwwwwwwwwww(arr_f5);
            this.dkq().Wwwwwwwwwwwwwwwww(arr_f4);
            if((this.interpolation > 1.0f)) {
                this.interpolation = 0.0f;
                ++this.jWA;
                if(this.jWA >= this.jWy) {
                    this.jWA = 0;
                }
            }
            this.startTime = System.currentTimeMillis();
        }
    }

    public void xt(String s) {
    }
}

