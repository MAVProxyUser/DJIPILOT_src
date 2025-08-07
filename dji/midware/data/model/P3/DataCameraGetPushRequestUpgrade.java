package dji.midware.data.model.P3;

import android.util.SparseArray;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;

public class DataCameraGetPushRequestUpgrade extends DataBase {
    public static class UpgradeRequestModel {
        public DeviceType deviceType;
        public long size;
        public FirmwareType type;
        public String version;

    }

    private static DataCameraGetPushRequestUpgrade instance;
    private SparseArray list;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushRequestUpgrade getInstance() {
    }

    public SparseArray getList() {
    }
}

