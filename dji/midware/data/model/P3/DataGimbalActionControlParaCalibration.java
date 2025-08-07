package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataGimbalActionControlParaCalibration extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubId extends Enum {
        public static final enum SubId OTHER;
        public static final enum SubId PARAMETER_SELF_TUNING;
        public static final enum SubId RESET;
        private int dataLength;
        private final int id;
        private static final SubId[] kwf;
        private TypeId typeId;

        static {
        }

        private SubId(String s, int v, int v1, int v2, TypeId dataFlycGetParamInfo$TypeId0) {
        }

        static TypeId Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId dataGimbalActionControlParaCalibration$SubId0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId dataGimbalActionControlParaCalibration$SubId0) {
            return dataGimbalActionControlParaCalibration$SubId0.dataLength;
        }

        public boolean equals(int v) {
        }

        public static SubId find(int v) {
        }

        public int getDataLength() {
        }

        public TypeId getTypeId() {
        }

        public int value() {
        }

        public static SubId valueOf(String s) {
        }

        public static SubId[] values() {
        }
    }

    public static final int kwc;
    public static final int kwd;
    private SubId kwe;
    private Number value;

    public DataGimbalActionControlParaCalibration Wwwwwwwww(Number number0) {
        this.value = number0;
        return this;
    }

    public DataGimbalActionControlParaCalibration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId dataGimbalActionControlParaCalibration$SubId0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[SubId.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kwe) + 2];
        this._sendData[0] = (byte)this.kwe.value();
        this._sendData[1] = (byte)SubId.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kwe);
        byte[] arr_b = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kwe), this.value);
        if(arr_b != null) {
            int v = SubId.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kwe);
            System.arraycopy(arr_b, 0, this._sendData, 2, v);
        }
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

