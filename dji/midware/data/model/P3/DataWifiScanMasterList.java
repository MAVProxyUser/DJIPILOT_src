package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataWifiScanMasterList extends DataBase implements DJIDataSyncListener {
    public static class ScannedMasterInfo {
        private String kGN;
        private String mFreqPoint;
        private String mMasterId;
        private String mRssi;

        public boolean dxS() {
            return "free".equals(this.kGN);
        }

        void gB(String s) {
        }

        void gD(String s) {
        }

        public String getFreqPoint() {
            return this.mFreqPoint;
        }

        public String getMasterId() {
        }

        public String getRssi() {
        }

        void setMasterId(String s) {
        }

        void yx(String s) {
            this.kGN = s;
        }
    }

    private static DataWifiScanMasterList kGL;
    private List kGM;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public List dxR() {
    }

    public static DataWifiScanMasterList getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

