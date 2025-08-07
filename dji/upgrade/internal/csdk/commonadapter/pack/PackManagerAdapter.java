package dji.upgrade.internal.csdk.commonadapter.pack;

import android.content.Context;
import com.dji.csdkcommon.ProtocolPackSender;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeDeviceRegister;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeTransferRegister;
import dji.midware.data.model.P3.DataCommonTransferFileData;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.data.model.P3.DataRcGetPushFlowControl;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.upgrade.internal.csdk.CSDKManager;
import dji.upgrade.internal.csdk.commonadapter.BaseAdapter;

public class PackManagerAdapter extends BaseAdapter {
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

    private static final String TAG;
    private static final byte[] defaultReceiveData;

    static {
    }

    public PackManagerAdapter(Context context0) {
    }

    static byte[] access$000() {
        return PackManagerAdapter.defaultReceiveData;
    }

    public void onEvent3BackgroundThread(DataCommonGetPushUpgradeDeviceRegister dataCommonGetPushUpgradeDeviceRegister0) {
    }

    public void onEvent3BackgroundThread(DataCommonGetPushUpgradeStatus dataCommonGetPushUpgradeStatus0) {
    }

    public void onEvent3BackgroundThread(DataCommonGetPushUpgradeTransferRegister dataCommonGetPushUpgradeTransferRegister0) {
    }

    public void onEvent3BackgroundThread(DataCommonTransferFileData dataCommonTransferFileData0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushFlowControl dataRcGetPushFlowControl0) {
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void register() {
    }

    public static void sendPackRequest(long v, int v1, PackCmdType packManagerAdapter$PackCmdType0, PackRoute packManagerAdapter$PackRoute0, PackRoute packManagerAdapter$PackRoute1, byte[] arr_b, int v2, int v3, float f, ResponsePackCallback responsePackCallback0, boolean z, int v4) {

        final class dji.upgrade.internal.csdk.commonadapter.pack.PackManagerAdapter.1 implements DJIDataCallBack {
            final int neQ;
            final PackRoute neR;
            final ResponsePackCallback neS;
            final PackRoute neT;
            final long val$deviceId;
            final int val$packType;
            final ProtocolPackSender val$protocolPackSender;

            dji.upgrade.internal.csdk.commonadapter.pack.PackManagerAdapter.1(long v, int v1, int v2, PackRoute packManagerAdapter$PackRoute0, ResponsePackCallback responsePackCallback0, PackRoute packManagerAdapter$PackRoute1, ProtocolPackSender protocolPackSender0) {
                this.val$deviceId = v;
                this.val$packType = v1;
                this.neQ = v2;
                this.neR = packManagerAdapter$PackRoute0;
                this.neS = responsePackCallback0;
                this.neT = packManagerAdapter$PackRoute1;
                this.val$protocolPackSender = protocolPackSender0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                byte[] arr_b = ((ProtocolPackSender)object0).getRecData();
                int v = ((ProtocolPackSender)object0).hasResultCode() ? ((ProtocolPackSender)object0).getResultCode() : 0;
                RecvPack recvPack0 = ((ProtocolPackSender)object0).Nh();
                PackRoute packManagerAdapter$PackRoute0 = new PackRoute(recvPack0.senderId, recvPack0.senderType);
                PackRoute packManagerAdapter$PackRoute1 = new PackRoute(recvPack0.receiverId, recvPack0.receiverType);
                CSDKManager.LOGD("PackManagerAdapter", "deviceID:" + this.val$deviceId + " packType:" + this.val$packType + "--sender id:" + this.neQ + "--sender type:" + this.neR.type + " success in result: " + v);
                this.neS.onResult(0, packManagerAdapter$PackRoute0, packManagerAdapter$PackRoute1, arr_b, (arr_b == null ? 0 : arr_b.length), v);
            }
        }

    }

    public static boolean sendPackRequestWithoutACK(long v, int v1, PackCmdType packManagerAdapter$PackCmdType0, PackRoute packManagerAdapter$PackRoute0, PackRoute packManagerAdapter$PackRoute1, byte[] arr_b, int v2, int v3, float f, boolean z) {
    }

    public static void sendPackResponse(long v, int v1, PackCmdType packManagerAdapter$PackCmdType0, PackRoute packManagerAdapter$PackRoute0, PackRoute packManagerAdapter$PackRoute1, byte[] arr_b, int v2, int v3, float f, int v4) {
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void unRegister() {
    }

    private void updatePushData(DataBase dataBase0) {
    }

    class dji.upgrade.internal.csdk.commonadapter.pack.PackManagerAdapter.2 {
        static final int[] kfP;

        static {
        }
    }

}

