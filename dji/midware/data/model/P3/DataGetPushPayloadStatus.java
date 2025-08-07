package dji.midware.data.model.P3;

import android.util.SparseArray;
import dji.log.DJILog;
import dji.midware.data.manager.P3.DataBase;

public class DataGetPushPayloadStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InnerDeviceType extends Enum {
        private static final InnerDeviceType[] $VALUES;
        public static final enum InnerDeviceType GD620;
        public static final enum InnerDeviceType SkyPort1;
        public static final enum InnerDeviceType SkyPort2;
        public static final enum InnerDeviceType Unknown;
        private int data;

        static {
            InnerDeviceType.SkyPort1 = new InnerDeviceType("SkyPort1", 0, 0);
            InnerDeviceType.SkyPort2 = new InnerDeviceType("SkyPort2", 1, 1);
            InnerDeviceType.GD620 = new InnerDeviceType("GD620", 2, 2);
            InnerDeviceType.Unknown = new InnerDeviceType("Unknown", 3, 0xFF);
            InnerDeviceType.$VALUES = new InnerDeviceType[]{InnerDeviceType.SkyPort1, InnerDeviceType.SkyPort2, InnerDeviceType.GD620, InnerDeviceType.Unknown};
        }

        private InnerDeviceType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static InnerDeviceType find(int v) {
        }

        public int value() {
        }

        public static InnerDeviceType valueOf(String s) {
        }

        public static InnerDeviceType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InnerPayloadModel extends Enum {
        private static final InnerPayloadModel[] $VALUES;
        public static final enum InnerPayloadModel Debug;
        public static final enum InnerPayloadModel Release;
        public static final enum InnerPayloadModel Unknown;
        private int data;

        static {
        }

        private InnerPayloadModel(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static InnerPayloadModel find(int v) {
        }

        public int value() {
        }

        public static InnerPayloadModel valueOf(String s) {
        }

        public static InnerPayloadModel[] values() {
        }
    }

    private static final String TAG;
    private static DataGetPushPayloadStatus instance;

    static {
    }

    protected DataGetPushPayloadStatus() {
        this.recDatas = new SparseArray();
        this.isPushLosedList = new SparseArray();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
        super.clear();
        DJILog.d("DataGetPushPayloadStatus", "clear data in DataGetPushPayloadStatus : recDatas" + this.recDatas, new Object[0]);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getConnectionStatus() {
    }

    public static DataGetPushPayloadStatus getInstance() {
    }

    public InnerDeviceType getPayloadDeviceType(int v) {
    }

    public InnerPayloadModel getPayloadModel(int v) {
    }

    public String getPayloadName(int v) {
    }

    public boolean hasPrimaryRecData() {
        return this.hasRecData(0);
    }

    public boolean hasRecData(int v) {
        return this.recDatas != null && this.recDatas.get(v) != null;
    }

    public boolean hasSecondaryRecData() {
        return this.hasRecData(2);
    }

    public boolean hasTertiaryRecData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    public boolean isConnectValid(int v) {
    }

    public boolean isConnected() {
        return this.isConnected(-1);
    }

    public boolean isConnected(int v) {
    }

    public boolean isPSDKLimited(int v) {
        return ((int)(((Integer)this.get(33, 1, Integer.class, v)))) == 0;
    }

    public boolean isPayloadSDKReady(int v) {
    }

    public boolean isSupportUpgradeCenter(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void notifyPushLoseIndexChanged(boolean z) {
    }
}

