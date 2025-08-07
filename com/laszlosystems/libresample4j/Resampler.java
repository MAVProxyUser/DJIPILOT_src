package com.laszlosystems.libresample4j;

import java.nio.FloatBuffer;

public class Resampler {
    public static class Result {
        public final int hVX;
        public final int hVY;

        public Result(int v, int v1) {
            this.hVX = v;
            this.hVY = v1;
        }
    }

    protected static final int hVE;
    private final float[] hVF;
    private final float[] hVG;
    private final float hVH;
    private final int hVI;
    private final int hVJ;
    private final double hVK;
    private final double hVL;
    private final int hVM;
    private final float[] hVN;
    private int hVO;
    private int hVP;
    private final int hVQ;
    private final float[] hVR;
    private int hVS;
    private double hVT;

    public Resampler(Resampler resampler0) {
    }

    public Resampler(boolean z, double f, double f1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, double f, int v, int v1, float f1, float[] arr_f2, float[] arr_f3, boolean z) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1, double f, int v, int v1, float f1, float[] arr_f2, float[] arr_f3, boolean z) {
    }

    public Result Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, float[] arr_f, int v, int v1, boolean z, float[] arr_f1, int v2, int v3) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, SampleBuffers sampleBuffers0, boolean z) {
        int v27;
        int v19;
        int v18;
        float[] arr_f3;
        float[] arr_f2;
        int v17;
        int v16;
        int v15;
        int v13;
        int v7;
        int v5;
        if(f >= this.hVK && f <= this.hVL) {
            int v = sampleBuffers0.cnJ();
            int v1 = sampleBuffers0.cnI();
            float[] arr_f = this.hVF;
            float[] arr_f1 = this.hVG;
            float f1 = this.hVH;
            int v2 = this.hVJ;
            int v3 = this.hVS;
            if(v3 != 0 && v > 0) {
                int v4 = Math.min(v, v3);
                sampleBuffers0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVR, 0, v4);
                v5 = v4;
                for(int v6 = 0; true; ++v6) {
                    v7 = this.hVS;
                    if(v6 >= v7 - v4) {
                        break;
                    }
                    this.hVR[v6] = this.hVR[v6 + v4];
                }
                this.hVS = v7 - v4;
            }
            else {
                v5 = 0;
            }
            if(this.hVS != 0) {
                return v5 == 0;
            }
            if((f < 1.0)) {
                f1 = (float)(((double)f1) * f);
            }
            int v8 = v5;
            int v9 = 0;
            while(true) {
                int v10 = this.hVM - this.hVP;
                int v11 = v1 - v9;
                if(v10 >= v11) {
                    v10 = v11;
                }
                sampleBuffers0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVN, this.hVP, v10);
                int v12 = v9 + v10;
                this.hVP += v10;
                if((z) && v12 == v1) {
                    v13 = this.hVP - this.hVQ;
                    for(int v14 = 0; v14 < this.hVQ; ++v14) {
                        this.hVN[this.hVP + v14] = 0.0f;
                    }
                }
                else {
                    v13 = this.hVP - this.hVQ * 2;
                }
                if(v13 <= 0) {
                    return v12 == 0 && v8 == 0;
                }
                if((f >= 1.0)) {
                    v15 = v13;
                    v16 = v12;
                    v17 = v2;
                    arr_f2 = arr_f1;
                    arr_f3 = arr_f;
                    v18 = v1;
                    v19 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVN, this.hVR, f, v15, v2, f1, arr_f, arr_f2, false);
                }
                else {
                    v15 = v13;
                    v16 = v12;
                    v17 = v2;
                    arr_f2 = arr_f1;
                    arr_f3 = arr_f;
                    v18 = v1;
                    v19 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVN, this.hVR, f, v15, v17, f1, arr_f3, arr_f2, false);
                }
                this.hVT -= (double)v15;
                this.hVO += v15;
                double f2 = this.hVT;
                int v20 = ((int)f2) - this.hVQ;
                if(v20 != 0) {
                    this.hVT = f2 - ((double)v20);
                    this.hVO += v20;
                }
                int v21 = this.hVP - (this.hVO - this.hVQ);
                for(int v22 = 0; v22 < v21; ++v22) {
                    this.hVN[v22] = this.hVN[this.hVO - this.hVQ + v22];
                }
                this.hVP = v21;
                this.hVO = this.hVQ;
                this.hVS = v19;
                int v23 = this.hVS;
                if(v23 != 0) {
                    int v24 = v - v8;
                    if(v24 > 0) {
                        int v25 = Math.min(v24, v23);
                        sampleBuffers0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hVR, 0, v25);
                        v8 += v25;
                        for(int v26 = 0; true; ++v26) {
                            v27 = this.hVS;
                            if(v26 >= v27 - v25) {
                                break;
                            }
                            this.hVR[v26] = this.hVR[v26 + v25];
                        }
                        this.hVS = v27 - v25;
                    }
                }
                if(this.hVS != 0) {
                    return v16 == 0 && v8 == 0;
                }
                v9 = v16;
                v2 = v17;
                arr_f1 = arr_f2;
                arr_f = arr_f3;
                v1 = v18;
            }
        }
        throw new IllegalArgumentException("factor " + f + " is not between minFactor=" + this.hVK + " and maxFactor=" + this.hVL);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, FloatBuffer floatBuffer0, boolean z, FloatBuffer floatBuffer1) {

        class com.laszlosystems.libresample4j.Resampler.1 implements SampleBuffers {
            final FloatBuffer hVU;
            final FloatBuffer hVV;
            final Resampler hVW;

            com.laszlosystems.libresample4j.Resampler.1(FloatBuffer floatBuffer0, FloatBuffer floatBuffer1) {
                Resampler.this = resampler0;
                this.hVU = floatBuffer0;
                this.hVV = floatBuffer1;
                super();
            }

            @Override  // com.laszlosystems.libresample4j.SampleBuffers
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v, int v1) {
            }

            @Override  // com.laszlosystems.libresample4j.SampleBuffers
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v, int v1) {
            }

            @Override  // com.laszlosystems.libresample4j.SampleBuffers
            public int cnI() {
            }

            @Override  // com.laszlosystems.libresample4j.SampleBuffers
            public int cnJ() {
            }
        }

    }

    public int cnH() {
    }
}

