package dji.midware.data.model.P3;

import android.text.TextUtils;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetSNOfMavicRC extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type BOARD_NUMBER;
        public static final enum Type CHIP_ID;
        public static final enum Type PRODUCT_ID;
        public static final enum Type SERIAL_NUMBER;
        public static final enum Type UNKNOWN;
        private final int mValue;

        static {
        }

        private Type(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        static int access$000(Type dataCommonGetSNOfMavicRC$Type0) {
        }

        public static Type find(int v) {
        }

        public int value() {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private Type commandType;
    private DeviceType deviceType;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDataLen() {
    }

    public String getSN() {
        String s = this.getUTF8(2, this.getDataLen());
        return TextUtils.isEmpty(s) ? null : s;
    }

    public DataCommonGetSNOfMavicRC setCommandType(Type dataCommonGetSNOfMavicRC$Type0) {
    }

    public DataCommonGetSNOfMavicRC setDeviceType(DeviceType deviceType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

