package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetStateInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FirmErrorType extends Enum {
        private static final FirmErrorType[] $VALUES;
        public static final enum FirmErrorType NO;
        public static final enum FirmErrorType Nomatch;
        public static final enum FirmErrorType OTHER;
        public static final enum FirmErrorType UpgradeError;
        private int data;

        static {
        }

        private FirmErrorType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FirmErrorType find(int v) {
        }

        public int value() {
        }

        public static FirmErrorType valueOf(String s) {
            return (FirmErrorType)Enum.valueOf(FirmErrorType.class, s);
        }

        public static FirmErrorType[] values() {
            return (FirmErrorType[])FirmErrorType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhotoState extends Enum {
        private static final PhotoState[] $VALUES;
        public static final enum PhotoState FullView;
        public static final enum PhotoState Hdr;
        public static final enum PhotoState HyperLapse;
        public static final enum PhotoState Multiple;
        public static final enum PhotoState NO;
        public static final enum PhotoState OTHER;
        public static final enum PhotoState RawBurst;
        public static final enum PhotoState Single;
        private int data;

        static {
        }

        private PhotoState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static PhotoState find(int v) {
            PhotoState dataCameraGetStateInfo$PhotoState0 = PhotoState.OTHER;
            for(int v1 = 0; v1 < PhotoState.values().length; ++v1) {
                if(PhotoState.values()[v1]._equals(v)) {
                    return PhotoState.values()[v1];
                }
            }
            return dataCameraGetStateInfo$PhotoState0;
        }

        public int value() {
        }

        public static PhotoState valueOf(String s) {
        }

        public static PhotoState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SDCardState extends Enum {
        private static final SDCardState[] $VALUES;
        public static final enum SDCardState BecomeSlow;
        public static final enum SDCardState Busy;
        public static final enum SDCardState Formating;
        public static final enum SDCardState Full;
        public static final enum SDCardState Illegal;
        public static final enum SDCardState IndexMax;
        public static final enum SDCardState Initialzing;
        public static final enum SDCardState Invalid;
        public static final enum SDCardState None;
        public static final enum SDCardState Normal;
        public static final enum SDCardState OTHER;
        public static final enum SDCardState Slow;
        public static final enum SDCardState ToFormat;
        public static final enum SDCardState TryToRecoverFile;
        public static final enum SDCardState USBConnected;
        public static final enum SDCardState Unformat;
        public static final enum SDCardState Unknow;
        public static final enum SDCardState WriteProtection;
        private int data;

        static {
        }

        private SDCardState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static SDCardState find(int v) {
        }

        public int value() {
        }

        public static SDCardState valueOf(String s) {
            return (SDCardState)Enum.valueOf(SDCardState.class, s);
        }

        public static SDCardState[] values() {
        }
    }

    private static DataCameraGetStateInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getConnectState() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 1) == 1;
    }

    public FirmErrorType getFirmUpgradeErrorState() {
    }

    public boolean getFirmUpgradeState() {
    }

    public boolean getHotState() {
    }

    public static DataCameraGetStateInfo getInstance() {
    }

    public MODE getMode() {
        return MODE.find(((Integer)this.get(4, 1, Integer.class)).intValue());
    }

    public PhotoState getPhotoState() {
    }

    public boolean getRecordState() {
    }

    public boolean getSDCardInsertState() {
    }

    public SDCardState getSDCardState() {
    }

    public boolean getSensorState() {
    }

    public boolean getTimeSyncState() {
    }

    public boolean getUsbState() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 2) == 1;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

