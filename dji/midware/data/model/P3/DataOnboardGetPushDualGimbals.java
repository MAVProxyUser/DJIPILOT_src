package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOnboardGetPushDualGimbals extends DataBase {
    static class Holder {
        private static DataOnboardGetPushDualGimbals INSTANCE;

        static {
        }

        static DataOnboardGetPushDualGimbals access$000() {
            return Holder.INSTANCE;
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOnboardGetPushDualGimbals getInstance() {
    }

    public int getMainCameraType() {
    }

    public int getMainGimbalType() {
    }

    public int getSecondCameraType() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public int getSecondGimbalType() {
    }

    public boolean isBothControlGimbal(int v) {
    }

    public boolean isGimbalBehaviorBoth() {
    }

    public boolean isGimbalLocateError() {
    }

    public boolean isMainGimbalConnect() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) == 1;
    }

    public boolean isSecondGimbalConnect() {
    }
}

