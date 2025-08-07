package dji.waypointv2.natives.pack;

import com.dji.csdkcommon.ProtocolPackSender;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.waypointv2.util.WaypointV2Config;

public class PackHelper {
    public static class PackCmdType {
        public int encryptType;
        public int isNeedAck;
        public int isResponse;

        public PackCmdType(int v, int v1, int v2) {
        }
    }

    public static class PackRoute {
        public int id;
        public int type;

        public PackRoute(int v, int v1) {
        }
    }

    private static byte[] defaultReceiveData;

    static {
    }

    static byte[] access$000() {
    }

    public static void onSendPackCmdReceived(long v, int v1, PackCmdType packHelper$PackCmdType0, PackRoute packHelper$PackRoute0, PackRoute packHelper$PackRoute1, byte[] arr_b, int v2, int v3, float f, JNIPackCommonCallback jNIPackCommonCallback0, boolean z, int v4) {

        final class dji.waypointv2.natives.pack.PackHelper.1 implements DJIDataCallBack {
            final JNIPackCommonCallback val$callback;
            final long val$deviceId;
            final int val$packType;
            final ProtocolPackSender val$protocolPackSender;
            final PackRoute val$receiver;
            final byte[] val$reqData;
            final PackRoute val$sender;
            final int val$seqNum;

            dji.waypointv2.natives.pack.PackHelper.1(long v, int v1, int v2, byte[] arr_b, JNIPackCommonCallback jNIPackCommonCallback0, PackRoute packHelper$PackRoute0, PackRoute packHelper$PackRoute1, ProtocolPackSender protocolPackSender0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("onSendPackCmdReceived fail ");
                stringBuilder0.append(ccode0.relValue());
                stringBuilder0.append("-deviceId:");
                stringBuilder0.append(this.val$deviceId);
                stringBuilder0.append("-pack type:");
                stringBuilder0.append(this.val$packType);
                stringBuilder0.append("-pack seq:");
                stringBuilder0.append(this.val$seqNum);
                stringBuilder0.append(" -reqData(type):");
                byte[] arr_b = this.val$reqData;
                String s = arr_b != null && arr_b.length > 0 ? ((byte)arr_b[0]) : "";
                stringBuilder0.append(s);
                WaypointV2Config.saveLog(stringBuilder0.toString());
                if(ccode0 == Ccode.TIMEOUT) {
                    this.val$callback.onResult(1, this.val$receiver, this.val$sender, PackHelper.access$000(), 0, 0);
                    return;
                }
                byte[] arr_b1 = this.val$protocolPackSender.getRecData();
                this.val$callback.onResult(0, this.val$receiver, this.val$sender, arr_b1, (arr_b1 == null ? 0 : arr_b1.length), ccode0.value());
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static boolean sendPackRequestWithoutACK(long v, int v1, PackCmdType packHelper$PackCmdType0, PackRoute packHelper$PackRoute0, PackRoute packHelper$PackRoute1, byte[] arr_b, int v2, int v3, float f, boolean z) {
    }

    public static void sendPackResponse(long v, int v1, PackCmdType packHelper$PackCmdType0, PackRoute packHelper$PackRoute0, PackRoute packHelper$PackRoute1, byte[] arr_b, int v2, int v3, float f, int v4) {
    }
}

