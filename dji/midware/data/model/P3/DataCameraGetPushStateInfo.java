package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.base.DJICameraDataBase;
import dji.midware.data.packages.P3.Pack;

public class DataCameraGetPushStateInfo extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraProtocolType extends Enum {
        private static final CameraProtocolType[] $VALUES;
        public static final enum CameraProtocolType APP2_LIB;
        public static final enum CameraProtocolType Default;
        public static final enum CameraProtocolType FC330XTureColor;
        public static final enum CameraProtocolType FC350Support1080_120;
        public static final enum CameraProtocolType FC350SupportDigiZoomAndOSMONO368;
        public static final enum CameraProtocolType P3SSupport2_7k;
        private int data;

        static {
        }

        private CameraProtocolType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CameraProtocolType find(int v) {
        }

        public int value() {
        }

        public static CameraProtocolType valueOf(String s) {
        }

        public static CameraProtocolType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraType extends Enum {
        private static final CameraType[] $VALUES;
        public static final enum CameraType DJICameraFPV;
        public static final enum CameraType DJICameraTypeCV600;
        public static final enum CameraType DJICameraTypeFC1102;
        public static final enum CameraType DJICameraTypeFC1705;
        public static final enum CameraType DJICameraTypeFC220;
        public static final enum CameraType DJICameraTypeFC220S;
        public static final enum CameraType DJICameraTypeFC230;
        public static final enum CameraType DJICameraTypeFC240;
        public static final enum CameraType DJICameraTypeFC2403;
        public static final enum CameraType DJICameraTypeFC240_1;
        public static final enum CameraType DJICameraTypeFC245_IMX477;
        public static final enum CameraType DJICameraTypeFC260;
        public static final enum CameraType DJICameraTypeFC300S;
        public static final enum CameraType DJICameraTypeFC300X;
        public static final enum CameraType DJICameraTypeFC300XW;
        public static final enum CameraType DJICameraTypeFC330X;
        public static final enum CameraType DJICameraTypeFC336;
        public static final enum CameraType DJICameraTypeFC350;
        public static final enum CameraType DJICameraTypeFC550;
        public static final enum CameraType DJICameraTypeFC550Raw;
        public static final enum CameraType DJICameraTypeFC6310;
        public static final enum CameraType DJICameraTypeFC6310A;
        public static final enum CameraType DJICameraTypeFC6310S;
        public static final enum CameraType DJICameraTypeFC6510;
        public static final enum CameraType DJICameraTypeFC6520;
        public static final enum CameraType DJICameraTypeFC6532;
        public static final enum CameraType DJICameraTypeFC6540;
        public static final enum CameraType DJICameraTypeFC65XXUnknown;
        public static final enum CameraType DJICameraTypeGD600;
        public static final enum CameraType DJICameraTypeGD610DualLight;
        public static final enum CameraType DJICameraTypeGD610TripleLight;
        public static final enum CameraType DJICameraTypeHG330;
        public static final enum CameraType DJICameraTypeHasselH6D100C;
        public static final enum CameraType DJICameraTypeHasselH6D50C;
        public static final enum CameraType DJICameraTypeP3SE;
        public static final enum CameraType DJICameraTypeTP1810;
        public static final enum CameraType DJICameraTypeTau336;
        public static final enum CameraType DJICameraTypeTau640;
        public static final enum CameraType DJICameraTypeWM247;
        public static final enum CameraType DJIPayloadCamera;
        public static final enum CameraType OTHER;
        private final int data;
        private static volatile CameraType[] sValues;

        static {
            CameraType.DJICameraTypeFC350 = new CameraType("DJICameraTypeFC350", 0, 0);
            CameraType.DJICameraTypeFC550 = new CameraType("DJICameraTypeFC550", 1, 1);
            CameraType.DJICameraTypeFC260 = new CameraType("DJICameraTypeFC260", 2, 2);
            CameraType.DJICameraTypeFC300S = new CameraType("DJICameraTypeFC300S", 3, 3);
            CameraType.DJICameraTypeFC300X = new CameraType("DJICameraTypeFC300X", 4, 4);
            CameraType.DJICameraTypeFC550Raw = new CameraType("DJICameraTypeFC550Raw", 5, 5);
            CameraType.DJICameraTypeFC330X = new CameraType("DJICameraTypeFC330X", 6, 6);
            CameraType.DJICameraTypeTau640 = new CameraType("DJICameraTypeTau640", 7, 7);
            CameraType.DJICameraTypeTau336 = new CameraType("DJICameraTypeTau336", 8, 8);
            CameraType.DJICameraTypeFC220 = new CameraType("DJICameraTypeFC220", 9, 9);
            CameraType.DJICameraTypeFC300XW = new CameraType("DJICameraTypeFC300XW", 10, 10);
            CameraType.DJICameraTypeCV600 = new CameraType("DJICameraTypeCV600", 11, 11);
            CameraType.DJICameraTypeFC65XXUnknown = new CameraType("DJICameraTypeFC65XXUnknown", 12, 12);
            CameraType.DJICameraTypeFC6310 = new CameraType("DJICameraTypeFC6310", 13, 13);
            CameraType.DJICameraTypeFC6510 = new CameraType("DJICameraTypeFC6510", 14, 14);
            CameraType.DJICameraTypeFC6520 = new CameraType("DJICameraTypeFC6520", 15, 15);
            CameraType.DJICameraTypeFC6532 = new CameraType("DJICameraTypeFC6532", 16, 16);
            CameraType.DJICameraTypeFC6540 = new CameraType("DJICameraTypeFC6540", 17, 17);
            CameraType.DJICameraTypeFC220S = new CameraType("DJICameraTypeFC220S", 18, 18);
            CameraType.DJICameraTypeFC1102 = new CameraType("DJICameraTypeFC1102", 19, 19);
            CameraType.DJICameraTypeGD600 = new CameraType("DJICameraTypeGD600", 20, 20);
            CameraType.DJICameraTypeFC6310A = new CameraType("DJICameraTypeFC6310A", 21, 21);
            CameraType.DJICameraTypeP3SE = new CameraType("DJICameraTypeP3SE", 22, 22);
            CameraType.DJICameraTypeFC230 = new CameraType("DJICameraTypeFC230", 23, 23);
            CameraType.DJICameraTypeFC240 = new CameraType("DJICameraTypeFC240", 24, 25);
            CameraType.DJICameraTypeFC1705 = new CameraType("DJICameraTypeFC1705", 25, 26);
            CameraType.DJICameraTypeHG330 = new CameraType("DJICameraTypeHG330", 26, 27);
            CameraType.DJICameraTypeFC6310S = new CameraType("DJICameraTypeFC6310S", 27, 28);
            CameraType.DJICameraTypeFC240_1 = new CameraType("DJICameraTypeFC240_1", 28, 29);
            CameraType.DJIPayloadCamera = new CameraType("DJIPayloadCamera", 29, 0x1F);
            CameraType.DJICameraTypeFC336 = new CameraType("DJICameraTypeFC336", 30, 37);
            CameraType.DJICameraTypeFC245_IMX477 = new CameraType("DJICameraTypeFC245_IMX477", 0x1F, 38);
            CameraType.DJICameraFPV = new CameraType("DJICameraFPV", 0x20, 39);
            CameraType.DJICameraTypeFC2403 = new CameraType("DJICameraTypeFC2403", 33, 40);
            CameraType.DJICameraTypeTP1810 = new CameraType("DJICameraTypeTP1810", 34, 41);
            CameraType.DJICameraTypeGD610DualLight = new CameraType("DJICameraTypeGD610DualLight", 35, 42);
            CameraType.DJICameraTypeGD610TripleLight = new CameraType("DJICameraTypeGD610TripleLight", 36, 43);
            CameraType.DJICameraTypeWM247 = new CameraType("DJICameraTypeWM247", 37, 55);
            CameraType.DJICameraTypeHasselH6D50C = new CameraType("DJICameraTypeHasselH6D50C", 38, 0xA6);
            CameraType.DJICameraTypeHasselH6D100C = new CameraType("DJICameraTypeHasselH6D100C", 39, 0xA7);
            CameraType.OTHER = new CameraType("OTHER", 40, 0xFF);
            CameraType.$VALUES = new CameraType[]{CameraType.DJICameraTypeFC350, CameraType.DJICameraTypeFC550, CameraType.DJICameraTypeFC260, CameraType.DJICameraTypeFC300S, CameraType.DJICameraTypeFC300X, CameraType.DJICameraTypeFC550Raw, CameraType.DJICameraTypeFC330X, CameraType.DJICameraTypeTau640, CameraType.DJICameraTypeTau336, CameraType.DJICameraTypeFC220, CameraType.DJICameraTypeFC300XW, CameraType.DJICameraTypeCV600, CameraType.DJICameraTypeFC65XXUnknown, CameraType.DJICameraTypeFC6310, CameraType.DJICameraTypeFC6510, CameraType.DJICameraTypeFC6520, CameraType.DJICameraTypeFC6532, CameraType.DJICameraTypeFC6540, CameraType.DJICameraTypeFC220S, CameraType.DJICameraTypeFC1102, CameraType.DJICameraTypeGD600, CameraType.DJICameraTypeFC6310A, CameraType.DJICameraTypeP3SE, CameraType.DJICameraTypeFC230, CameraType.DJICameraTypeFC240, CameraType.DJICameraTypeFC1705, CameraType.DJICameraTypeHG330, CameraType.DJICameraTypeFC6310S, CameraType.DJICameraTypeFC240_1, CameraType.DJIPayloadCamera, CameraType.DJICameraTypeFC336, CameraType.DJICameraTypeFC245_IMX477, CameraType.DJICameraFPV, CameraType.DJICameraTypeFC2403, CameraType.DJICameraTypeTP1810, CameraType.DJICameraTypeGD610DualLight, CameraType.DJICameraTypeGD610TripleLight, CameraType.DJICameraTypeWM247, CameraType.DJICameraTypeHasselH6D50C, CameraType.DJICameraTypeHasselH6D100C, CameraType.OTHER};
            CameraType.sValues = null;
        }

        private CameraType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static CameraType find(int v) {
            if(CameraType.sValues == null) {
                CameraType.sValues = CameraType.values();
            }
            CameraType dataCameraGetPushStateInfo$CameraType0 = CameraType.OTHER;
            for(int v1 = 0; v1 < CameraType.sValues.length; ++v1) {
                if(CameraType.sValues[v1]._equals(v)) {
                    return CameraType.sValues[v1];
                }
            }
            return dataCameraGetPushStateInfo$CameraType0;
        }

        public int value() {
            return this.data;
        }

        public static CameraType valueOf(String s) {
        }

        public static CameraType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EncryptStatus extends Enum {
        private static final EncryptStatus[] $VALUES;
        public static final enum EncryptStatus CHECK_FAILED;
        public static final enum EncryptStatus CHECK_SUCCESS;
        public static final enum EncryptStatus NON_ENCRYPT;
        public static final enum EncryptStatus OTHER;
        private int data;

        static {
        }

        private EncryptStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static EncryptStatus find(int v) {
        }

        public int value() {
        }

        public static EncryptStatus valueOf(String s) {
        }

        public static EncryptStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Event extends Enum {
        private static final Event[] $VALUES;
        public static final enum Event ConectChanged;

        static {
        }

        private Event(String s, int v) {
            super(s, v);
        }

        public static Event valueOf(String s) {
        }

        public static Event[] values() {
            return (Event[])Event.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InternalError extends Enum {
        private static final InternalError[] $VALUES;
        public static final enum InternalError CALIBRATIONEXCEPTION;
        public static final enum InternalError PARTCALIBRATION;
        public static final enum InternalError UNCALIBRATION;
        public static final enum InternalError UNENCRYPTED;
        private final long data;
        private static volatile InternalError[] sValues;

        static {
        }

        private InternalError(String s, int v, long v1) {
        }

        private boolean _equals(long v) {
        }

        public static InternalError find(long v) {
        }

        public long value() {
        }

        public static InternalError valueOf(String s) {
        }

        public static InternalError[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RecordType extends Enum {
        private static final RecordType[] $VALUES;
        public static final enum RecordType NO;
        public static final enum RecordType OTHER;
        public static final enum RecordType START;
        public static final enum RecordType STARTING;
        public static final enum RecordType STOP;
        private int data;

        static {
        }

        private RecordType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static RecordType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static RecordType valueOf(String s) {
        }

        public static RecordType[] values() {
            return (RecordType[])RecordType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TempStatus extends Enum {
        private static final TempStatus[] $VALUES;
        public static final enum TempStatus ALERT;
        public static final enum TempStatus EARLY_WARNING;
        public static final enum TempStatus NORMAL;
        public static final enum TempStatus OTHER;
        public static final enum TempStatus OVER_TEMP;
        private int data;

        static {
            TempStatus.NORMAL = new TempStatus("NORMAL", 0, 0);
            TempStatus.EARLY_WARNING = new TempStatus("EARLY_WARNING", 1, 1);
            TempStatus.OVER_TEMP = new TempStatus("OVER_TEMP", 2, 2);
            TempStatus.ALERT = new TempStatus("ALERT", 3, 3);
            TempStatus.OTHER = new TempStatus("OTHER", 4, 7);
            TempStatus.$VALUES = new TempStatus[]{TempStatus.NORMAL, TempStatus.EARLY_WARNING, TempStatus.OVER_TEMP, TempStatus.ALERT, TempStatus.OTHER};
        }

        private TempStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TempStatus find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static TempStatus valueOf(String s) {
        }

        public static TempStatus[] values() {
        }
    }

    private static final String TAG;
    private static DataCameraGetPushStateInfo instance;
    private Storage mStorage;

    static {
    }

    public boolean beInDebugMode() {
    }

    public boolean beInHyperLapseMode() {
    }

    public boolean beInHyperLapseMode(int v) {
    }

    public boolean beInTrackingMode() {
    }

    public boolean beInTrackingMode(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CameraProtocolType getCameraProtocolType() {
    }

    public CameraProtocolType getCameraProtocolType(int v) {
        return CameraProtocolType.find(((Integer)this.get(36, 1, Integer.class, v)).intValue());
    }

    public int getCameraTopMode() {
    }

    public CameraType getCameraType() {
    }

    public CameraType getCameraType(int v) {
    }

    public boolean getConnectState() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) & 1) == 1;
    }

    public boolean getEnabledPhoto() {
    }

    public boolean getEnabledPhoto(int v) {
    }

    public EncryptStatus getEncryptStatus() {
    }

    public boolean getFastPlayBackEnabled() {
    }

    public int getFastPlayBackTime() {
    }

    public FileIndexMode getFileIndexMode() {
    }

    public FirmErrorType getFirmUpgradeErrorState() {
    }

    public boolean getFirmUpgradeState() {
    }

    public boolean getHotState() {
    }

    public float getHyperLapseMarginX() {
        return (float)(((Float)this.get(49, 4, Float.class)));
    }

    public float getHyperLapseMarginY() {
    }

    public static DataCameraGetPushStateInfo getInstance() {
    }

    public long getInternalError() {
    }

    public boolean getIsGimbalBusy() {
    }

    public boolean getIsInternalError() {
        return InternalError.find(((Long)this.get(42, 4, Long.class)).longValue()) != null;
    }

    public boolean getIsStoring() {
    }

    public boolean getIsStoring(int v) {
        return (((int)(((Integer)this.get(0, 4, Integer.class, v)))) >> 19 & 1) == 1;
    }

    public boolean getIsTimePhotoing() {
    }

    public boolean getIsTimePhotoing(int v) {
    }

    public int getLiveViewSource() {
    }

    public int getLiveViewSource(int v) {
    }

    public int getMaxPhotoNum() {
        return (int)(((Integer)this.get(0x1F, 1, Integer.class)));
    }

    public MODE getMode() {
        return this.getMode(-1);
    }

    public MODE getMode(int v) {
    }

    public NDFilterMode getNDFilter() {
    }

    public NDFilterMode getNDFilter(int v) {
    }

    public boolean getPhotoOsdApertureIsShow() {
    }

    public boolean getPhotoOsdContrastIsShow() {
    }

    public boolean getPhotoOsdExposureIsShow() {
    }

    public boolean getPhotoOsdIsoIsShow() {
    }

    public boolean getPhotoOsdSaturationIsShow() {
        return (((int)(((Integer)this.get(23, 2, Integer.class)))) << 7 & 1) == 1;
    }

    public boolean getPhotoOsdSharpeIsShow() {
    }

    public boolean getPhotoOsdShutterIsShow() {
    }

    public boolean getPhotoOsdTimeIsShow() {
    }

    public PhotoState getPhotoState() {
        return this.getPhotoState(-1);
    }

    public PhotoState getPhotoState(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public int getPushLoseDelayTime() {
    }

    public int getRecordSplitTime() {
        return (int)(((Integer)this.get(34, 2, Integer.class)));
    }

    public RecordType getRecordState() {
    }

    public RecordType getRecordState(int v) {
        return RecordType.find(((int)(((Integer)this.get(0, 4, Integer.class, v)))) >> 6 & 3);
    }

    public long getRemainedShots() {
    }

    public int getRemainedTime() {
    }

    public int getSDCardFreeSize() {
    }

    public boolean getSDCardInsertState() {
    }

    public boolean getSDCardInsertState(int v) {
        return (((int)(((Integer)this.get(0, 4, Integer.class, v)))) >> 9 & 1) == 1;
    }

    public SDCardState getSDCardState() {
        return this.getSDCardState(-1);
    }

    public SDCardState getSDCardState(int v) {
    }

    public SDCardState getSDCardState(boolean z) {
    }

    public int getSDCardTotalSize() {
    }

    public boolean getSensorState() {
    }

    public int getTempStatus() {
    }

    public boolean getTimeSyncState() {
        return (((int)(((Integer)this.get(0, 4, Integer.class)))) >> 2 & 1) == 1;
    }

    public boolean getUsbState() {
    }

    public int getVerstion() {
    }

    public int getVerstion(int v) {
        return (int)(((Integer)this.get(36, 1, Integer.class, v)));
    }

    public int getVideoRecordTime() {
        return (int)(((Integer)this.get(29, 2, Integer.class)));
    }

    public int getWm620CameraProtocolVersion() {
    }

    public int getWm620CameraProtocolVersion(int v) {
        return (int)(((Integer)this.get(25, 2, Integer.class, v)));
    }

    public boolean hasCameraRecData(int v) {
    }

    public boolean isCameraOK() {
    }

    public boolean isHistogramEnable() {
    }

    public boolean isInPlaybackMode() {
    }

    public boolean isInPlaybackMode(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void notifyPushLoseIndexChanged(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushLose() {
        this.isPushLosed = true;
        if((this.isRegist) && (ServiceManager.getInstance().isConnected()) && (!this.isRemoteModel || (ServiceManager.getInstance().isRemoteOK()))) {
            this.post();
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    public void setStorageLocation(Storage dataCameraSetStorageInfo$Storage0) {
    }
}

