package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.ThermalCustomExternalSceneSettingsProfile;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.SettingsDefinitions.ThermalROI;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.DJIParamMinMaxCapability;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.data.model.P3.DataCameraSetDisplayModeOfXT2;
import dji.midware.data.model.P3.DataCameraTauExterParams.ExterParamId;
import dji.midware.data.model.P3.DataCameraTauExterParams;
import dji.midware.data.model.P3.DataCameraTauParamIsothermValue;
import dji.midware.data.model.P3.DataCameraTauParamer.ParamCmd;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization.CameraState;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class ThermalParamsSettingsModule extends BaseCameraModule {
    private static final String TAG;
    private static int lTO;

    static {
    }

    public void IIl(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("DualFeedHorizontalAlignmentOffset")
    public void IIll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJIParamMinMaxCapability dJIParamMinMaxCapability0 = (DJIParamMinMaxCapability)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.componentIndex, this.lIJ, "DualFeedHorizontalAlignmentOffsetRange");
        if(v >= dJIParamMinMaxCapability0.getMin().intValue() && v <= dJIParamMinMaxCapability0.getMax().intValue()) {
            DataCameraSetDisplayModeOfXT2 dataCameraSetDisplayModeOfXT20 = DataCameraSetDisplayModeOfXT2.getInstance();
            dataCameraSetDisplayModeOfXT20.JG(v);
            dataCameraSetDisplayModeOfXT20.setReceiverId(this.dTr());
            dataCameraSetDisplayModeOfXT20.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
    }

    public void IIlll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("ThermalIsothermMiddleValue")
    public void Www(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataCameraGetPushTauParam.getInstance().getIsothermUnit(this.getExpectedSenderIdByIndex()) == 0 && (v < 0 || v > 100)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(DataCameraGetPushTauParam.getInstance().getIsothermUnit(this.getExpectedSenderIdByIndex()) == 1 && (v < -40 || v > 1000)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(v >= DataCameraGetPushTauParam.getInstance().getIsothermLower(this.getExpectedSenderIdByIndex()) && v <= DataCameraGetPushTauParam.getInstance().getIsothermUpper(this.getExpectedSenderIdByIndex())) {
            DataCameraTauParamIsothermValue dataCameraTauParamIsothermValue0 = new DataCameraTauParamIsothermValue();
            dataCameraTauParamIsothermValue0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamCmd.ISOTHERM_MIDDLE).Wwwwwwwwwwwwwwww(((short)v)).rH(false);
            dataCameraTauParamIsothermValue0.setReceiverId(this.dTr());
            dataCameraTauParamIsothermValue0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
    }

    public void Wwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.7 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.7(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.6 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.6(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.5 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.5(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.4 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.4(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.8 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                ThermalParamsSettingsModule.this = thermalParamsSettingsModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.9 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.9(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                ThermalParamsSettingsModule.this = thermalParamsSettingsModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("ThermalIsothermUpperValue")
    public void Wwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataCameraGetPushTauParam.getInstance().getIsothermUnit(this.getExpectedSenderIdByIndex()) == 0) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(v < DataCameraGetPushTauParam.getInstance().getIsothermLower(this.getExpectedSenderIdByIndex())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        DataCameraTauParamIsothermValue dataCameraTauParamIsothermValue0 = new DataCameraTauParamIsothermValue();
        dataCameraTauParamIsothermValue0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamCmd.ISOTHERM_UPPER).Wwwwwwwwwwwwwwww(((short)v)).rH(false);
        dataCameraTauParamIsothermValue0.setReceiverId(this.dTr());
        dataCameraTauParamIsothermValue0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.21 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.21(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("ThermalWindowTemperature")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.componentIndex, this.lIJ, "ThermalIsFFCModeSupported"))) {
            int v = (short)(((int)(f * ((float)ThermalParamsSettingsModule.lTO))));
            if(v < -5000) {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_INVALID);
                return;
            }
            DataCameraTauExterParams dataCameraTauExterParams0 = new DataCameraTauExterParams();
            dataCameraTauExterParams0.setReceiverId(this.dTr());
            dataCameraTauExterParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExterParamId.WINDOW_TEMP, ((short)v));
            dataCameraTauExterParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final ThermalParamsSettingsModule mgq;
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
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.19 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.19(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Setter("ThermalWindowReflection")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.componentIndex, this.lIJ, "ThermalIsFFCModeSupported"))) {
            int v = (short)(((int)(f * ((float)ThermalParamsSettingsModule.lTO))));
            if(v >= 0 && v <= DataCameraGetPushTauParam.getInstance().getWindowTransmission(this.getExpectedSenderIdByIndex())) {
                DataCameraTauExterParams dataCameraTauExterParams0 = new DataCameraTauExterParams();
                dataCameraTauExterParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExterParamId.WINDOW_REFLECTION, ((short)v));
                dataCameraTauExterParams0.setReceiverId(this.dTr());
                dataCameraTauExterParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                    final ThermalParamsSettingsModule mgq;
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
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_INVALID);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.17 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.17(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.16 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.16(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.15 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.15(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode settingsDefinitions$DisplayMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PIPPosition settingsDefinitions$PIPPosition0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.14 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.14(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.13 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.13(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalDigitalZoomFactor settingsDefinitions$ThermalDigitalZoomFactor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.12 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.12(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalGainMode settingsDefinitions$ThermalGainMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.11 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.11(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.10 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.10(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                ThermalParamsSettingsModule.this = thermalParamsSettingsModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalPalette settingsDefinitions$ThermalPalette0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.2 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.2(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalROI settingsDefinitions$ThermalROI0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.1 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                ThermalParamsSettingsModule.this = thermalParamsSettingsModule0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.3 implements DJIDataCallBack {
            final ThermalParamsSettingsModule mgq;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.3(ThermalParamsSettingsModule thermalParamsSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CameraState dataSingleSendAppStateForStabilization$CameraState0) {
    }

    public void Xxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    class dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule.22 {
        static final int[] jOV;

        static {
        }
    }

}

