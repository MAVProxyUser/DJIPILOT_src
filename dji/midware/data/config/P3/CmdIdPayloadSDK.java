package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdPayloadSDK extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType Other;
        public static final enum CmdIdType PushStreamInfo;
        public static final enum CmdIdType appSystemInfoNotify;
        private Class cls;
        private int data;
        private DataBase dataBase;
        public static final enum CmdIdType floatHintMsg;
        public static final enum CmdIdType getDataFromPayLoad;
        public static final enum CmdIdType getFeatureofCamera;
        public static final enum CmdIdType getTextWidgetParam;
        public static final enum CmdIdType getUploadLimit;
        private boolean isBlock;
        private static CmdIdType[] kdA;
        private static final CmdIdType[] kdB;
        public static final enum CmdIdType payLoadStatus;
        public static final enum CmdIdType payLoadWidgetProperty;
        public static final enum CmdIdType payLoadWidgetStatus;
        public static final enum CmdIdType sendDataToPayLoad;
        public static final enum CmdIdType setUploadRate;
        public static final enum CmdIdType setValueForPayLoadWidget;
        public static final enum CmdIdType syncDateofAppToPayload;
        public static final enum CmdIdType turnOnOrOffPush;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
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
            return (CmdIdType[])CmdIdType.kdB.clone();
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

