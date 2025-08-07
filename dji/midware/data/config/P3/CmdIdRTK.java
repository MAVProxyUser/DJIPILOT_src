package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdRTK extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType ActivateInfo;
        public static final enum CmdIdType GetMultiParam;
        public static final enum CmdIdType GetPushNRTKData;
        public static final enum CmdIdType GetPushRTKBaseStationConnectedState;
        public static final enum CmdIdType GetPushRTKBaseStationData;
        public static final enum CmdIdType GetReferenceStationSource;
        public static final enum CmdIdType GetSecCode;
        public static final enum CmdIdType GetsPushRTKBaseStationScanInfo;
        public static final enum CmdIdType InitNRTK;
        public static final enum CmdIdType NRTKActivate;
        public static final enum CmdIdType NrtkDataNewTransfer;
        public static final enum CmdIdType NrtkDataTransfer;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType PushBeidouSnrDataAnt1;
        public static final enum CmdIdType PushBeidouSnrDataAnt2;
        public static final enum CmdIdType PushBeidouSnrDataAntB;
        public static final enum CmdIdType PushGaleoSnrAnt1;
        public static final enum CmdIdType PushGaleoSnrAnt2;
        public static final enum CmdIdType PushGaleoSnrAntB;
        public static final enum CmdIdType PushGlonassSnrDataAnt1;
        public static final enum CmdIdType PushGlonassSnrDataAnt2;
        public static final enum CmdIdType PushGlonassSnrDataAntB;
        public static final enum CmdIdType PushGpsSnrDataAnt1;
        public static final enum CmdIdType PushGpsSnrDataAnt2;
        public static final enum CmdIdType PushGpsSnrDataAntB;
        public static final enum CmdIdType PushStatus;
        public static final enum CmdIdType RTKSnrGetEnable;
        public static final enum CmdIdType RTKSnrSetEnable;
        public static final enum CmdIdType RtkCommonSync;
        public static final enum CmdIdType SelectBaseStation;
        public static final enum CmdIdType SendNRTKGGA;
        public static final enum CmdIdType SetBaseStationScanEnabled;
        public static final enum CmdIdType SetMultiParam;
        public static final enum CmdIdType SetNRTKCoordinate;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kdE;
        private static final CmdIdType[] kdF;
        public static final enum CmdIdType setRTKType;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
            return this.dataBase;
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
            return this.isNeedCcode;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
            return (CmdIdType[])CmdIdType.kdF.clone();
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

