package dji.midware.data.model.P3;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataUpgradeSelfResponse extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlCmd extends Enum {
        public static final enum ControlCmd DO;
        public static final enum ControlCmd OTHER;
        public static final enum ControlCmd UNDO;
        private int data;
        private static final ControlCmd[] kFY;

        static {
        }

        private ControlCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ControlCmd find(int v) {
        }

        public int value() {
        }

        public static ControlCmd valueOf(String s) {
        }

        public static ControlCmd[] values() {
        }
    }

    private int bVJ;
    private ControlCmd kFX;
    private int mDeviceId;
    private DeviceType mDeviceType;
    private int mSeq;

    public DataUpgradeSelfResponse PW(int v) {
    }

    public DataUpgradeSelfResponse PX(int v) {
        this.mSeq = v;
        return this;
    }

    public DataUpgradeSelfResponse PY(int v) {
    }

    public DataUpgradeSelfResponse Wwwwwwwwww(DeviceType deviceType0) {
    }

    public DataUpgradeSelfResponse Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlCmd dataUpgradeSelfResponse$ControlCmd0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        this._sendData[0] = (byte)Ccode.OK.value();
        this._sendData[1] = (byte)this.kFX.value();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

