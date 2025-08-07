package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;
import java.util.ArrayList;

public class DataOsdSetSDRConfigInfo extends DataBase implements DJIDataSyncListener {
    public static class SDRConfigInfo {
        public SDRConfigType kzZ;
        public int value;

        public SDRConfigInfo(SDRConfigType dataOsdSetSDRConfigInfo$SDRConfigType0, int v) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SDRConfigType extends Enum {
        public static final enum SDRConfigType Bandwidth;
        public static final enum SDRConfigType DownlinkFrequencyBand;
        public static final enum SDRConfigType NFIndex;
        public static final enum SDRConfigType SelectChannel2pot4G;
        public static final enum SDRConfigType SelectChannel5pot8G;
        public static final enum SDRConfigType SelectionMode;
        public static final enum SDRConfigType Unknown;
        public static final enum SDRConfigType UplinkFrequencyBand;
        private int data;
        private static final SDRConfigType[] kAa;

        static {
        }

        private SDRConfigType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static SDRConfigType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static SDRConfigType valueOf(String s) {
        }

        public static SDRConfigType[] values() {
        }
    }

    private static DataOsdSetSDRConfigInfo kzX;
    private ArrayList kzY;

    public DataOsdSetSDRConfigInfo Kkkkkkkkkkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    public DataOsdSetSDRConfigInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDRConfigInfo dataOsdSetSDRConfigInfo$SDRConfigInfo0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        ArrayList arrayList0 = this.kzY;
        if(arrayList0 != null) {
            this._sendData = new byte[arrayList0.size() * 3];
            for(int v = 0; v < this.kzY.size(); ++v) {
                byte[] arr_b = this._sendData;
                arr_b[v * 3] = (byte)((SDRConfigInfo)this.kzY.get(v)).kzZ.value();
                System.arraycopy(BytesUtil.getBytes(((SDRConfigInfo)this.kzY.get(v)).value), 0, this._sendData, v * 3 + 1, 2);
            }
        }
    }

    public static DataOsdSetSDRConfigInfo getInstance() {
        DataOsdSetSDRConfigInfo dataOsdSetSDRConfigInfo0;
        Class class0 = DataOsdSetSDRConfigInfo.class;
        synchronized(class0) {
            if(DataOsdSetSDRConfigInfo.kzX == null) {
                DataOsdSetSDRConfigInfo.kzX = new DataOsdSetSDRConfigInfo();
            }
            dataOsdSetSDRConfigInfo0 = DataOsdSetSDRConfigInfo.kzX;
        }
        return dataOsdSetSDRConfigInfo0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

