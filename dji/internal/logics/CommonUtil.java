package dji.internal.logics;

import com.dji.service.areacode.DJIAreaCodeManger;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.LensType;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.flightcontroller.FlightMode;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.logic.vision.IVisionResDefine.SupportVersion;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataOsdGetPushChannalStatus.CHANNEL_STATUS;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon.NON_GPS_CAUSE;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.sdk.InternalDataProtectionGuard;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class CommonUtil {
    public static final int LF_RADAR_DISTANCE_MAX;
    public static final int MAIN_INDEX;
    public static final int MAVIC2_RADAR_DISTANCE_MAX;
    public static final double ONE_METER_OFFSET;
    public static final int P4P_RADAR_DISTANCE_MAX;
    public static final int P4_RADAR_DISTANCE_MAX;
    public static final int SECONDARY_INDEX;
    public static final int TERTIARY_INDEX;
    public static final int TOF_RADAR_DISTANCE_MAX;

    public static boolean checkGpsNumValid(int v) {
    }

    public static boolean checkGpsValid() {
    }

    public static boolean checkIsAttiMode(FlightMode flightMode0) {
    }

    public static boolean checkIsAttiMode(FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0) {
    }

    public static boolean checkIsBusy(FlightMode flightMode0) {
    }

    public static boolean checkIsPAttiMode(FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0) {
        return (CommonUtil.checkIsAttiMode(dataOsdGetPushCommon$FLYC_STATE0)) && !CommonUtil.useModePToSmart(DJIProductManager.getInstance().dpo()) && (!CommonUtil.isMultipleModeOpen() || DataOsdGetPushCommon.getInstance().getModeChannel() != RcModeChannel.CHANNEL_A);
    }

    public static boolean checkRcBatteryLow(int v) {
    }

    public static boolean checkUseNewModeChannel(DataOsdGetPushCommon dataOsdGetPushCommon0) {
        return dataOsdGetPushCommon0.getFlycVersion() >= 7;
    }

    public static String getCameraDisplayName(int v) {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getCameraKey(v, "DisplayName"));
        return dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? CameraType.OTHER.name() : dJISDKCacheParamValue0.getData().toString();
    }

    public static CameraType getCameraType(int v) {
    }

    public static String getCameraTypeName(int v) {
    }

    public static int getCurrentLensIndex(int v) {
    }

    public static int getIrLensIndex(int v) {
    }

    public static int getLensIndex(int v, LensType settingsDefinitions$LensType0) {
    }

    public static String getLensName(int v) {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getLensKey(v, CommonUtil.getCurrentLensIndex(v), "LensDisplayName"));
        return dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? "OTHER" : ((String)dJISDKCacheParamValue0.getData());
    }

    public static int getMaxRadarDistance(int v, ProductType productType0) {
    }

    public static StorageLocation getStorageLocation(int v) {
    }

    public static int getWideLensIndex(int v) {
    }

    public static int getZoomLensIndex(int v) {
    }

    public static boolean is245ZoomCamera(int v) {
    }

    public static boolean isA3Series() {
    }

    public static boolean isAllRemoteAppsOnline() {
    }

    public static boolean isAllRemoteRcsOnline() {
    }

    private static boolean isAllTrueKeys(Boolean[] arr_boolean) {
    }

    public static boolean isCameraMatch(int v, CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isCameraStreamStorageSupported(int v) {
    }

    public static boolean isCameraSupported(int v) {
    }

    public static boolean isChannelBRc() {
    }

    public static boolean isChannelPoor(CHANNEL_STATUS dataOsdGetPushChannalStatus$CHANNEL_STATUS0) {
    }

    public static boolean isCompassDisturb(NON_GPS_CAUSE dataOsdGetPushCommon$NON_GPS_CAUSE0) {
    }

    public static boolean isDM368Supported() {
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        return (CommonUtil.isM200Product(productType0)) || productType0 == ProductType.Orange2 || (CommonUtil.isPhantom4Series(productType0));
    }

    public static boolean isDoubleGainModeSupported(int v) {
        return (CommonUtil.isTP1810Camera(v)) || (CommonUtil.isGD610SlaveCamera(v)) || (CommonUtil.isWM247Camera(v));
    }

    public static boolean isDualLight245Camera(int v) {
    }

    public static boolean isDualStreamCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isDualStreamSupported(int v) {
    }

    public static boolean isDynamicHomeSupported(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        long v = DataEyeGetPushException.getInstance().getVisionVersion();
        return ProductType.Mammoth == productType0 && SupportVersion.jTy <= v || ProductType.KumquatX == productType0 && SupportVersion.jTq <= v || (CommonUtil.isMavic2SeriesProduct());
    }

    public static boolean isFPVOtherCamera(int v) {
    }

    public static boolean isFileIndexModeSupported(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isForceActiveCameraSupported(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public static boolean isGD610Camera(int v) {
    }

    public static boolean isGD610Camera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isGD610Camera(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0) {
        return dataCameraGetPushStateInfo$CameraType0 == dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType.DJICameraTypeGD610DualLight || dataCameraGetPushStateInfo$CameraType0 == dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType.DJICameraTypeGD610TripleLight;
    }

    public static boolean isGD610DualCamera(int v) {
    }

    public static boolean isGD610DualCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isGD610DualCamera(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public static boolean isGD610MasterCamera(int v) {
    }

    public static boolean isGD610SlaveCamera(int v) {
    }

    public static boolean isGD610TripleCamera(int v) {
    }

    public static boolean isGD610TripleCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isGD610TripleCamera(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public static boolean isH1Camera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isHardcodedPositionRequired() {
    }

    public static boolean isKumquatSeries(ProductType productType0) {
    }

    public static boolean isLockGimbalWhenShootSupported() {
    }

    public static boolean isLteUsing() {
    }

    public static boolean isM200Product(ProductType productType0) {
    }

    public static boolean isMSXLevelOptionSupported(int v) {
    }

    public static boolean isMavic2SeriesProduct() {
        Model model0 = (Model)CacheHelper.AB("ModelName");
        return model0 == Model.MAVIC_2_ZOOM || model0 == Model.MAVIC_2_PRO || model0 == Model.MAVIC_2_ENTERPRISE || model0 == Model.MAVIC_2_ENTERPRISE_DUAL || model0 == Model.MAVIC_2_ENTERPRISE_ADVANCED;
    }

    public static boolean isMultiLensCameraSupported(int v) {
    }

    public static boolean isMultiRcSupported() {
    }

    public static boolean isMultiStreamPlatform() {
        Model model0 = (Model)CacheHelper.AB("ModelName");
        return model0 != null && (model0 == Model.INSPIRE_2 || model0 == Model.MATRICE_200 || model0 == Model.MATRICE_210 || model0 == Model.MATRICE_210_RTK || model0 == Model.MATRICE_200_V2 || model0 == Model.MATRICE_210_V2 || model0 == Model.MATRICE_210_RTK_V2 || model0 == Model.MATRICE_300_RTK || model0 == Model.MATRICE_600 || model0 == Model.MATRICE_600_PRO || model0 == Model.A3 || model0 == Model.N3);
    }

    public static boolean isMultiVideoStreamSupported(int v) {
    }

    public static boolean isMultipleModeOpen() {
    }

    public static boolean isNeedAntiDistortion() {
    }

    public static boolean isNeedDoubleBattery() {
    }

    public static boolean isNeedFetchKeyFrame() {
    }

    public static boolean isNewA3FlightMode() {
        if(DataOsdGetPushCommon.getInstance().getFlycVersion() >= 16) {
            ProductType productType0 = DJIProductManager.getInstance().dpo();
            return productType0 == ProductType.A3 || productType0 == ProductType.N3;
        }
        return false;
    }

    public static boolean isOldMC() {
    }

    public static boolean isOldMC(DroneType dataOsdGetPushCommon$DroneType0) {
    }

    public static boolean isOnlyDoubleISOSupported(int v) {
    }

    public static boolean isP4PSeries(ProductType productType0) {
    }

    public static boolean isP4RTK(ProductType productType0) {
    }

    public static boolean isPM420Platform() {
    }

    public static boolean isPM420Platform(ProductType productType0) {
        return productType0 == null ? CommonUtil.isPM420Platform() : productType0 == ProductType.PM420 || productType0 == ProductType.PM420PRO || productType0 == ProductType.PM420PRO_RTK;
    }

    public static boolean isPM420Series(ProductType productType0) {
    }

    public static boolean isPM430Platform() {
    }

    public static boolean isPanoDownloadSupported(ProductType productType0) {
    }

    public static boolean isPhantom4Series(ProductType productType0) {
    }

    public static boolean isPhotoMode(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    public static boolean isPitchFineTuneSupported(int v) {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getCameraKey(v, "CameraType"));
        return dJISDKCacheParamValue0 == null ? false : dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeTau336 && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeTau640 && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeFC1705 && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeGD600 && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeTP1810 && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeFC330X && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeFC6310 && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeFC336 && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeFC6310A && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeFC6310S && dJISDKCacheParamValue0.getData() != CameraType.DJICameraTypeFC6510;
    }

    public static boolean isPlatformWithCameraAndFpv() {
    }

    public static boolean isPlaybackPageSupported(int v) {
    }

    public static boolean isProductInspire(ProductType productType0) {
    }

    public static boolean isProductM600Series(ProductType productType0) {
    }

    public static boolean isRM500RemoteController() {
    }

    public static boolean isRcSlaveWithIN2() {
    }

    public static boolean isResetParmsWithoutRestartCamera(int v) {
    }

    public static boolean isRunningMission(FlightMode flightMode0) {
    }

    public static boolean isSNAccessAuthorized() {
        return (InternalDataProtectionGuard.getInstance().dGi()) || (DJIAreaCodeManger.INSTANCE.isChina());
    }

    public static boolean isSdrProducts(ProductType productType0) {
    }

    public static boolean isShowVersionNeeded(int v) {
    }

    public static boolean isSingleSDCardCamera(int v) {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getCameraKey(v, "CameraType"));
        return dJISDKCacheParamValue0 == null ? false : dJISDKCacheParamValue0.getData() == CameraType.DJICameraTypeFC2403 || dJISDKCacheParamValue0.getData() == CameraType.DJICameraTypeGD610TripleLight;
    }

    public static boolean isSingleSenceSupported(int v) {
    }

    public static boolean isSlaveRc(RCMode rCMode0) {
        if(rCMode0 == null) {
            rCMode0 = (RCMode)CacheHelper.AT("Mode");
            if(rCMode0 == null) {
                rCMode0 = RCMode.MASTER;
            }
        }
        return rCMode0 == RCMode.SLAVE || rCMode0 == RCMode.SLAVE_SUB;
    }

    public static boolean isSupportNewPlayback(int v) {
    }

    public static boolean isSupportRid() {
    }

    public static boolean isTP1810Camera(int v) {
    }

    public static boolean isThreeLightSlaveName(int v) {
    }

    public static boolean isTopModeSupported(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isTopModeSupported(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0) {
        return dataCameraGetPushStateInfo$CameraType0 == dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType.DJICameraTypeGD610DualLight || dataCameraGetPushStateInfo$CameraType0 == dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType.DJICameraTypeGD610TripleLight;
    }

    public static boolean isWM230(ProductType productType0) {
    }

    public static boolean isWM240(ProductType productType0) {
    }

    public static boolean isWM240Series(ProductType productType0) {
    }

    public static boolean isWM247Camera(int v) {
    }

    public static boolean isWM247Platform() {
    }

    public static boolean isWatermarkCustomSupported(CameraType settingsDefinitions$CameraType0) {
        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610DualLight || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610TripleLight;
    }

    public static boolean isWifiProduct(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        return (productType0.isFromWifi()) || (DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkkk(productType0));
    }

    public static boolean isXT2Camera(int v) {
    }

    public static boolean isYawFineTuneSupported(int v) {
    }

    public static boolean needUpdateGPS() {
    }

    public static boolean supportRedundancySenor() {
    }

    public static boolean useModePToSmart(ProductType productType0) {
    }

    public static boolean useNewBattery() {
    }
}

