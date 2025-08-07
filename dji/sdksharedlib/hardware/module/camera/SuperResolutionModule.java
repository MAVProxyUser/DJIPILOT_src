package dji.sdksharedlib.hardware.module.camera;

import android.graphics.RectF;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.SuperResolutionStatus;
import dji.common.camera.SuperResolutionState.Builder;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetSuperResolutionStateInfo;
import dji.midware.data.model.P3.DataCameraSetSuperResArea;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class SuperResolutionModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    @Setter("SuperResolutionCaptureArea")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(rectF0 == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_ILLEGAL);
            return;
        }
        if(((FlatCameraMode)CacheHelper.Kkkkkkkkkkkkkkkkkk(this.componentIndex, "FlatCameraMode")) != FlatCameraMode.PHOTO_SUPER_RESOLUTION) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
            return;
        }
        if(!CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.componentIndex, "IsShootingPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.componentIndex, "IsShootingSuperResolutionPhoto"))) {
            DataCameraSetSuperResArea dataCameraSetSuperResArea0 = new DataCameraSetSuperResArea();
            dataCameraSetSuperResArea0.IIlllll(rectF0.left, rectF0.top);
            dataCameraSetSuperResArea0.IIllll(rectF0.right, rectF0.bottom);
            dataCameraSetSuperResArea0.setReceiverId(this.dTr());
            dataCameraSetSuperResArea0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final SuperResolutionModule mgl;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetSuperResolutionStateInfo dataCameraGetSuperResolutionStateInfo0) {
        if(dataCameraGetSuperResolutionStateInfo0 != null && (dataCameraGetSuperResolutionStateInfo0.isGetted()) && (this.Gn(dataCameraGetSuperResolutionStateInfo0.getSenderId()))) {
            boolean z = true;
            boolean z1 = dataCameraGetSuperResolutionStateInfo0.getStorageOverFlow() != 0;
            RectF rectF0 = new RectF(dataCameraGetSuperResolutionStateInfo0.getRealLeftTopPointX(), dataCameraGetSuperResolutionStateInfo0.getRealLeftTopPointY(), dataCameraGetSuperResolutionStateInfo0.getRealRightBottomX(), dataCameraGetSuperResolutionStateInfo0.getRealRightBottomY());
            RectF rectF1 = new RectF(dataCameraGetSuperResolutionStateInfo0.getMaxLeftTopPointX(), dataCameraGetSuperResolutionStateInfo0.getMaxLeftTopPointY(), dataCameraGetSuperResolutionStateInfo0.getMaxRightBottomX(), dataCameraGetSuperResolutionStateInfo0.getMaxRightBottomY());
            SuperResolutionStatus settingsDefinitions$SuperResolutionStatus0 = SuperResolutionStatus.find(dataCameraGetSuperResolutionStateInfo0.getStatus());
            Builder superResolutionState$Builder0 = new Builder();
            superResolutionState$Builder0.sessionId(dataCameraGetSuperResolutionStateInfo0.getSessionId()).captureColNum(dataCameraGetSuperResolutionStateInfo0.getCaptureMatrixColumnNum()).captureRowNum(dataCameraGetSuperResolutionStateInfo0.getCaptureMatrixRowNum()).isStorageOverFlow(z1).captureRemainingTime(dataCameraGetSuperResolutionStateInfo0.getCaptureRemainingTime()).progress(dataCameraGetSuperResolutionStateInfo0.getProgress()).zoomCapturedCount(dataCameraGetSuperResolutionStateInfo0.getZoomCapturedCount()).zoomTotalCount(dataCameraGetSuperResolutionStateInfo0.getZoomTotalCount()).wideCapturedCount(dataCameraGetSuperResolutionStateInfo0.getWideCapturedCount()).wideTotalCount(dataCameraGetSuperResolutionStateInfo0.getWideTotalCount()).captureArea(rectF0).maxArea(rectF1).status(settingsDefinitions$SuperResolutionStatus0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(superResolutionState$Builder0.build(), this.AY("SuperResolutionState"));
            if(settingsDefinitions$SuperResolutionStatus0 != SuperResolutionStatus.IN_PROGRESS) {
                z = false;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("IsShootingSuperResolutionPhoto"));
        }
    }
}

