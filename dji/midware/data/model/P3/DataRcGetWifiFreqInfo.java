package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataRcGetWifiFreqInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CommonType extends Enum {
        private static final CommonType[] $VALUES;
        public static final enum CommonType COUNTRY_CODE;
        public static final enum CommonType FM_24_RANGE;
        public static final enum CommonType FM_57_RANGE;
        public static final enum CommonType FM_58_RANGE;
        public static final enum CommonType Support;

        static {
        }

        private CommonType(String s, int v) {
        }

        public static CommonType valueOf(String s) {
        }

        public static CommonType[] values() {
            return (CommonType[])CommonType.$VALUES.clone();
        }
    }

    private boolean isRemote;
    private static DataRcGetWifiFreqInfo mCcInstance;
    private CommonType mCommonType;
    public DeviceType mDeviceType;
    private static DataRcGetWifiFreqInfo mSkyCcInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetWifiFreqInfo getCcInstance() {
    }

    public CommonType getCommonType() {
    }

    public String getCountryCode() {
    }

    public int[] getFreqModeRange() {
    }

    public ArrayList getFreqModeSupport() {
        ArrayList arrayList0 = new ArrayList();
        int v = (int)(((Integer)this.get(1, 3, Integer.class)));
        for(int v1 = 0; v != 0; ++v1) {
            if((v & 1) == 1) {
                arrayList0.add(Integer.valueOf(v1));
            }
            v >>= 1;
        }
        return arrayList0;
    }

    public static DataRcGetWifiFreqInfo getSkyCcInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isGetted() {
    }

    public DataRcGetWifiFreqInfo setCommonType(CommonType dataRcGetWifiFreqInfo$CommonType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

