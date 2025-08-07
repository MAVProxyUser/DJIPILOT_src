package dji.sdksharedlib.hardware.abstractions.camera.phantom;

import dji.common.camera.CameraUtils;
import dji.common.camera.MultispectralExposureState;
import dji.common.camera.MultispectralStoragePhotoSettings;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.camera.SettingsDefinitions.MultispectralDisplayMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.SpectrumBand;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraNDVIInformation;
import dji.midware.data.model.P3.DataCameraSetAELock;
import dji.midware.data.model.P3.DataCameraSetGetLiveViewType;
import dji.midware.data.model.P3.DataCameraSetGetStoragePhotoCameras;
import dji.midware.data.model.P3.DataCameraSetShutterSpeed;
import dji.midware.data.params.P3.InnerStoragePhotoSettings;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.liveview.CameraShutterSpeed;
import dji.midware.liveview.NDVIInformation;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICameraP4MAbstraction extends DJICameraPhantom4RTKAbstraction {
    private int lTk;
    private MultispectralExposureState[] lTl;

    public void Uuuuuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.2 implements DJIDataCallBack {
            final DJICameraP4MAbstraction lTn;
            final DataCameraSetGetLiveViewType lTo;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraSetGetLiveViewType dataCameraSetGetLiveViewType0) {
                DJICameraP4MAbstraction.this = dJICameraP4MAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lTo = dataCameraSetGetLiveViewType0;
                super();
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

    public void Uuuuuuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.1 implements DJIDataCallBack {
            final DataCameraSetGetStoragePhotoCameras lTm;
            final DJICameraP4MAbstraction lTn;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.1(DJICameraP4MAbstraction dJICameraP4MAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraSetGetStoragePhotoCameras dataCameraSetGetStoragePhotoCameras0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerStoragePhotoSettings innerStoragePhotoSettings0 = this.lTm.getStoragePhotoCamerasParam();
                MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0 = this.lTn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(innerStoragePhotoSettings0);
                CallbackUtils.onSuccess(this.val$callback, multispectralStoragePhotoSettings0);
            }
        }

    }

    @Setter("MultispectralAELock")
    public void Wwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraSetAELock dataCameraSetAELock0 = new DataCameraSetAELock();
        dataCameraSetAELock0.setReceiverId(this.lTk);
        dataCameraSetAELock0.qY(z).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraP4MAbstraction lTn;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.6 implements DJIDataCallBack {
            final DJICameraP4MAbstraction lTn;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.6(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraP4MAbstraction.this = dJICameraP4MAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.3 implements DJIDataCallBack {
            final DJICameraP4MAbstraction lTn;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.3(DJICameraP4MAbstraction dJICameraP4MAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MeteringMode settingsDefinitions$MeteringMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.5 implements DJIDataCallBack {
            final DJICameraP4MAbstraction lTn;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraP4MAbstraction.5(DJICameraP4MAbstraction dJICameraP4MAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("MultispectralShutterSpeed")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v4;
        int v3;
        int v2;
        int v1;
        ShutterSpeed[] arr_settingsDefinitions$ShutterSpeed = (ShutterSpeed[])CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "MultispectralShutterSpeedRange");
        boolean z = false;
        if(arr_settingsDefinitions$ShutterSpeed == null) {
            v1 = 1;
        }
        else {
            int v = 0;
            while(v < arr_settingsDefinitions$ShutterSpeed.length) {
                if(arr_settingsDefinitions$ShutterSpeed[v] != settingsDefinitions$ShutterSpeed0) {
                    ++v;
                    continue;
                }
                v1 = 1;
                goto label_13;
            }
            v1 = 0;
        }
    label_13:
        if(v1 == 0) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        if(!this.dTQ()) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
            }
            return;
        }
        int[] arr_v = CameraUtils.getShutterSpeedCmdData(settingsDefinitions$ShutterSpeed0);
        if(arr_v != null && arr_v.length == 3) {
            v2 = arr_v[0];
            v3 = arr_v[1];
            v4 = arr_v[2];
        }
        else {
            v4 = -1;
            v2 = -1;
            v3 = -1;
        }
        if(v2 != -1 && v3 != -1 && v4 != -1) {
            DataCameraSetShutterSpeed dataCameraSetShutterSpeed0 = new DataCameraSetShutterSpeed();
            dataCameraSetShutterSpeed0.setReceiverId(this.lTk);
            if(v2 == 1) {
                z = true;
            }
            dataCameraSetShutterSpeed0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(z, v3, v4).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraP4MAbstraction lTn;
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
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
        }
    }

    private ShutterSpeed Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraShutterSpeed cameraShutterSpeed0) {
    }

    public MultispectralStoragePhotoSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerStoragePhotoSettings innerStoragePhotoSettings0) {
    }

    public InnerStoragePhotoSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultispectralDisplayMode settingsDefinitions$MultispectralDisplayMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dRY() {
    }

    private boolean dTQ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4RTKAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4RTKAbstraction
    public String getDisplayName() {
        return "P4 Multispectral";
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraNDVIInformation dataCameraNDVIInformation0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode.find(dataCameraNDVIInformation0.dqz()), "MultispectralExposureMode");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(MeteringMode.find(dataCameraNDVIInformation0.getMeteringMode()), "MultispectralMeteringMode");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation.find(dataCameraNDVIInformation0.getExposureCompensation()), "MultispectralExposureCompensation");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraNDVIInformation0.dqB()), "MultispectralShutterSpeed");
        NDVIInformation[] arr_nDVIInformation = dataCameraNDVIInformation0.dqC();
        if(arr_nDVIInformation != null && arr_nDVIInformation.length > 0) {
            this.lTl = new MultispectralExposureState[arr_nDVIInformation.length];
            for(int v = 0; v < arr_nDVIInformation.length; ++v) {
                NDVIInformation nDVIInformation0 = arr_nDVIInformation[v];
                if(v == 0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(nDVIInformation0.dzs()), "MultispectralAELock");
                }
                MultispectralExposureState[] arr_multispectralExposureState = this.lTl;
                arr_multispectralExposureState[v] = new MultispectralExposureState(SpectrumBand.find(v), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nDVIInformation0.dqB()), ((float)nDVIInformation0.dzr().dzu()) + ((float)nDVIInformation0.dzr().dzt()) / 16.0f);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTl, "MultispectralExposureStates");
        }
    }
}

