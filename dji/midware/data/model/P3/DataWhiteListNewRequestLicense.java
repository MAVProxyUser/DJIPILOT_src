package dji.midware.data.model.P3;

import dji.flysafe.v3.License;
import dji.flysafe.v3.LicenseGroupInfo;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWhiteListNewRequestLicense extends DataBase implements DJIDataSyncListener {
    public static class LicenseStatus {
        public boolean isOpen;
        public boolean kGh;
        public boolean kGi;
        public LicenseUserVerifyStatus kGj;

        public void Qa(int v) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LicenseUserVerifyStatus extends Enum {
        public static final enum LicenseUserVerifyStatus Access;
        public static final enum LicenseUserVerifyStatus FAIL;
        public static final enum LicenseUserVerifyStatus NOT_NEED;
        public static final enum LicenseUserVerifyStatus OTHER;
        private int data;
        private static final LicenseUserVerifyStatus[] kGk;

        static {
            LicenseUserVerifyStatus.NOT_NEED = new LicenseUserVerifyStatus("NOT_NEED", 0, 0);
            LicenseUserVerifyStatus.FAIL = new LicenseUserVerifyStatus("FAIL", 1, 1);
            LicenseUserVerifyStatus.Access = new LicenseUserVerifyStatus("Access", 2, 2);
            LicenseUserVerifyStatus.OTHER = new LicenseUserVerifyStatus("OTHER", 3, 100);
            LicenseUserVerifyStatus.kGk = new LicenseUserVerifyStatus[]{LicenseUserVerifyStatus.NOT_NEED, LicenseUserVerifyStatus.FAIL, LicenseUserVerifyStatus.Access, LicenseUserVerifyStatus.OTHER};
        }

        private LicenseUserVerifyStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static LicenseUserVerifyStatus find(int v) {
        }

        public int value() {
        }

        public static LicenseUserVerifyStatus valueOf(String s) {
        }

        public static LicenseUserVerifyStatus[] values() {
        }
    }

    private static DataWhiteListNewRequestLicense kFZ;
    private int kGa;
    private boolean kGb;
    private static final int kGc;
    private static final int kGd;
    private License kGe;
    private LicenseGroupInfo kGf;
    private LicenseStatus kGg;

    public DataWhiteListNewRequestLicense PZ(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public License dxu() {
    }

    public LicenseGroupInfo dxv() {
    }

    public LicenseStatus dxw() {
    }

    public static DataWhiteListNewRequestLicense getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataWhiteListNewRequestLicense ug(boolean z) {
    }
}

