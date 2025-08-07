package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOnboardGetPushMixInfo extends DataBase {
    private static DataOnboardGetPushMixInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFpvPercent() {
    }

    public static DataOnboardGetPushMixInfo getInstance() {
    }

    public int getMainCameraPercent() {
    }

    public int getMainCameraPercentRelativeToWholeCameraBandwidth() {
    }

    public int getMappedGimbal() {
        return (((int)(((Integer)this.get(4, 1, Integer.class)))) & 1) == 0 ? 0 : 1;
    }

    public int getSecondaryCameraPercent() {
    }

    public boolean isSimultaneousControlGimbal() {
    }
}

