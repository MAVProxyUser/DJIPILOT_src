package dji.midware.data.model.P3;

import android.util.SparseArray;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.base.DJICameraDataBase;
import dji.midware.util.BytesUtil;

public class DataCameraGetPushUpgradeStatus extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FirmwareType extends Enum {
        private static final FirmwareType[] $VALUES;
        public static final enum FirmwareType App;
        public static final enum FirmwareType Loader;
        public static final enum FirmwareType OTHER;
        public static final enum FirmwareType Sys;
        private int data;

        static {
        }

        private FirmwareType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FirmwareType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FirmwareType valueOf(String s) {
        }

        public static FirmwareType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FirmwareUpgradeStatus extends Enum {
        private static final FirmwareUpgradeStatus[] $VALUES;
        public static final enum FirmwareUpgradeStatus CanotCheck;
        public static final enum FirmwareUpgradeStatus Error;
        public static final enum FirmwareUpgradeStatus OTHER;
        public static final enum FirmwareUpgradeStatus Progressing;
        public static final enum FirmwareUpgradeStatus Success;
        public static final enum FirmwareUpgradeStatus Waiting;
        private int data;

        static {
        }

        private FirmwareUpgradeStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FirmwareUpgradeStatus find(int v) {
        }

        public int value() {
        }

        public static FirmwareUpgradeStatus valueOf(String s) {
        }

        public static FirmwareUpgradeStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeEndCause extends Enum {
        private static final UpgradeEndCause[] $VALUES;
        public static final enum UpgradeEndCause Failed;
        public static final enum UpgradeEndCause FirmwareError;
        public static final enum UpgradeEndCause MotorUp;
        public static final enum UpgradeEndCause OTHER;
        public static final enum UpgradeEndCause Success;
        public static final enum UpgradeEndCause TimeoutCancel;
        public static final enum UpgradeEndCause UserCancel;
        public static final enum UpgradeEndCause VersionSame;
        private int data;

        static {
            UpgradeEndCause.Success = new UpgradeEndCause("Success", 0, 1);
            UpgradeEndCause.Failed = new UpgradeEndCause("Failed", 1, 2);
            UpgradeEndCause.FirmwareError = new UpgradeEndCause("FirmwareError", 2, 3);
            UpgradeEndCause.VersionSame = new UpgradeEndCause("VersionSame", 3, 4);
            UpgradeEndCause.UserCancel = new UpgradeEndCause("UserCancel", 4, 5);
            UpgradeEndCause.TimeoutCancel = new UpgradeEndCause("TimeoutCancel", 5, 6);
            UpgradeEndCause.MotorUp = new UpgradeEndCause("MotorUp", 6, 7);
            UpgradeEndCause.OTHER = new UpgradeEndCause("OTHER", 7, 100);
            UpgradeEndCause.$VALUES = new UpgradeEndCause[]{UpgradeEndCause.Success, UpgradeEndCause.Failed, UpgradeEndCause.FirmwareError, UpgradeEndCause.VersionSame, UpgradeEndCause.UserCancel, UpgradeEndCause.TimeoutCancel, UpgradeEndCause.MotorUp, UpgradeEndCause.OTHER};
        }

        private UpgradeEndCause(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static UpgradeEndCause find(int v) {
        }

        public int value() {
        }

        public static UpgradeEndCause valueOf(String s) {
        }

        public static UpgradeEndCause[] values() {
            return (UpgradeEndCause[])UpgradeEndCause.$VALUES.clone();
        }
    }

    public static class UpgradeStatusModel {
        public int degree;
        public DeviceType deviceType;
        public FirmwareUpgradeStatus status;
        public FirmwareType type;
        public String version;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeStep extends Enum {
        private static final UpgradeStep[] $VALUES;
        public static final enum UpgradeStep Ack;
        public static final enum UpgradeStep Check;
        public static final enum UpgradeStep End;
        public static final enum UpgradeStep OTHER;
        public static final enum UpgradeStep Progress;
        private int data;

        static {
        }

        private UpgradeStep(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static UpgradeStep find(int v) {
        }

        public int value() {
        }

        public static UpgradeStep valueOf(String s) {
        }

        public static UpgradeStep[] values() {
            return (UpgradeStep[])UpgradeStep.$VALUES.clone();
        }
    }

    private static DataCameraGetPushUpgradeStatus instance;
    private SparseArray list;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCountdown() {
    }

    public UpgradeEndCause getEndCause() {
    }

    public int getFirmwareCount() {
    }

    public static DataCameraGetPushUpgradeStatus getInstance() {
    }

    public SparseArray getList() {
        if(this._recData == null) {
            return this.list;
        }
        int v = (this._recData.length - 3) / 8;
        for(int v1 = 0; v1 < v; ++v1) {
            UpgradeStatusModel dataCameraGetPushUpgradeStatus$UpgradeStatusModel0 = new UpgradeStatusModel();
            dataCameraGetPushUpgradeStatus$UpgradeStatusModel0.deviceType = DeviceType.find(((Integer)this.get(v1 * 8 + 3, 1, Integer.class)).intValue());
            dataCameraGetPushUpgradeStatus$UpgradeStatusModel0.type = FirmwareType.find(((Integer)this.get(v1 * 8 + 4, 1, Integer.class)).intValue());
            dataCameraGetPushUpgradeStatus$UpgradeStatusModel0.version = "v " + BytesUtil.Wwwwww(this._recData[v1 * 8 + 5]) + "." + BytesUtil.Wwwwww(this._recData[v1 * 8 + 6]) + "." + BytesUtil.Wwwwww(this._recData[v1 * 8 + 7]) + "." + BytesUtil.Wwwwww(this._recData[v1 * 8 + 8]);
            dataCameraGetPushUpgradeStatus$UpgradeStatusModel0.status = FirmwareUpgradeStatus.find(((Integer)this.get(v1 * 8 + 9, 1, Integer.class)).intValue());
            dataCameraGetPushUpgradeStatus$UpgradeStatusModel0.degree = (int)(((Integer)this.get(v1 * 8 + 10, 1, Integer.class)));
            this.list.append(v1, dataCameraGetPushUpgradeStatus$UpgradeStatusModel0);
        }
        return this.list;
    }

    public int getProgress() {
    }

    public int getRound() {
    }

    public UpgradeStep getStep() {
        return UpgradeStep.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }
}

