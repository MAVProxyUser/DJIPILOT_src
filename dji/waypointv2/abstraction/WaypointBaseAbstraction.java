package dji.waypointv2.abstraction;

import com.dji.csdkcommon.PackType;
import dji.common.product.Model;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataCommonTransferFileData;
import dji.midware.data.model.P3.DataFlyc2MissionEventDataInfoPush;
import dji.midware.data.model.P3.DataFlyc2MissionStateDataInfoPush;
import dji.midware.data.model.P3.DataRcGetPushFlowControl;
import dji.midware.data.packages.P3.Pack;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.waypointv2.natives.WaypointV2Core;
import dji.waypointv2.natives.data.DataProvider;
import dji.waypointv2.natives.pack.PackHelper.PackCmdType;
import dji.waypointv2.natives.pack.PackHelper.PackRoute;

public abstract class WaypointBaseAbstraction {
    private DJIParamAccessListener connectionListener;
    private Model preModel;

    static void access$000(WaypointBaseAbstraction waypointBaseAbstraction0) {
        waypointBaseAbstraction0.registerDeviceIfNeeded();
    }

    static void access$100(WaypointBaseAbstraction waypointBaseAbstraction0) {
        waypointBaseAbstraction0.updateFlightControllerConnection();
    }

    private void bindData() {
    }

    public void destroy() {
    }

    private void generateDeviceID() {
    }

    private void injectDataToJNI(DataBase dataBase0) {
        if(dataBase0.getPack() != null && dataBase0.getRecData() != null && dataBase0.getRecDataLen() != 0) {
            Pack pack0 = dataBase0.getPack();
            byte[] arr_b = dataBase0.getRecData();
            byte[] arr_b1 = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
            PackType packType0 = PackType.findByCmd(pack0.cmdSet, pack0.cmdId);
            PackCmdType packHelper$PackCmdType0 = new PackCmdType(pack0.encryptType, pack0.isNeedAck, pack0.cmdType);
            PackRoute packHelper$PackRoute0 = new PackRoute(pack0.senderId, pack0.senderType);
            WaypointV2Core.updatePushPackInfo(DataProvider.sCurDeviceId, packType0.getValue(), packHelper$PackCmdType0, packHelper$PackRoute0, pack0.seq, arr_b1, arr_b1.length);
        }
    }

    public void onEvent3BackgroundThread(DataCommonTransferFileData dataCommonTransferFileData0) {
    }

    public void onEvent3BackgroundThread(DataFlyc2MissionEventDataInfoPush dataFlyc2MissionEventDataInfoPush0) {
    }

    public void onEvent3BackgroundThread(DataFlyc2MissionStateDataInfoPush dataFlyc2MissionStateDataInfoPush0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushFlowControl dataRcGetPushFlowControl0) {
    }

    private void registerDevice() {
        WaypointV2Core.registerDevice(DataProvider.sCurDeviceId);
    }

    private void registerDeviceIfNeeded() {
    }

    protected void setIsWaypointV1AdaptorSupported() {
    }

    private void startJNIWaypointModule() {
        this.registerDeviceIfNeeded();
        this.updateFlightControllerConnection();
        this.updateDeviceState(DeviceStateEvent.PRODUCT_CONNECTED_STATE_CHANGE);
        this.updateDeviceState(DeviceStateEvent.WPV_2_SUPPORTED_CAHNGE);
        if(DataFlyc2MissionStateDataInfoPush.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataFlyc2MissionStateDataInfoPush.getInstance());
        }
        if(DataFlyc2MissionEventDataInfoPush.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataFlyc2MissionEventDataInfoPush.getInstance());
        }
    }

    private void unBindData() {
    }

    private void unRegisterDevice() {
    }

    private void updateDeviceState(DeviceStateEvent deviceStateEvent0) {
        int v = deviceStateEvent0.value();
        WaypointV2Core.updateDeviceState(DataProvider.sCurDeviceId, v);
    }

    private void updateFlightControllerConnection() {
    }

    class dji.waypointv2.abstraction.WaypointBaseAbstraction.1 implements DJIParamAccessListener {
        final WaypointBaseAbstraction ngV;

        dji.waypointv2.abstraction.WaypointBaseAbstraction.1(WaypointBaseAbstraction waypointBaseAbstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

