package dji.sdksharedlib.hardware.abstractions.camera;

import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import com.dji.frame.util.MD5;
import dji.common.camera.CameraParamRangeManager;
import dji.common.camera.CameraUtils;
import dji.common.camera.ExposureSettings;
import dji.common.camera.FocusAssistantSettings;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CustomSettingsProfile;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.ExposureState;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.camera.SettingsDefinitions.Orientation;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder;
import dji.common.camera.SettingsDefinitions.PictureStylePreset;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.VideoFileCompressionStandard;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoFov;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.camera.SettingsDefinitions.WhiteBalancePreset;
import dji.common.camera.SettingsDefinitions.ZoomDirection;
import dji.common.camera.WatermarkDisplayContentSettings;
import dji.common.camera.WatermarkSettings;
import dji.common.camera.WhiteBalance;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.flightcontroller.DJIMultiLEDControlMode;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.util.CallbackUtils;
import dji.common.util.DJICameraEnumMappingUtil;
import dji.common.util.DJIParamMinMaxCapability;
import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataBaseCameraGetting;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataCameraGetAudio;
import dji.midware.data.model.P3.DataCameraGetForeArmLed;
import dji.midware.data.model.P3.DataCameraGetPushChart;
import dji.midware.data.model.P3.DataCameraGetPushChartInfo;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetQuickPlayBack;
import dji.midware.data.model.P3.DataCameraGetRecordFan;
import dji.midware.data.model.P3.DataCameraGetShotInfo;
import dji.midware.data.model.P3.DataCameraGetVOutParams;
import dji.midware.data.model.P3.DataCameraGetVideoCaption;
import dji.midware.data.model.P3.DataCameraGetVideoFormat;
import dji.midware.data.model.P3.DataCameraSaveParams.USER;
import dji.midware.data.model.P3.DataCameraSaveParams;
import dji.midware.data.model.P3.DataCameraSetFocusArea;
import dji.midware.data.model.P3.DataCameraSetFocusDistance;
import dji.midware.data.model.P3.DataCameraSetFocusParam.ZoomMode;
import dji.midware.data.model.P3.DataCameraSetFocusParam;
import dji.midware.data.model.P3.DataCameraSetOpticsZoomMode.ZoomSpeed;
import dji.midware.data.model.P3.DataCameraSetPhoto.TYPE;
import dji.midware.data.model.P3.DataCameraSetVOutParams.LCDFormat;
import dji.midware.data.model.P3.DataCameraSetVOutParams;
import dji.midware.data.model.P3.DataCameraWatermark;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraParams;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl.PseudoCameraCmd;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.data.model.P3.DataOsdGetMicGain;
import dji.midware.data.model.P3.DataOsdSetMicGain;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization.CameraState;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.util.BytesUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICameraBaseAbstraction extends DJICameraAbstraction {
    private static final String TAG;
    protected boolean isLensMounted;
    protected int lRP;
    protected int lRQ;
    protected ZoomSpeed lRR;
    protected int lRS;
    protected int lRT;
    protected static final int lRU;

    public int Gm(int v) {
        return v;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    @Getter("FirmwareVersion")
    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.CAMERA);
        dataCommonGetVersion0.setDeviceModel(this.dTr());
        dataCommonGetVersion0.startForce(new DJIDataCallBack(dataCommonGetVersion0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void OO0(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.8 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetVideoFormat lSl;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.8(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetVideoFormat dataCameraGetVideoFormat0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void OO00(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.5 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataBaseCameraGetting lRX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.5(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataBaseCameraGetting dataBaseCameraGetting0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lRX = dataBaseCameraGetting0;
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

    public void Ooooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.81 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraWatermark lSj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.81(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraWatermark dataCameraWatermark0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSj = dataCameraWatermark0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.lSj.drl();
                CallbackUtils.onSuccess(this.val$callback, s);
            }
        }

    }

    @Getter("WatermarkDisplayContentSettings")
    public void Oooooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraWatermark dataCameraWatermark0 = new DataCameraWatermark();
        DataCameraWatermark dataCameraWatermark1 = dataCameraWatermark0.rI(true);
        int v = this.dTr();
        dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.79 dJICameraBaseAbstraction$790 = new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataCameraWatermark0) {
            final DJICameraBaseAbstraction lRV;
            final DataCameraWatermark lSj;
            final InnerCallback val$callback;

            {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSj = dataCameraWatermark0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        };
        ((DataCameraWatermark)dataCameraWatermark1.Lf(this.dTE()).setReceiverId(v, DataCameraWatermark.class)).start(dJICameraBaseAbstraction$790);
    }

    public void Ooooooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.77 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraWatermark lSj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.77(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraWatermark dataCameraWatermark0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void QQOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.43 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetRecordFan lSc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.43(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetRecordFan dataCameraGetRecordFan0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.41 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataOsdGetMicGain lSb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.41(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataOsdGetMicGain dataOsdGetMicGain0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.39 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetAudio lSa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.39(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetAudio dataCameraGetAudio0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSa = dataCameraGetAudio0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.36 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetVideoCaption lRZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.36(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetVideoCaption dataCameraGetVideoCaption0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQOOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.34 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetPushChart lRY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.34(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetPushChart dataCameraGetPushChart0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQOOOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.33 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.33(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.val$callback != null) {
                    int v = DataCameraGetQuickPlayBack.getInstance().getTime();
                    this.val$callback.onSuccess(Integer.valueOf(v));
                }
            }
        }

    }

    public void QQOOOOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.31 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.31(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void QQOOOOOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.26 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataBaseCameraGetting lRX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.26(DataBaseCameraGetting dataBaseCameraGetting0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.lRX = dataBaseCameraGetting0;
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

    public void Ss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.74 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.74(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    @Getter("Hue")
    public void Sss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataBaseCameraGetting dataBaseCameraGetting0 = new DataBaseCameraGetting();
        dataBaseCameraGetting0.setCmdId("Tonal");
        dataBaseCameraGetting0.setReceiverId(this.dTr());
        dataBaseCameraGetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataBaseCameraGetting0) {
            final DJICameraBaseAbstraction lRV;
            final DataBaseCameraGetting lRX;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.val$callback != null) {
                    int v = BytesUtil.getByte(this.lRX.getValue());
                    this.val$callback.onSuccess(Integer.valueOf(v));
                }
            }
        });
    }

    public void Ssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.69 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.69(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    public void Sssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.68 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.68(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Ssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.66 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetShotInfo lSh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.66(DJICameraBaseAbstraction dJICameraBaseAbstraction0, DataCameraGetShotInfo dataCameraGetShotInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Sssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Ssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.57 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.57(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Sssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.54 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetForeArmLed lSe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.54(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetForeArmLed dataCameraGetForeArmLed0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSe = dataCameraGetForeArmLed0;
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

    public void Ssssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.49 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final DataCameraGetVOutParams lSd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.49(DataCameraGetVOutParams dataCameraGetVOutParams0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.lSd = dataCameraGetVOutParams0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                int v = DJICameraBaseAbstraction.this.getExpectedSenderIdByIndex();
                if(this.lSd.getLCDFormat(v) != LCDFormat.R1920x1080_FPS30) {
                    int v1 = DJICameraBaseAbstraction.this.getExpectedSenderIdByIndex();
                    if(this.lSd.getLCDFormat(v1) != LCDFormat.HD_FORMAT) {
                        this.val$callback.onSuccess(Boolean.valueOf(false));
                        return;
                    }
                }
                this.val$callback.onSuccess(Boolean.valueOf(true));
            }
        }

    }

    public void Sssssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.47 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.47(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    protected boolean Tl(int v) {
    }

    private int Tm(int v) {
    }

    protected boolean Tn(int v) {
    }

    protected boolean To(int v) {
    }

    private int Tp(int v) {
    }

    public void Wwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.71 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.71(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        ((DataCameraSetFocusDistance)DataCameraSetFocusDistance.getInstance().JQ(v).setReceiverId(this.dTr(), DataCameraSetFocusDistance.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("OpticalZoomFocalLength")
    public void Wwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.isOpticalZoomSupported()) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_UNSUPPORTED);
            }
            return;
        }
        if(!this.To(v)) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, CameraState.ZOOM_IN);
        this.Wwwwwwwwwwwwwwww(v, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void Wwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.63 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.63(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.75 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.75(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("AudioGain")
    public void Wwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dTd()) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_UNSUPPORTED);
            }
            return;
        }
        if(v >= 0 && v <= 100) {
            DataOsdSetMicGain dataOsdSetMicGain0 = DataOsdSetMicGain.getInstance();
            dataOsdSetMicGain0.setReceiverId(this.dTr());
            dataOsdSetMicGain0.OC(v).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraBaseAbstraction lRV;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                    }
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

    public void Wwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.51 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.51(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    @Setter("DigitalZoomFactor")
    public void Wwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dTb()) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_UNSUPPORTED);
            }
            return;
        }
        DJIError dJIError0 = this.cXS();
        if(dJIError0 != null) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(dJIError0);
            }
            return;
        }
        if(!this.dt(f)) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, CameraState.ZOOM_IN);
        DataCameraSetFocusParam dataCameraSetFocusParam0 = DataCameraSetFocusParam.getInstance();
        dataCameraSetFocusParam0.setReceiverId(this.dTr());
        dataCameraSetFocusParam0.ri(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomMode.POSITION).cV(f);
        dataCameraSetFocusParam0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.32 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.32(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.50 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.50(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.23 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.23(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("HDLiveViewEnabled")
    public void Wwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dTD()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
            return;
        }
        DataCameraSetVOutParams dataCameraSetVOutParams0 = new DataCameraSetVOutParams();
        dataCameraSetVOutParams0.setReceiverId(this.dTr());
        dataCameraSetVOutParams0.rC(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((z ? LCDFormat.HD_FORMAT : LCDFormat.AUTO_NO_GLASS_CONNECTED)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.22 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.22(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.42 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.42(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
        if(!this.dTl() && settingsDefinitions$CameraMode0 == CameraMode.BROADCAST) {
            return false;
        }
        return !this.isPlaybackSupported() && settingsDefinitions$CameraMode0 == CameraMode.PLAYBACK ? false : (this.isMediaDownloadModeSupported()) || settingsDefinitions$CameraMode0 != CameraMode.MEDIA_DOWNLOAD;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.21 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.21(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.38 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.38(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.1 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.1(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.35 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.35(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.82 implements DJIDataCallBack {
            final DJIDataCallBack jkz;
            final DJICameraBaseAbstraction lRV;
            final DataCameraWatermark lSj;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.82(DJICameraBaseAbstraction dJICameraBaseAbstraction0, DJIDataCallBack dJIDataCallBack0, DataCameraWatermark dataCameraWatermark0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.29 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.29(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.80 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final String lSm;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.80(DJICameraBaseAbstraction dJICameraBaseAbstraction0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.73 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.73(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetPhoto$TYPE0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction dJICameraBaseAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction dJICameraBaseAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction dJICameraBaseAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction dJICameraBaseAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        dJICameraBaseAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    public File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, String s) {
        DJILogHelper dJILogHelper0;
        FileOutputStream fileOutputStream1;
        File file0 = new File(s);
        if(file0.exists()) {
            file0.delete();
        }
        FileOutputStream fileOutputStream0 = null;
        try {
            file0.createNewFile();
            fileOutputStream1 = new FileOutputStream(file0);
            goto label_11;
        }
        catch(FileNotFoundException fileNotFoundException0) {
            goto label_17;
        }
        catch(IOException iOException0) {
            goto label_29;
            try {
            label_11:
                bitmap0.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream1);
                fileOutputStream1.flush();
                goto label_53;
            }
            catch(FileNotFoundException fileNotFoundException0) {
                fileOutputStream0 = fileOutputStream1;
                try {
                label_17:
                    DJILogHelper.getInstance().LOGE("DJISDKCacheBaseCameraAbstraction", "saveBitmap: " + fileNotFoundException0);
                }
                catch(Throwable throwable0) {
                    goto label_45;
                }
                if(fileOutputStream0 == null) {
                    return file0;
                }
                try {
                    fileOutputStream0.close();
                    return file0;
                }
                catch(IOException iOException1) {
                }
                dJILogHelper0 = DJILogHelper.getInstance();
                dJILogHelper0.LOGE("DJISDKCacheBaseCameraAbstraction", "saveBitmap: finally: " + iOException1);
                return file0;
            }
            catch(IOException iOException0) {
                fileOutputStream0 = fileOutputStream1;
                try {
                label_29:
                    DJILogHelper.getInstance().LOGE("DJISDKCacheBaseCameraAbstraction", "saveBitmap: " + iOException0);
                }
                catch(Throwable throwable0) {
                    goto label_45;
                }
                if(fileOutputStream0 != null) {
                    try {
                        fileOutputStream0.close();
                    }
                    catch(IOException iOException1) {
                        dJILogHelper0 = DJILogHelper.getInstance();
                        dJILogHelper0.LOGE("DJISDKCacheBaseCameraAbstraction", "saveBitmap: finally: " + iOException1);
                    }
                    return file0;
                }
                return file0;
            }
            catch(Throwable throwable0) {
                fileOutputStream0 = fileOutputStream1;
            }
        }
        catch(Throwable throwable0) {
        }
    label_45:
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.close();
            }
            catch(IOException iOException2) {
                DJILogHelper.getInstance().LOGE("DJISDKCacheBaseCameraAbstraction", "saveBitmap: finally: " + iOException2);
            }
        }
        throw throwable0;
        try {
        label_53:
            fileOutputStream1.close();
            return file0;
        }
        catch(IOException iOException1) {
        }
        dJILogHelper0 = DJILogHelper.getInstance();
        dJILogHelper0.LOGE("DJISDKCacheBaseCameraAbstraction", "saveBitmap: finally: " + iOException1);
        return file0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.2 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, int[] arr_v) {
        int v1 = settingsDefinitions$PhotoTimeIntervalSettings0 == null ? 0 : settingsDefinitions$PhotoTimeIntervalSettings0.getTimeIntervalInSeconds();
        if(arr_v != null && arr_v.length != 0) {
            int v2 = arr_v[0];
            Arrays.sort(arr_v);
            for(int v = 0; v < arr_v.length; ++v) {
                int v3 = arr_v[v];
                if(v3 >= v1) {
                    return v3;
                }
            }
            return v2;
        }
        return 5;
    }

    private FocusMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction dJICameraBaseAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v) {
    }

    protected PhotoPanoramaMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    @Setter("FocusTarget")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraSetFocusArea dataCameraSetFocusArea0 = DataCameraSetFocusArea.getInstance();
        dataCameraSetFocusArea0.setReceiverId(this.dTr());
        dataCameraSetFocusArea0.cQ(pointF0.x).cR(pointF0.y).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.64 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.64(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.60 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.60(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.10 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.10(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.13 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.13(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalance whiteBalance0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.17 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.17(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.59 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.59(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(settingsDefinitions$ShootPhotoMode0 == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return false;
        }
        if(!this.isTimeLapseSupported() && settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.TIME_LAPSE) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return false;
        }
        if(!this.dTe() && settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.HDR) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return false;
        }
        if(!this.dSW() && settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.RAW_BURST) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return false;
        }
        if(!this.dSV() && settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.SHALLOW_FOCUS) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return false;
        }
        if(!this.dSU() && settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.PANORAMA) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return false;
        }
        return true;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction dJICameraBaseAbstraction0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.55 implements Runnable {
            final String cbu;
            final DJICameraBaseAbstraction lRV;
            final Bitmap lSf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.55(DJICameraBaseAbstraction dJICameraBaseAbstraction0, Bitmap bitmap0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction dJICameraBaseAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, int[] arr_v) {
    }

    protected ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    protected ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.25 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.25(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusAssistantSettings focusAssistantSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.62 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.62(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeLapseSettings photoTimeLapseSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.45 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.45(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.6 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.6(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.20 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.20(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.65 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.65(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("CameraColor")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(settingsDefinitions$CameraColor0 == CameraColor.TRUE_COLOR && !this.dTC()) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        if(settingsDefinitions$CameraColor0 == CameraColor.PORTRAIT && !this.dTB()) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        if(settingsDefinitions$CameraColor0 == CameraColor.UNKNOWN) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        if(this.lRu != null) {
            CameraColor[] arr_settingsDefinitions$CameraColor = this.lRu;
            int v = 0;
            for(int v1 = 0; v1 < arr_settingsDefinitions$CameraColor.length; ++v1) {
                if(settingsDefinitions$CameraColor0 == arr_settingsDefinitions$CameraColor[v1]) {
                    v = 1;
                    break;
                }
            }
            if(v == 0) {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
                return;
            }
            int v2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraColor0);
            if(v2 == -2) {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
                return;
            }
            DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
            dataBaseCameraSetting0.xK("DigitalFilter");
            if(v2 == -1) {
                v2 = settingsDefinitions$CameraColor0.value();
            }
            dataBaseCameraSetting0.Ja(v2);
            dataBaseCameraSetting0.setReceiverId(this.dTr());
            dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraBaseAbstraction lRV;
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
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.PARAMETERS_SET_FAILED);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.19 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.19(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.14 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.14(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileIndexMode settingsDefinitions$FileIndexMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.4 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.4(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO settingsDefinitions$ISO0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.15 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.15(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MeteringMode settingsDefinitions$MeteringMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.18 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.18(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAEBCount settingsDefinitions$PhotoAEBCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.30 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.30(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("PhotoBurstCount")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoBurstCount0)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
        dataBaseCameraSetting0.xK("Continuous");
        dataBaseCameraSetting0.Ja(settingsDefinitions$PhotoBurstCount0.value());
        dataBaseCameraSetting0.setReceiverId(this.dTr());
        dataBaseCameraSetting0.cv(0, 1);
        dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Setter("PhotoFileFormat")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v;
        if(settingsDefinitions$PhotoFileFormat0 == PhotoFileFormat.UNKNOWN) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        PhotoFileFormat[] arr_settingsDefinitions$PhotoFileFormat = (PhotoFileFormat[])CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "PhotoFileFormatRange");
        if(arr_settingsDefinitions$PhotoFileFormat == null) {
            v = 1;
        }
        else {
            v = 0;
            int v1 = 0;
            while(v1 < arr_settingsDefinitions$PhotoFileFormat.length) {
                if(arr_settingsDefinitions$PhotoFileFormat[v1] != settingsDefinitions$PhotoFileFormat0) {
                    ++v1;
                    continue;
                }
                v = 1;
                break;
            }
        }
        if(v == 0) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0 = (PhotoTimeIntervalSettings)CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "PhotoTimeIntervalSettings");
        int[] arr_v = CameraParamRangeManager.getIntervalTimeRange(settingsDefinitions$PhotoFileFormat0, CameraUtils.getCameraType(this.index));
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoTimeIntervalSettings0, arr_v)) {
            int v2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoTimeIntervalSettings0, arr_v);
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("PhotoTimeIntervalSettings", (settingsDefinitions$PhotoTimeIntervalSettings0 == null ? new PhotoTimeIntervalSettings(1, v2) : new PhotoTimeIntervalSettings(settingsDefinitions$PhotoTimeIntervalSettings0.getCaptureCount(), v2)), new DJISetCallback(settingsDefinitions$PhotoFileFormat0, dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraBaseAbstraction lRV;
                final PhotoFileFormat lRW;
                final InnerCallback val$callback;

                {
                    DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                    this.lRW = settingsDefinitions$PhotoFileFormat0;
                    this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                    super();
                }

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onFails(DJIError dJIError0) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onFails(dJIError0);
                    }
                }

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onSuccess() {
                }
            });
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Setter("PhotoPanoramaMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.Tl(settingsDefinitions$PhotoPanoramaMode0.value())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMAND_NOT_SUPPORTED_BY_FIRMWARE);
            return;
        }
        DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0 = new DataEyeSetPseudoCameraControl();
        dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.3 dJICameraBaseAbstraction$30 = new DJIDataCallBack(dataEyeSetPseudoCameraControl0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        };
        dataEyeSetPseudoCameraControl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PseudoCameraCmd.find(settingsDefinitions$PhotoPanoramaMode0.value())).start(dJICameraBaseAbstraction$30);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureStylePreset settingsDefinitions$PictureStylePreset0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.24 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.24(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.16 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.16(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.52 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.52(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFov settingsDefinitions$VideoFov0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.7 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.7(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Setter("VideoStandard")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStandard settingsDefinitions$VideoStandard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!ServiceManager.getInstance().isConnected()) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.NOT_CONNECTED);
            return;
        }
        if(settingsDefinitions$VideoStandard0 == VideoStandard.UNKNOWN) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_PARAM_ILLEGAL);
            return;
        }
        DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
        dataBaseCameraSetting0.xK("Standard");
        dataBaseCameraSetting0.setReceiverId(this.dTr());
        dataBaseCameraSetting0.Ja(settingsDefinitions$VideoStandard0.value());
        dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, settingsDefinitions$VideoStandard0) {
            final DJICameraBaseAbstraction lRV;
            final VideoStandard lSo;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkDisplayContentSettings watermarkDisplayContentSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.78 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final WatermarkDisplayContentSettings lSk;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.78(DJICameraBaseAbstraction dJICameraBaseAbstraction0, WatermarkDisplayContentSettings watermarkDisplayContentSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkSettings watermarkSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.76 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final WatermarkSettings lSi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.76(DJICameraBaseAbstraction dJICameraBaseAbstraction0, WatermarkSettings watermarkSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ((DataCameraWatermark)object0).setReceiverId(this.lRV.dTr());
                DataCameraWatermark dataCameraWatermark0 = ((DataCameraWatermark)object0).rI(false);
                boolean z = this.lSi.isEnabledForPhotos();
                boolean z1 = this.lSi.isEnabledForVideos();
                boolean z2 = this.lSi.isEnabledForLiveView();
                DJIDataCallBack dJIDataCallBack0 = CallbackUtils.defaultCB(this.val$callback, DJICameraError.class);
                dataCameraWatermark0.Lf(this.lRV.dTE()).rJ(z).rK(z1).rL(z2).start(dJIDataCallBack0);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiLEDControlMode dJIMultiLEDControlMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.53 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.53(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings lEDsSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("StreamQuality")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LCDFormat dataCameraSetVOutParams$LCDFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        ((DataCameraSetVOutParams)new DataCameraSetVOutParams().KE(DJICameraEnumMappingUtil.mapSecondOutputFormatToProtocol(dataCameraSetVOutParams$LCDFormat0)).setReceiverId(this.dTr(), DataCameraSetVOutParams.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Action("SaveSettingsToProfile")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0) {
        if(CustomSettingsProfile.UNKNOWN == settingsDefinitions$CustomSettingsProfile0) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        DataCameraSaveParams dataCameraSaveParams0 = DataCameraSaveParams.getInstance();
        dataCameraSaveParams0.setReceiverId(this.dTr());
        dataCameraSaveParams0.setMode(USER.find(settingsDefinitions$CustomSettingsProfile0.value()));
        dataCameraSaveParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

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
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, String s) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.56 implements Runnable {
            final String cbu;
            final DJICameraBaseAbstraction lRV;
            final Orientation lSg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.56(Orientation settingsDefinitions$Orientation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
                DJICameraBaseAbstraction.this = dJICameraBaseAbstraction0;
                this.lSg = settingsDefinitions$Orientation0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.cbu = s;
                super();
            }

            @Override
            public void run() {
                boolean z = true;
                Boolean boolean0 = Boolean.valueOf(true);
                DJISDKCacheKey dJISDKCacheKey0 = DJICameraBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction.this, "IsShootingPhoto");
                DJICameraBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction.this, boolean0, dJISDKCacheKey0);
                DJISDKCacheKey dJISDKCacheKey1 = DJICameraBaseAbstraction.this.AY("IsStoringPhoto");
                DJICameraBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction.this, boolean0, dJISDKCacheKey1);
                DJIVideoDecoder dJIVideoDecoder0 = ServiceManager.getInstance().dpM();
                Boolean boolean1 = Boolean.valueOf(false);
                if(this.lSg != Orientation.PORTRAIT) {
                    z = false;
                }
                Bitmap bitmap0 = dJIVideoDecoder0.getBitmap(z);
                if(bitmap0 == null) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_EXECUTION_FAILED);
                    }
                }
                else {
                    File file0 = DJICameraBaseAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0, this.cbu + "/screen_" + MD5.ct(("0_" + System.currentTimeMillis() + "_" + bitmap0.getByteCount())) + "_" + System.currentTimeMillis() + ".jpg");
                    bitmap0.recycle();
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback1 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback1 != null) {
                        if(file0 == null) {
                            dJISDKCacheHWAbstraction$InnerCallback1.onFails(DJIError.COMMON_EXECUTION_FAILED);
                        }
                        else {
                            dJISDKCacheHWAbstraction$InnerCallback1.onSuccess(file0);
                        }
                    }
                }
                DJISDKCacheKey dJISDKCacheKey2 = DJICameraBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction.this, "IsStoringPhoto");
                DJICameraBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction.this, boolean1, dJISDKCacheKey2);
                DJISDKCacheKey dJISDKCacheKey3 = DJICameraBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction.this, "IsShootingPhoto");
                DJICameraBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraBaseAbstraction.this, boolean1, dJISDKCacheKey3);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ZoomDirection settingsDefinitions$ZoomDirection0, dji.common.camera.SettingsDefinitions.ZoomSpeed settingsDefinitions$ZoomSpeed0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.67 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.67(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.28 implements DJIDataCallBack {
            final DJICameraBaseAbstraction lRV;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.28(DJICameraBaseAbstraction dJICameraBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0, int v) {
    }

    private boolean cXQ() {
        return this.jqr == CameraType.DJICameraTypeFC550;
    }

    private boolean cXR() {
    }

    public DJIError cXS() {
    }

    protected boolean dTA() {
        return this.lRR != null;
    }

    protected boolean dTB() {
    }

    protected boolean dTC() {
    }

    protected boolean dTD() {
    }

    protected int dTE() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected boolean dTd() {
    }

    protected void dTv() {
    }

    protected int dTw() {
        return 12;
    }

    protected int dTx() {
    }

    protected boolean dTy() {
    }

    protected boolean dTz() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void dej() {
    }

    protected boolean dj(int v, int v1) {
    }

    protected boolean dt(float f) {
        return ((double)f) >= 1.0 && ((double)f) <= 2.0;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected boolean isOpticalZoomSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected boolean isPhotoQuickViewSupported() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushChartInfo dataCameraGetPushChartInfo0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
        if(dataCameraGetPushShotParams0 != null && (dataCameraGetPushShotParams0.isGetted()) && (this.Gn(dataCameraGetPushShotParams0.getSenderId()))) {
            int v = dataCameraGetPushShotParams0.getRelISO();
            ExposureCompensation settingsDefinitions$ExposureCompensation0 = CameraUtils.getRealCameraExposureCompensation(dataCameraGetPushShotParams0.getRelExposureCompensation(), this.getExpectedSenderIdByIndex());
            Aperture settingsDefinitions$Aperture0 = Aperture.find(dataCameraGetPushShotParams0.getRealApertureSize());
            ShutterSpeed settingsDefinitions$ShutterSpeed0 = CameraUtils.getRealShutterSpeed(dataCameraGetPushShotParams0.isRelReciprocal(), dataCameraGetPushShotParams0.getRelShutter(), dataCameraGetPushShotParams0.getRelShutterSpeedDecimal());
            ExposureSettings exposureSettings0 = new ExposureSettings(settingsDefinitions$Aperture0, settingsDefinitions$ShutterSpeed0, v, settingsDefinitions$ExposureCompensation0);
            ISO settingsDefinitions$ISO0 = ISO.find(dataCameraGetPushShotParams0.getISO());
            DJIParamMinMaxCapability dJIParamMinMaxCapability0 = new DJIParamMinMaxCapability(true, dataCameraGetPushShotParams0.getMinIso(), dataCameraGetPushShotParams0.getMaxIso());
            ExposureCompensation settingsDefinitions$ExposureCompensation1 = CameraUtils.getRealCameraExposureCompensation(dataCameraGetPushShotParams0.getExposureCompensation(), this.getExpectedSenderIdByIndex());
            Aperture settingsDefinitions$Aperture1 = Aperture.find(dataCameraGetPushShotParams0.getApertureSize());
            ShutterSpeed settingsDefinitions$ShutterSpeed1 = CameraUtils.getRealShutterSpeed(dataCameraGetPushShotParams0.isReciprocal(), dataCameraGetPushShotParams0.getShutter(), dataCameraGetPushShotParams0.getShutterSpeedDecimal());
            VideoStandard settingsDefinitions$VideoStandard0 = VideoStandard.find(dataCameraGetPushShotParams0.getVideoStandard());
            boolean z = dataCameraGetPushShotParams0.isAELock();
            PhotoFileFormat settingsDefinitions$PhotoFileFormat0 = PhotoFileFormat.find(dataCameraGetPushShotParams0.getImageFormat());
            PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0 = new PhotoTimeIntervalSettings(dataCameraGetPushShotParams0.getTimeParamsNum(), dataCameraGetPushShotParams0.getTimeParamsPeriod());
            ExposureMode settingsDefinitions$ExposureMode0 = ExposureMode.find(dataCameraGetPushShotParams0.getExposureMode().value());
            ExposureState settingsDefinitions$ExposureState0 = ExposureState.find(dataCameraGetPushShotParams0.getExposureStatus());
            ResolutionAndFrameRate resolutionAndFrameRate0 = DJICameraEnumMappingUtil.wrapResolutionAndFrameRate(dataCameraGetPushShotParams0.getVideoFormat(new int[0]), dataCameraGetPushShotParams0.getVideoFps(), dataCameraGetPushShotParams0.getVideoFov());
            VideoFileFormat settingsDefinitions$VideoFileFormat0 = VideoFileFormat.find(dataCameraGetPushShotParams0.getVideoStoreFormat());
            MeteringMode settingsDefinitions$MeteringMode0 = MeteringMode.find(dataCameraGetPushShotParams0.getMetering());
            WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0 = WhiteBalancePreset.find(dataCameraGetPushShotParams0.getWhiteBalance());
            WhiteBalance whiteBalance0 = DataCameraGetPushStateInfo.getInstance().getVerstion(this.getExpectedSenderIdByIndex()) != 0 || settingsDefinitions$WhiteBalancePreset0 == WhiteBalancePreset.CUSTOM ? new WhiteBalance(settingsDefinitions$WhiteBalancePreset0, dataCameraGetPushShotParams0.getColorTemp()) : new WhiteBalance(settingsDefinitions$WhiteBalancePreset0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushShotParams0.getTonal()), this.AY("Hue"));
            dataCameraGetPushShotParams0.getAEBNumber();
            CameraColor settingsDefinitions$CameraColor0 = CameraColor.find(this.Tm(dataCameraGetPushShotParams0.getDigitalFilter()));
            AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0 = AntiFlickerFrequency.find(dataCameraGetPushShotParams0.getAntiFlicker());
            ShootPhotoMode settingsDefinitions$ShootPhotoMode0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushShotParams0);
            PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0 = PhotoAspectRatio.find(dataCameraGetPushShotParams0.getImageRatio().value());
            int v1 = BytesUtil.getByte(dataCameraGetPushShotParams0.getSharpe());
            int v2 = BytesUtil.getByte(dataCameraGetPushShotParams0.getContrast());
            int v3 = BytesUtil.getByte(dataCameraGetPushShotParams0.getSaturation());
            PhotoBurstCount settingsDefinitions$PhotoBurstCount0 = PhotoBurstCount.find(dataCameraGetPushShotParams0.getContinuous());
            PhotoAEBCount settingsDefinitions$PhotoAEBCount0 = PhotoAEBCount.find(dataCameraGetPushShotParams0.getAEBNumber());
            boolean z1 = dataCameraGetPushShotParams0.autoAEUnlock();
            VideoFileCompressionStandard[] arr_settingsDefinitions$VideoFileCompressionStandard = VideoFileCompressionStandard.values();
            VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0 = arr_settingsDefinitions$VideoFileCompressionStandard[dataCameraGetPushShotParams0.getPrimaryVideoEncodeType().value()];
            PhotoBurstCount settingsDefinitions$PhotoBurstCount1 = PhotoBurstCount.find(dataCameraGetPushShotParams0.getRawBurstCount());
            int v4 = dataCameraGetPushShotParams0.getImageFormat();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushShotParams0.getConstrastEhance()), "gamma");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataCameraGetPushShotParams0.isMCTFEnable()), "isMCTFEnable");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataCameraGetPushShotParams0.isVideoCaptionEnable()), "isVideoCaptionEnable");
            boolean z2 = dataCameraGetPushShotParams0.isLockedGimbalWhenShot();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z2), "isLockedGimbalWhenShot");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z2), "AutoLockGimbalEnabled");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushShotParams0.getDigitalFilter()), "Filter");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v4), this.AY("PhotoFormat"));
            float f = ((float)dataCameraGetPushShotParams0.getOpticsScale()) / 100.0f;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)(((double)dataCameraGetPushShotParams0.getDigitalZoomScale(this.getExpectedSenderIdByIndex())) / 100.0))), this.AY("DigitalZoomFactor"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), this.AY("OpticalZoomScale"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoBurstCount1, this.AY("PhotoRAWBurstCount"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoBurstCount0, this.AY("PhotoBurstCount"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoAEBCount0, this.AY("PhotoAEBCount"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v3), this.AY("Saturation"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v1), this.AY("Sharpness"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v2), this.AY("Contrast"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoAspectRatio0, this.AY("PhotoAspectRatio"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoFileCompressionStandard0, this.AY("VideoFileCompressionStandard"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z1), this.AY("AutoAEUnlockEnabled"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exposureSettings0, this.AY("ExposureSettings"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ISO0, this.AY("ISO"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIParamMinMaxCapability0, this.AY("ISOCapability"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ExposureCompensation1, this.AY("ExposureCompensation"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$Aperture1, this.AY("Aperture"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShutterSpeed1, this.AY("ShutterSpeed"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoStandard0, this.AY("VideoStandard"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("AELock"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0, this.AY("PhotoFileFormat"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoTimeIntervalSettings0, this.AY("PhotoTimeIntervalSettings"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ExposureMode0, this.AY("ExposureMode"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ExposureState0, this.AY("ExposureState"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0, this.AY("ResolutionFrameRate"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoFileFormat0, this.AY("VideoFileFormat"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$MeteringMode0, this.AY("MeteringMode"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteBalance0, this.AY("WhiteBalance"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraColor0, this.AY("CameraColor"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$AntiFlickerFrequency0, this.AY("AntiFlickerFrequency"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0, DataEyeGetPushPseudoCameraParams.getInstance()), this.AY("ShootPhotoMode"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushShotParams0.getTimeCountdown()), this.AY("IntervalShootCountdown"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushShotParams0.getRawBurstNumber()), this.AY("RawBurstShootNumber"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShutterSpeed0, this.AY("RealShutterSpeed"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataCameraGetPushShotParams0.getForeArmLedAutoTurnOffEnabled()), this.AY("LEDAutoTurnOffEnabled"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataCameraGetPushShotParams0.getBeaconLedAutoTurnOffEnabled()), this.AY("BeaconAutoTurnOffEnabled"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings.generateLEDsEnabledSettings(dataCameraGetPushShotParams0.getLedArmControl()), this.AY("LEDsAutoTurnOffEnabledSettings"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().sharpness(v1).saturation(v3).contrast(v2).build(), this.AY("PictureStylePreset"));
            if(this.isMechanicalShutterSupported()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataCameraGetPushShotParams0.isMechanicShutterEnable()), this.AY("MechanicalShutterEnabled"));
            }
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void onEvent3BackgroundThread(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction.83 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraColor;
        static final int[] lSn;

        static {
        }
    }

}

