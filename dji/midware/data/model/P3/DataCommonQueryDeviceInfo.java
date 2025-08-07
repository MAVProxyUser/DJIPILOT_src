package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataCommonQueryDeviceInfo extends DataBase implements DJIDataSyncListener {
    public @interface CmdType {
    }

    public @interface CmdValue {
    }

    public class DeviceInfo {
        public String deviceName;
        public int index;
        final DataCommonQueryDeviceInfo kpl;
        public String vendor;

        public DeviceInfo(DataCommonQueryDeviceInfo dataCommonQueryDeviceInfo0, String s, String s1, int v) {
        }

        @Override
        public String toString() {
        }
    }

    static class SingletonHolder {
        private static final DataCommonQueryDeviceInfo kpm;

        static {
        }

        static DataCommonQueryDeviceInfo dsp() {
        }
    }

    private static final String TAG;
    private int cmdType;
    private int cmdValue;
    public static final int kpd;
    public static final int kpe;
    public static final int kpf;
    public static final int kph;
    public static final int kpi;
    public static final int kpj;
    public static final int kpk;

    static {
    }

    public DataCommonQueryDeviceInfo Lu(int v) {
    }

    public DataCommonQueryDeviceInfo Lv(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[4];
        this._sendData[0] = (byte)(this.cmdType & 0xFF);
        this._sendData[1] = (byte)(this.cmdType >> 8 & 0xFF);
        this._sendData[2] = (byte)(this.cmdValue & 0xFF);
        this._sendData[3] = (byte)(this.cmdValue >> 8 & 0xFF);
    }

    public boolean dsm() {
    }

    public int dsn() {
    }

    public List dso() {
    }

    public static DataCommonQueryDeviceInfo getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

