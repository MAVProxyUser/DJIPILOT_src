package com.dji.industry.pilot.flightbase.avoidance;

import android.content.Context;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.flightassistant.PerceptionInformation;
import dji.keysdk.DJIKey;
import dji.log.DJILog;

public class OmniPerceptionRadarSoundAlert extends RadarSoundAlert implements KeyView {
    private static final String TAG;
    public static final float drR;
    public static final float drS;
    public static final float drT;
    private final DJIKey drU;
    private volatile boolean drV;
    private int[] drW;
    private int drX;
    private int drY;
    private boolean drZ;
    private final KeyPresenter drg;
    private final DJIKey drh;
    private boolean dsA;
    private boolean dsB;
    private float dsC;
    private float dsD;
    private float dsE;
    private float dsF;
    private float dsG;
    private float dsH;
    private int[] dsb;
    private int dsc;
    private boolean dsd;
    private boolean dse;
    private final DJIKey dsf;
    private final DJIKey dsg;
    private final DJIKey dsh;
    private final DJIKey dsi;
    private final DJIKey dsj;
    private final DJIKey dsl;
    private final DJIKey dsm;
    private final DJIKey dsn;
    private final DJIKey dso;
    private final DJIKey dsp;
    private final DJIKey dsq;
    private final DJIKey dsr;
    private final DJIKey dst;
    private final DJIKey dsu;
    private final DJIKey dsv;
    private final DJIKey dsw;
    private final DJIKey dsx;
    private boolean dsy;
    private boolean dsz;

    @Override  // com.dji.industry.pilot.flightbase.avoidance.RadarSoundAlert
    public void Ss(Context context0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.avoidance.RadarSoundAlert
    protected int asb() {
    }

    private int asc() {
        int v = 0;
        if(this.dsy) {
            int[] arr_v = this.drW;
            if(arr_v != null) {
                int v2 = 0x7FFFFFFF;
                for(int v1 = 0; v1 < arr_v.length; ++v1) {
                    int v3 = arr_v[v1];
                    if(v3 > 0 && v3 < v2) {
                        v2 = v3;
                    }
                }
                if(v2 < 0x7FFFFFFF) {
                    v = Math.max(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2 / 1000, this.dsF, this.dsC), 0);
                    DJILog.logWriteD("OmniPerceptionRadarSoundAlert", "getPerceptionLevel: horizontal distance = " + v2 + ", alarm = " + this.dsF + ", level = " + v, "OmniPerceptionRadarSoundAlert");
                }
            }
        }
        if(this.dsz) {
            int v4 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.drX / 1000, this.dsG, this.dsD);
            DJILog.logWriteD("OmniPerceptionRadarSoundAlert", "getPerceptionLevel: upward distance = " + this.drX / 1000 + ", alarm = " + this.dsG + ", level = " + v4, "OmniPerceptionRadarSoundAlert");
            v = Math.max(v4, v);
        }
        if(this.dsA) {
            int v5 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.drY / 1000, this.dsH, this.dsE);
            DJILog.logWriteD("OmniPerceptionRadarSoundAlert", "getPerceptionLevel: downward distance = " + this.drY / 1000 + ", alarm = " + this.dsH + ", level = " + v5, "OmniPerceptionRadarSoundAlert");
            return Math.max(v5, v);
        }
        return v;
    }

    private int asd() {
    }

    @Override  // com.dji.industry.pilot.flightbase.avoidance.RadarSoundAlert
    public boolean isEnabled() {
    }

    private void mK(int v) {
        if((this.dsB) && v != 0) {
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsx, new Object[0]).subscribe();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.avoidance.RadarSoundAlert
    public void stop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.drU)) {
            this.drV = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dsj)) {
            this.drW = (int[])object0;
            return;
        }
        if(dJIKey0.equals(this.dsl)) {
            this.drX = (int)(((Integer)object0));
            return;
        }
        if(dJIKey0.equals(this.dsm)) {
            this.drY = (int)(((Integer)object0));
            return;
        }
        if(dJIKey0.equals(this.dsn)) {
            this.dsy = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dso)) {
            this.dsz = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dsp)) {
            this.dsA = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dsq)) {
            this.dsC = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dsr)) {
            this.dsD = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dst)) {
            this.dsE = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dsu)) {
            this.dsF = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dsv)) {
            this.dsG = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dsw)) {
            this.dsH = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.drh)) {
            this.dsB = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dsi)) {
            this.drZ = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dsh)) {
            this.dsb = ((PerceptionInformation)object0).getDistances();
            this.dsc = ((PerceptionInformation)object0).getUpwardObstacleDistance();
            return;
        }
        if(dJIKey0.equals(this.dsg)) {
            this.dsd = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dsf)) {
            this.dse = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

