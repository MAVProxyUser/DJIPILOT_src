package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraControlUpgrade extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlCmd extends Enum {
        private static final ControlCmd[] $VALUES;
        public static final enum ControlCmd Cancel;
        public static final enum ControlCmd OTHER;
        public static final enum ControlCmd Pause;
        public static final enum ControlCmd Restart;
        public static final enum ControlCmd Start;
        public static final enum ControlCmd Stop;
        public static final enum ControlCmd StopPush;
        private int data;

        static {
            ControlCmd.Cancel = new ControlCmd("Cancel", 0, 0);
            ControlCmd.Start = new ControlCmd("Start", 1, 1);
            ControlCmd.Pause = new ControlCmd("Pause", 2, 2);
            ControlCmd.Stop = new ControlCmd("Stop", 3, 3);
            ControlCmd.StopPush = new ControlCmd("StopPush", 4, 4);
            ControlCmd.Restart = new ControlCmd("Restart", 5, 5);
            ControlCmd.OTHER = new ControlCmd("OTHER", 6, 7);
            ControlCmd.$VALUES = new ControlCmd[]{ControlCmd.Cancel, ControlCmd.Start, ControlCmd.Pause, ControlCmd.Stop, ControlCmd.StopPush, ControlCmd.Restart, ControlCmd.OTHER};
        }

        private ControlCmd(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static ControlCmd find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ControlCmd valueOf(String s) {
        }

        public static ControlCmd[] values() {
        }
    }

    private ControlCmd controlCmd;
    private static DataCameraControlUpgrade instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraControlUpgrade getInstance() {
    }

    public DataCameraControlUpgrade setControlCmd(ControlCmd dataCameraControlUpgrade$ControlCmd0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

