package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;
import dji.midware.util.BytesUtil;

public class DataCameraGetPushRawParams extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DiskStatus extends Enum {
        private static final DiskStatus[] $VALUES;
        public static final enum DiskStatus ChangingMode;
        public static final enum DiskStatus DEVICE_ERROR;
        public static final enum DiskStatus FAST_FORMATING;
        public static final enum DiskStatus FULL;
        public static final enum DiskStatus FormatNotSupport;
        public static final enum DiskStatus INITIALIZING;
        public static final enum DiskStatus NA;
        public static final enum DiskStatus NOTCONNECTED;
        public static final enum DiskStatus NeedFormat;
        public static final enum DiskStatus NotInitialized;
        public static final enum DiskStatus OTHER;
        public static final enum DiskStatus PoorConnection;
        public static final enum DiskStatus SLOW_FORMATING;
        public static final enum DiskStatus STORING;
        public static final enum DiskStatus VERIFY_ERROR;
        public static final enum DiskStatus WAITING;
        private int data;

        static {
        }

        private DiskStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DiskStatus find(int v) {
        }

        public int value() {
        }

        public static DiskStatus valueOf(String s) {
        }

        public static DiskStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LicenseStatus extends Enum {
        private static final LicenseStatus[] $VALUES;
        public static final enum LicenseStatus ERROR;
        public static final enum LicenseStatus INITIALIZED;
        public static final enum LicenseStatus UNINITIALIZED;
        public static final enum LicenseStatus UNKNOWN;
        int mCmd;

        static {
        }

        private LicenseStatus(String s, int v, int v1) {
            super(s, v);
            this.mCmd = v1;
        }

        public boolean _equals(int v) {
        }

        public static LicenseStatus find(int v) {
        }

        public int value() {
        }

        public static LicenseStatus valueOf(String s) {
        }

        public static LicenseStatus[] values() {
            return (LicenseStatus[])LicenseStatus.$VALUES.clone();
        }
    }

    public static class PurchasedResolution {
        public boolean is3840x2160JpegLosslessSupported;
        public boolean is3840x2160PRORES422HQSupported;
        public boolean is3840x2160PRORES444XQSupported;
        public boolean is4096x2160JpegLosslessSupported;
        public boolean is5280x2160JpegLosslessSupported;
        public boolean is5280x2160PRORES422HQSupported;
        public boolean isMaxResolutionJpegLosslessSupported;
        public boolean isX5SSupportCDNG;
        public boolean isX5SSupportDRAW;
        public boolean isX5SSupportPRORES;
        public boolean isX7SupportCDNG;
        public boolean isX7SupportDRAW;
        public boolean isX7SupportPRORES;
        public boolean isX9SupportCDNG;
        public boolean isX9SupportDRAW;
        public boolean isX9SupportPRORES;
        public boolean sMaxResolutionRawCaptureSupported;
        private int value;

        public PurchasedResolution(int v) {
            this.value = 0;
            this.value = v;
            this.setBooleanData();
        }

        private void setBooleanData() {
            boolean z = true;
            this.is3840x2160JpegLosslessSupported = (this.value & 1) != 0;
            this.is4096x2160JpegLosslessSupported = (this.value & 2) != 0;
            this.is5280x2160JpegLosslessSupported = (this.value & 4) != 0;
            this.isMaxResolutionJpegLosslessSupported = (this.value & 8) != 0;
            this.is3840x2160PRORES422HQSupported = (this.value & 16) != 0;
            this.is5280x2160PRORES422HQSupported = (this.value & 0x20) != 0;
            this.is3840x2160PRORES444XQSupported = (this.value & 0x40) != 0;
            this.sMaxResolutionRawCaptureSupported = (this.value & 0x80) != 0;
            this.isX7SupportCDNG = (this.value & 0x800) != 0;
            this.isX7SupportDRAW = (this.value & 0x1000) != 0;
            this.isX7SupportPRORES = (this.value & 0x2000) != 0;
            this.isX9SupportCDNG = (this.value & 0x4000) != 0;
            this.isX9SupportDRAW = (this.value & 0x8000) != 0;
            this.isX9SupportPRORES = (this.value & 0x10000) != 0;
            this.isX5SSupportCDNG = (this.value & 0x20000) != 0;
            this.isX5SSupportDRAW = (this.value & 0x40000) != 0;
            if((this.value & 0x80000) == 0) {
                z = false;
            }
            this.isX5SSupportPRORES = z;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RawMode extends Enum {
        private static final RawMode[] $VALUES;
        public static final enum RawMode DRaw;
        public static final enum RawMode JPEGLossLess;
        public static final enum RawMode LIVEVIEW;
        public static final enum RawMode ProresHQ422;
        public static final enum RawMode ProresHQ444;
        public static final enum RawMode ProresRawHQ;
        public static final enum RawMode ProrseOFF;
        public static final enum RawMode ProrseRaw;
        public static final enum RawMode Unknow;
        private int data;

        static {
        }

        private RawMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static RawMode find(int v) {
        }

        public int value() {
        }

        public static RawMode valueOf(String s) {
            return (RawMode)Enum.valueOf(RawMode.class, s);
        }

        public static RawMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UserTips extends Enum {
        private static final UserTips[] $VALUES;
        public static final enum UserTips OTHER;
        public static final enum UserTips StartFailed;
        public static final enum UserTips StopRecord_Full;
        public static final enum UserTips StopRecord_LoseFrame;
        public static final enum UserTips StopRecord_Unknown;
        int mCmd;

        static {
        }

        private UserTips(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static UserTips find(int v) {
        }

        public int value() {
        }

        public static UserTips valueOf(String s) {
        }

        public static UserTips[] values() {
        }
    }

    private static DataCameraGetPushRawParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAHCIStatus() {
    }

    public long getAvailableCapacity() {
    }

    public int getClipId() {
    }

    public String getClipIdStr() {
    }

    public String getClipName() {
        return Character.toString(this.getEquipLabel()) + this.getRealNameStr() + "_" + this.getClipIdStr() + ".clip";
    }

    public int getCurrentRawBurstCount() {
        return (int)(((Integer)this.get(10, 4, Integer.class)));
    }

    public int getDiskAvailableTime() {
    }

    public int getDiskCapacity() {
    }

    public int getDiskConnectedValue() {
    }

    public DiskStatus getDiskStatus() {
    }

    public DiskStatus getDiskStatus(int v) {
    }

    public int getDiskStatusValue() {
    }

    public String getEquipInfoBytes() {
        return BytesUtil.Kkkkkkkkkkkkkkkkkkkk(BytesUtil.getBytes(((Integer)this.get(18, 4, Integer.class)).intValue()));
    }

    public char getEquipLabel() {
    }

    public int getFps() {
        return this.getFps(-1);
    }

    public int getFps(int v) {
    }

    public static DataCameraGetPushRawParams getInstance() {
        DataCameraGetPushRawParams dataCameraGetPushRawParams0;
        Class class0 = DataCameraGetPushRawParams.class;
        synchronized(class0) {
            if(DataCameraGetPushRawParams.instance == null) {
                DataCameraGetPushRawParams.instance = new DataCameraGetPushRawParams();
            }
            dataCameraGetPushRawParams0 = DataCameraGetPushRawParams.instance;
        }
        return dataCameraGetPushRawParams0;
    }

    public LicenseStatus getLicenseStatus() {
    }

    public LicenseStatus getLicenseStatus(int v) {
    }

    public int getLooks() {
    }

    public PurchasedResolution getPurchasedResolution() {
    }

    public RawMode getRawMode() {
    }

    public RawMode getRawMode(int v) {
    }

    public int getRawProtocolVersion() {
    }

    public int getRawProtocolVersion(int v) {
        return (int)(((Integer)this.get(22, 1, Integer.class, v)));
    }

    public int getRealName() {
    }

    public String getRealNameStr() {
    }

    public int getResolution() {
    }

    public int getResolution(int v) {
    }

    public int getSSDDigitalFilter() {
    }

    public int getSsdAccumulativeData() {
    }

    public int getSsdTotalCapacity() {
    }

    public UserTips getUserTips() {
    }

    public boolean isDiskConnected() {
    }

    public boolean isVideoSyncEnable() {
    }
}

