package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.interfaces.DJIDataCallBack;

public class DataCameraInfoNotify extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ShootAction extends Enum {
        public static final enum ShootAction NORMAL;
        public static final enum ShootAction RECORD;
        public static final enum ShootAction TAKE_PHOTO_BURST;
        public static final enum ShootAction TAKE_PHOTO_LONG_EXPOSURE;
        public static final enum ShootAction TAKE_PHOTO_SINGLE;
        public int cmd;
        private static final ShootAction[] kjp;

        static {
        }

        private ShootAction(String s, int v, int v1) {
            super(s, v);
            this.cmd = v1;
        }

        public static ShootAction valueOf(String s) {
        }

        public static ShootAction[] values() {
        }
    }

    private static final String TAG;
    private static DataCameraInfoNotify kjl;
    private int kjm;
    private int kjn;
    private ShootAction kjo;
    private DeviceType mDeviceType;

    static {
    }

    public DataCameraInfoNotify Jm(int v) {
        this.kjm = v;
        return this;
    }

    public DataCameraInfoNotify Jn(int v) {
    }

    public RecvPack Nh() {
    }

    public DataCameraInfoNotify Wwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public DataCameraInfoNotify Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootAction dataCameraInfoNotify$ShootAction0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraInfoNotify getInstance() {
    }

    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

