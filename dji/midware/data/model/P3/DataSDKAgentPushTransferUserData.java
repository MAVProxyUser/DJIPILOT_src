package dji.midware.data.model.P3;

import com.dji.frame.util.V_StringUtils;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;
import dji.midware.util.BytesUtil;
import java.nio.charset.Charset;
import java.util.Arrays;

public class DataSDKAgentPushTransferUserData extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AppResponse extends Enum {
        public static final enum AppResponse FAILED;
        public static final enum AppResponse OTHER;
        public static final enum AppResponse REFUSE;
        public static final enum AppResponse SUCCESS;
        private int data;
        private static final AppResponse[] kDS;

        static {
        }

        private AppResponse(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static AppResponse find(int v) {
            AppResponse dataSDKAgentPushTransferUserData$AppResponse0 = AppResponse.OTHER;
            for(int v1 = 0; v1 < AppResponse.values().length; ++v1) {
                if(AppResponse.values()[v1]._equals(v)) {
                    return AppResponse.values()[v1];
                }
            }
            return dataSDKAgentPushTransferUserData$AppResponse0;
        }

        public int value() {
        }

        public static AppResponse valueOf(String s) {
        }

        public static AppResponse[] values() {
            return (AppResponse[])AppResponse.kDS.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OpCode extends Enum {
        public static final enum OpCode ACCEPT_FILE;
        public static final enum OpCode OTHER;
        public static final enum OpCode TRANSFER_FILE;
        public static final enum OpCode TRANSFER_FILE_COMPLETED;
        private int data;
        private static final OpCode[] kDT;

        static {
        }

        private OpCode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static OpCode find(int v) {
        }

        public int value() {
        }

        public static OpCode valueOf(String s) {
        }

        public static OpCode[] values() {
            return (OpCode[])OpCode.kDT.clone();
        }
    }

    public static class SDKAgentEventBytes {
        public static final int kDU;
        private static final int kDV;
        private static final int kDW;
        private static final int kDX;
        private static final int kDY;
        private static final int kDZ;
        private static final int kEa;
        private byte[] kEb;

        public SDKAgentEventBytes(byte[] arr_b) {
        }

        public int dxd() {
        }

        public int dxe() {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kEb, 7, 1);
        }

        public String getDate() {
            return V_StringUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getYear() + 1980, this.getMonth(), this.getDay(), this.getHour(), this.getMinute(), this.getSecond());
        }

        public int getDay() {
        }

        public int getHour() {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kEb, 0, 4) >> 11 & 0x1F;
        }

        public int getKey() {
        }

        public int getMinute() {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kEb, 0, 4) >> 5 & 0x3F;
        }

        public int getMonth() {
        }

        public int getSecond() {
        }

        public int getType() {
        }

        public int getValue() {
        }

        public int getYear() {
        }
    }

    private static DataSDKAgentPushTransferUserData kDR;
    private int senderID;
    private int seq;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppResponse dataSDKAgentPushTransferUserData$AppResponse0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppResponse dataSDKAgentPushTransferUserData$AppResponse0, byte[] arr_b, int v, int v1) {
    }

    public String bCL() {
    }

    public String bZd() {
    }

    public byte[] cE(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public OpCode dwW() {
    }

    public int dwX() {
    }

    public int dwY() {
    }

    public byte[] dwZ() {
        return Arrays.copyOfRange(this._recData, 2, 4);
    }

    public int dxa() {
    }

    public int dxb() {
    }

    public int dxc() {
    }

    public String getAppKey() {
        return new String(Arrays.copyOfRange(this._recData, 34, 50), Charset.forName("UTF-8")).replace("\u0000", "");
    }

    public int getDroneType() {
    }

    public static DataSDKAgentPushTransferUserData getInstance() {
    }

    public String getLocation() {
    }

    public String getSDKVersion() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

