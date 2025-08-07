package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;
import java.util.ArrayList;

public class DataCameraGetPushTimelapseParms extends DJICameraDataBase {
    public class TimelapsePushPointInfo {
        public int duration;
        public int interval;
        public int pitch;
        public int roll;
        public int yaw;

        public TimelapsePushPointInfo(DataCameraGetPushTimelapseParms dataCameraGetPushTimelapseParms0) {
        }
    }

    private static DataCameraGetPushTimelapseParms instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getControlMode() {
    }

    public int getDuration(int v) {
    }

    public ArrayList getGimbalInfoPoints() {
    }

    public int getGimbalPointCount() {
    }

    public static DataCameraGetPushTimelapseParms getInstance() {
    }

    public int getInterval(int v) {
    }

    public int getPitch(int v) {
    }

    public int getRoll(int v) {
    }

    public int getTotalDuration() {
    }

    public int getYaw(int v) {
    }
}

