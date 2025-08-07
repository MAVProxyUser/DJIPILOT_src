package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdADS_B extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType AppUpdatePosEnc;
        public static final enum CmdIdType ClearUnlockInfo;
        public static final enum CmdIdType GetKeyVersion;
        public static final enum CmdIdType GetLicenseId;
        public static final enum CmdIdType GetPushAvoidanceAction;
        public static final enum CmdIdType GetPushData;
        public static final enum CmdIdType GetPushOriginal;
        public static final enum CmdIdType GetPushUnlockInfo;
        public static final enum CmdIdType GetPushWarning;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType RequestLicense;
        public static final enum CmdIdType RidWorkingStatus;
        public static final enum CmdIdType SendWhiteList;
        public static final enum CmdIdType SetLicenseEnabled;
        public static final enum CmdIdType SetUserId;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isNeedCcode;
        private static CmdIdType[] kcU;
        private static final CmdIdType[] kcV;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static CmdIdType find(int v) {
            CmdIdType cmdIdADS_B$CmdIdType0 = CmdIdType.Other;
            for(int v1 = 0; true; ++v1) {
                CmdIdType[] arr_cmdIdADS_B$CmdIdType = CmdIdType.kcU;
                if(v1 >= arr_cmdIdADS_B$CmdIdType.length) {
                    return cmdIdADS_B$CmdIdType0;
                }
                if(arr_cmdIdADS_B$CmdIdType[v1]._equals(v)) {
                    return CmdIdType.kcU[v1];
                }
            }
            return cmdIdADS_B$CmdIdType0;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

