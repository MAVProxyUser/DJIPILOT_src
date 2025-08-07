package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;
import dji.midware.liveview.CameraShutterSpeed;
import dji.midware.liveview.NDVIInformation;
import dji.midware.liveview.NDVISensorGain;

public class DataCameraNDVIInformation extends DJICameraDataBase {
    static class Holder {
        public static final DataCameraNDVIInformation kjq;

        static {
        }
    }

    private NDVISensorGain Jo(int v) {
        int v1 = (int)(((Integer)this.get(v, 1, Integer.class)));
        return new NDVISensorGain(v1 & 15, (v1 & 0xF0) >> 4);
    }

    private CameraShutterSpeed Jp(int v) {
    }

    private boolean Jq(int v) {
        return (((int)(((Integer)this.get(v, 1, Integer.class)))) & 1) == 1;
    }

    private boolean Jr(int v) {
    }

    private int Js(int v) {
    }

    private int Jt(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dqA() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public CameraShutterSpeed dqB() {
    }

    public NDVIInformation[] dqC() {
    }

    public int dqz() {
    }

    public int getExposureCompensation() {
    }

    public static DataCameraNDVIInformation getInstance() {
        return Holder.kjq;
    }

    public int getMeteringMode() {
    }
}

