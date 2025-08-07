package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdCenter extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType GetBatteryHistory;
        public static final enum CmdIdType GetBoardNumber;
        public static final enum CmdIdType GetPushBatteryCommon;
        public static final enum CmdIdType GetPushBatteryInPosition;
        public static final enum CmdIdType GetPushPackModeFailReason;
        public static final enum CmdIdType GetSelfDischarge;
        public static final enum CmdIdType GetSmartBatteryCurrentStatus;
        public static final enum CmdIdType GetSmartBatteryRequest;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType RestartDrone;
        public static final enum CmdIdType SelfDischarge;
        public static final enum CmdIdType SetBatteryCommon;
        public static final enum CmdIdType SetSelfDischarge;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private static CmdIdType[] kcY;
        private static final CmdIdType[] kcZ;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
            super(s, v);
            this.isBlock = true;
            this.data = v1;
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
            CmdIdType cmdIdCenter$CmdIdType0 = CmdIdType.Other;
            for(int v1 = 0; true; ++v1) {
                CmdIdType[] arr_cmdIdCenter$CmdIdType = CmdIdType.kcY;
                if(v1 >= arr_cmdIdCenter$CmdIdType.length) {
                    return cmdIdCenter$CmdIdType0;
                }
                if(arr_cmdIdCenter$CmdIdType[v1]._equals(v)) {
                    return CmdIdType.kcY[v1];
                }
            }
            return cmdIdCenter$CmdIdType0;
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
            return this.data;
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
        return CmdIdType.values();
    }
}

