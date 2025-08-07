package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.common.camera.CameraSSDVideoLicense;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SSDCapacity;
import dji.common.camera.SSDOperationState;
import dji.common.camera.SettingsDefinitions.SSDClipFileName;
import dji.common.camera.SettingsDefinitions.SSDColor;
import dji.common.camera.SettingsDefinitions.SSDLegacyColor;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.DJICameraEnumMappingUtil;
import dji.common.util.LatchHelper;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.model.P3.DataCameraGetPushRawParams.PurchasedResolution;
import dji.midware.data.model.P3.DataCameraGetPushRawParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraSetEquipInfo;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICameraX5BaseAbstraction extends DJICameraBaseAbstraction {
    protected LatchHelper lTG;
    private ArrayList lTH;

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int Gm(int v) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX5BaseAbstraction.1 implements InnerCallback {
            final String[] lTI;
            final DJICameraX5BaseAbstraction lTJ;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX5BaseAbstraction.1(String[] arr_s) {
                DJICameraX5BaseAbstraction.this = dJICameraX5BaseAbstraction0;
                this.lTI = arr_s;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("SSDClipFileName")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SSDClipFileName settingsDefinitions$SSDClipFileName0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DJIComponentManager.getInstance().dmC() != PlatformType.Inspire2) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMAND_NOT_SUPPORTED_BY_FIRMWARE);
            return;
        }
        if(settingsDefinitions$SSDClipFileName0 != null && settingsDefinitions$SSDClipFileName0.getClipID() <= 999 && settingsDefinitions$SSDClipFileName0.getClipID() >= 0 && settingsDefinitions$SSDClipFileName0.getReelID() <= 999 && settingsDefinitions$SSDClipFileName0.getReelID() >= 0) {
            if(settingsDefinitions$SSDClipFileName0.getEquipmentLabel().charAt(0) >= 65 && settingsDefinitions$SSDClipFileName0.getEquipmentLabel().charAt(0) <= 90) {
                DataCameraSetEquipInfo dataCameraSetEquipInfo0 = new DataCameraSetEquipInfo();
                dataCameraSetEquipInfo0.setReceiverId(this.dTr());
                dataCameraSetEquipInfo0.Wwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$SSDClipFileName0.getEquipmentLabel().charAt(0)).JJ(settingsDefinitions$SSDClipFileName0.getReelID()).JK(settingsDefinitions$SSDClipFileName0.getClipID());
                dataCameraSetEquipInfo0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
                return;
            }
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SSDColor settingsDefinitions$SSDColor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean bdN() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSZ() {
        return false;
    }

    private void dTW() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dTd() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isAdjustableApertureSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isAdjustableFocalPointSupported() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushRawParams dataCameraGetPushRawParams0) {
        if((dataCameraGetPushRawParams0.isGetted()) && (this.Gn(dataCameraGetPushRawParams0.getSenderId())) && (this.isSSDSupported()) && dataCameraGetPushRawParams0 != null) {
            SSDOperationState sSDOperationState0 = SSDOperationState.find(dataCameraGetPushRawParams0.getDiskStatusValue());
            boolean z = dataCameraGetPushRawParams0.isDiskConnected();
            if(!z) {
                sSDOperationState0 = SSDOperationState.NOT_FOUND;
            }
            SSDCapacity sSDCapacity0 = SSDCapacity.find(dataCameraGetPushRawParams0.getDiskCapacity());
            int v = dataCameraGetPushRawParams0.getDiskAvailableTime();
            long v1 = dataCameraGetPushRawParams0.getAvailableCapacity();
            int v2 = dataCameraGetPushRawParams0.getResolution();
            int v3 = dataCameraGetPushRawParams0.getFps();
            ResolutionAndFrameRate resolutionAndFrameRate0 = new ResolutionAndFrameRate(DJICameraEnumMappingUtil.mapProtocolToResolution(v2), DJICameraEnumMappingUtil.mapProtocolToFrameRate(v3));
            SSDLegacyColor settingsDefinitions$SSDLegacyColor0 = SSDLegacyColor.find(dataCameraGetPushRawParams0.getSSDDigitalFilter());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushRawParams0.getCurrentRawBurstCount()), this.AY("RAWPhotoBurstCount"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$SSDLegacyColor0, this.AY("SSDLegacyColor"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sSDOperationState0, this.AY("SSDOperationState"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("SSDIsConnected"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sSDCapacity0, this.AY("SSDTotalSpace"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), this.AY("SSDAvailableRecordingTimeInSeconds"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(v1), this.AY("SSDRemainingSpaceInMB"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0, this.AY("SSDVideoResolutionAndFrameRate"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SSDClipFileName(String.valueOf(dataCameraGetPushRawParams0.getEquipLabel()), dataCameraGetPushRawParams0.getRealName(), dataCameraGetPushRawParams0.getClipId()), this.AY("SSDClipFileName"));
            if(DJICameraEnumMappingUtil.getSDKLicenseFromRAWMode(dataCameraGetPushRawParams0.getRawMode()) == CameraSSDVideoLicense.LicenseKeyTypeCinemaDNG) {
                DJISDKCacheKey dJISDKCacheKey0 = this.AY("SSDColor");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SSDColor.RAW_COLOR, dJISDKCacheKey0);
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SSDColor.find(dataCameraGetPushRawParams0.getLooks()), this.AY("SSDColor"));
            }
            PurchasedResolution dataCameraGetPushRawParams$PurchasedResolution0 = dataCameraGetPushRawParams0.getPurchasedResolution();
            CameraSSDVideoLicense[] arr_cameraSSDVideoLicense = new CameraSSDVideoLicense[0];
            if((this instanceof DJICameraX7Abstraction)) {
                ArrayList arrayList0 = this.lTH;
                synchronized(arrayList0) {
                    this.lTH.clear();
                    if(dataCameraGetPushRawParams$PurchasedResolution0.isX7SupportCDNG) {
                        this.lTH.add(CameraSSDVideoLicense.LicenseKeyTypeCinemaDNG);
                    }
                    if(dataCameraGetPushRawParams$PurchasedResolution0.isX7SupportPRORES) {
                        this.lTH.add(CameraSSDVideoLicense.LicenseKeyTypeProRes422HQ);
                        this.lTH.add(CameraSSDVideoLicense.LicenseKeyTypeProRes4444XQ);
                    }
                }
            }
            else if((this instanceof DJICameraX5SAbstraction)) {
                ArrayList arrayList1 = this.lTH;
                synchronized(arrayList1) {
                    this.lTH.clear();
                    if((dataCameraGetPushRawParams$PurchasedResolution0.isX5SSupportCDNG) || (dataCameraGetPushRawParams$PurchasedResolution0.is3840x2160JpegLosslessSupported) || (dataCameraGetPushRawParams$PurchasedResolution0.is4096x2160JpegLosslessSupported) || (dataCameraGetPushRawParams$PurchasedResolution0.is5280x2160JpegLosslessSupported)) {
                        this.lTH.add(CameraSSDVideoLicense.LicenseKeyTypeCinemaDNG);
                    }
                    if((dataCameraGetPushRawParams$PurchasedResolution0.isX5SSupportPRORES) || (dataCameraGetPushRawParams$PurchasedResolution0.is3840x2160PRORES422HQSupported) || (dataCameraGetPushRawParams$PurchasedResolution0.is5280x2160PRORES422HQSupported)) {
                        this.lTH.add(CameraSSDVideoLicense.LicenseKeyTypeProRes422HQ);
                    }
                    if((dataCameraGetPushRawParams$PurchasedResolution0.isX5SSupportPRORES) || (dataCameraGetPushRawParams$PurchasedResolution0.is3840x2160PRORES444XQSupported)) {
                        this.lTH.add(CameraSSDVideoLicense.LicenseKeyTypeProRes4444XQ);
                    }
                }
            }
            if(this.lTH.size() > 0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTH.toArray(arr_cameraSSDVideoLicense), this.AY("SSDVideoLicenses"));
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_cameraSSDVideoLicense, this.AY("SSDVideoLicenses"));
            }
            this.dTW();
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }
}

