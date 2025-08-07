package dji.sdksharedlib.hardware.abstractions.camera;

import android.os.Handler;
import dji.common.camera.CameraParamRangeManager;
import dji.common.camera.CameraUtils;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.product.Model;
import dji.common.util.CallbackUtils;
import dji.internal.DJIComponentIndexMapper.ComponentType;
import dji.internal.DJIComponentIndexMapper;
import dji.internal.logics.CommonUtil;
import dji.internal.version.DJIVersionCamera;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCameraActiveStatus;
import dji.midware.data.model.P3.DataCameraFormatSDCard;
import dji.midware.data.model.P3.DataCameraGetPushRecordingName;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushStorageInfo;
import dji.midware.data.model.P3.DataCameraGetStateInfo.SDCardState;
import dji.midware.data.model.P3.DataCameraSetPhotoMode;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraParams;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraShotState;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization.CameraState;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.TYPE;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.media.event.BokehEvent;
import dji.midware.media.record.RecorderBase.RecorderStatus;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.keycatalog.CameraKeys;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICameraAbstraction extends DJISDKCacheHWAbstraction implements DJIParamAccessListener {
    public static final String DisplayNameMavic2EnterpriseCamera;
    public static final String DisplayNameMavic2EnterpriseDual_IR;
    public static final String DisplayNameMavic2EnterpriseDual_VL;
    public static final String DisplayNameMavic2ProCamera;
    public static final String DisplayNameMavic2ZoomCamera;
    public static final String DisplayNameMavicAirCamera;
    public static final String DisplayNameMavicProCamera;
    public static final String DisplayNameP4MCamera;
    public static final String DisplayNamePhantom34KCamera;
    public static final String DisplayNamePhantom3AdvancedCamera;
    public static final String DisplayNamePhantom3ProfessionalCamera;
    public static final String DisplayNamePhantom3StandardCamera;
    public static final String DisplayNamePhantom4Camera;
    public static final String DisplayNameSparkCamera;
    public static final String DisplayNameX3;
    public static final String DisplayNameX4S;
    public static final String DisplayNameX5;
    public static final String DisplayNameX5R;
    public static final String DisplayNameX5S;
    public static final String DisplayNameX7;
    public static final String DisplayNameXT2_IR;
    public static final String DisplayNameXT2_VL;
    public static final String DisplayNameXTS;
    public static final String DisplayNameZ3;
    public static final String DisplayNameZ30;
    public static final String DisplaynamePhantom4AdvancedCamera;
    public static final String DisplaynamePhantom4ProCamera;
    public static final String DisplaynamePhantom4RTKCamera;
    private static final String TAG;
    private Runnable cbT;
    public Handler handler;
    private long jRO;
    protected CameraType jqr;
    private Object lRA;
    private boolean lRB;
    private static final int lRk;
    protected static final int lRl;
    public static final String lRm;
    public static final String lRn;
    public static final String lRo;
    public static final String lRp;
    protected PhotoTimeLapseSettings lRq;
    protected PhotoTimeIntervalSettings lRr;
    protected AtomicBoolean lRs;
    protected AtomicBoolean lRt;
    protected CameraColor[] lRu;
    protected boolean lRv;
    protected Handler lRw;
    protected int lRx;
    private CameraParamRangeManager lRy;
    private CountDownLatch lRz;

    protected boolean Gn(int v) {
    }

    @Getter("FirmwareVersion")
    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(this.dTq()) {
            DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(this.AY("FirmwareVersion"));
            if(dJISDKCacheParamValue0 != null) {
                CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, ((String)dJISDKCacheParamValue0.getData()));
                return;
            }
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.PARAMETERS_GET_FAILED);
            return;
        }
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.CAMERA);
        dataCommonGetVersion0.setDeviceModel(this.dTr());
        dataCommonGetVersion0.startForce(new DJIDataCallBack(dataCommonGetVersion0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraAbstraction lRC;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("SerialNumber")
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, 0);
    }

    private boolean Kkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public boolean Kkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public void OO000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("HardwareVersion")
    public void OO00000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.CAMERA);
        dataCommonGetVersion0.setDeviceModel(this.dTr());
        dataCommonGetVersion0.start(new DJIDataCallBack(dataCommonGetVersion0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraAbstraction lRC;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            {
                DJICameraAbstraction.this = dJICameraAbstraction0;
                this.val$dcgv = dataCommonGetVersion0;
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

    @Action("FormatSDCard")
    public void OO000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraFormatSDCard dataCameraFormatSDCard0 = new DataCameraFormatSDCard();
        dataCameraFormatSDCard0.setStorageLocation(Storage.SDCARD);
        dataCameraFormatSDCard0.setReceiverId(this.dTr());
        dataCameraFormatSDCard0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void OO0000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void OO00000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ti(int v) {
        this.lRz = new CountDownLatch(v);
    }

    protected CameraMode Tj(int v) {
    }

    protected ThermalDigitalZoomFactor Tk(int v) {
    }

    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.16 implements DJIDataCallBack {
            final DJICameraAbstraction lRC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.16(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraAbstraction.this = dJICameraAbstraction0;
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

    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.15 implements DJIDataCallBack {
            final DJICameraAbstraction lRC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.15(DJICameraAbstraction dJICameraAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.13 implements DJIDataCallBack {
            final DJICameraAbstraction lRC;
            final DataEyeSetPseudoCameraControl lRF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.13(DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraAbstraction.this = dJICameraAbstraction0;
                this.lRF = dataEyeSetPseudoCameraControl0;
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


        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.14 implements DJIDataCallBack {
            final DJICameraAbstraction lRC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.14(DJICameraAbstraction dJICameraAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraAbstraction dJICameraAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraAbstraction dJICameraAbstraction0) {
        return dJICameraAbstraction0.index;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TimeUnit timeUnit0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        return settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.RAW_BURST || (this.dSW());
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraAbstraction dJICameraAbstraction0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraAbstraction dJICameraAbstraction0, String s, int v) {
    }

    protected DataCameraSetPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStorageInfo dataCameraGetPushStorageInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Boolean boolean0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraAbstraction dJICameraAbstraction0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraAbstraction dJICameraAbstraction0, String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDCardState dataCameraGetStateInfo$SDCardState0, Storage dataCameraSetStorageInfo$Storage0) {
        boolean z = dataCameraGetStateInfo$SDCardState0 == SDCardState.Initialzing;
        boolean z1 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Invalid || dataCameraGetStateInfo$SDCardState0 == SDCardState.Illegal || dataCameraGetStateInfo$SDCardState0 == SDCardState.Unknow;
        boolean z2 = dataCameraGetStateInfo$SDCardState0 == SDCardState.WriteProtection;
        boolean z3 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Illegal;
        boolean z4 = dataCameraGetStateInfo$SDCardState0 != SDCardState.Unformat;
        boolean z5 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Formating;
        boolean z6 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Full;
        boolean z7 = dataCameraGetStateInfo$SDCardState0 != SDCardState.Invalid;
        boolean z8 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Busy;
        boolean z9 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Slow;
        boolean z10 = dataCameraGetStateInfo$SDCardState0 == SDCardState.ToFormat;
        boolean z11 = dataCameraGetStateInfo$SDCardState0 == SDCardState.TryToRecoverFile;
        boolean z12 = dataCameraGetStateInfo$SDCardState0 == SDCardState.BecomeSlow;
        if(dataCameraSetStorageInfo$Storage0 == Storage.INNER_STORAGE) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("InnerStorageIsInitializing"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z1), this.AY("InnerStorageHasError"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z2), this.AY("InnerStorageIsReadOnly"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z3), this.AY("InnerStorageIsInvalidFormat"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z4), this.AY("InnerStorageIsFormatted"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z5), this.AY("InnerStorageIsFormatting"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z6), this.AY("InnerStorageIsFull"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z7), this.AY("InnerStorageIsVerified"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z9), this.AY("InnerStorageIsSlow"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z8), this.AY("InnerStorageIsBusy"));
            return;
        }
        if(dataCameraSetStorageInfo$Storage0 == Storage.SDCARD) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("SDCardIsInitializing"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z1), this.AY("SDCardHasError"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z2), this.AY("SDCardIsReadOnly"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z3), this.AY("SDCardIsInvalidFormat"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z4), this.AY("SDCardIsFormatted"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z5), this.AY("SDCardIsFormatting"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z6), this.AY("SDCardIsFull"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z7), this.AY("SDCardIsVerified"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z9), this.AY("SDCardIsSlow"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z8), this.AY("SDCardIsBusy"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z10), this.AY("SDCardNeedsFormatting"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z11), this.AY("SDCardIsRepairingFiles"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z12), this.AY("SDCardIsWriteSlow"));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
        if(this.dTp()) {
            DataCommonActiveGetVer dataCommonActiveGetVer0 = new DataCommonActiveGetVer();
            dataCommonActiveGetVer0.setReceiverId(this.dTr());
            dataCommonActiveGetVer0.Wwwwwww(DeviceType.CAMERA).start(new DJIDataCallBack(v, dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraAbstraction lRC;
                final InnerCallback val$callback;
                final int val$state;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                    DJIError dJIError0 = DJIError.getDJIError(ccode0);
                    CallbackUtils.onFailure(this.val$callback, dJIError0);
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                    ((DataCameraActiveStatus)DataCameraActiveStatus.getInstance().setReceiverId(this.lRC.dTr(), DataCameraActiveStatus.class)).setType(TYPE.GET).start(new DJIDataCallBack() {
                        final dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.4 lRK;

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onFailure(Ccode ccode0) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onSuccess(Object object0) {
                            String s = DataCameraActiveStatus.getInstance().getSN();
                            String s1 = DJICameraAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lRK.lRC, s, this.lRK.val$state);
                            CallbackUtils.onSuccess(this.lRK.val$callback, s1);
                        }
                    });
                }
            });
            return;
        }
        ((DataCameraActiveStatus)DataCameraActiveStatus.getInstance().setReceiverId(this.dTr(), DataCameraActiveStatus.class)).setType(TYPE.GET).start(new DJIDataCallBack(v, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraAbstraction lRC;
            final InnerCallback val$callback;
            final int val$state;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraAbstraction dJICameraAbstraction0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode[] arr_settingsDefinitions$FlatCameraMode, FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode settingsDefinitions$FlatCameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.17 implements DJIDataCallBack {
            final DJICameraAbstraction lRC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.17(DJICameraAbstraction dJICameraAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        DataCameraGetPushStateInfo dataCameraGetPushStateInfo0 = DataCameraGetPushStateInfo.getInstance();
        if(dataCameraGetPushStateInfo0.getIsStoring(this.getExpectedSenderIdByIndex())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
            return;
        }
        if(!CameraUtils.isStorageAvailable(this.index)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
            return;
        }
        if((CameraUtils.isInActionMode(this.index)) && (CameraUtils.isPhotoActionExecutable(this.index))) {
            CameraType dataCameraGetPushStateInfo$CameraType0 = DataCameraGetPushStateInfo.getInstance().getCameraType(this.getExpectedSenderIdByIndex());
            if(CameraType.DJICameraTypeFC1705 == dataCameraGetPushStateInfo$CameraType0) {
                if(dataCameraGetPushStateInfo0.getIsStoring(1)) {
                    CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
                    return;
                }
                if(!CameraUtils.isInActionMode(2) || !CameraUtils.isPhotoActionExecutable(2)) {
                    CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
                    return;
                }
            }
            int[] arr_v = {-1};
            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.8 dJICameraAbstraction$80 = new Runnable(arr_v, (this.dTr() == 0 ? 1500 : 500), dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraAbstraction lRC;
                final int[] lRL;
                final int lRM;
                final InnerCallback val$callback;

                {
                    DJICameraAbstraction.this = dJICameraAbstraction0;
                    this.lRL = arr_v;
                    this.lRM = v;
                    this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                    super();
                }

                @Override
                public void run() {

                    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.8.1 implements DJIDataCallBack {
                        final dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.8 lRN;

                        dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.8.1() {
                            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.8.this = dJICameraAbstraction$80;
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
            };
            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.9 dJICameraAbstraction$90 = new Runnable(dJISDKCacheHWAbstraction$InnerCallback0, dJICameraAbstraction$80) {
                final DJICameraAbstraction lRC;
                final Runnable lRD;
                final InnerCallback val$callback;

                @Override
                public void run() {

                    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.9.1 implements DJIDataCallBack {
                        final dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.9 lRO;

                        dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.9.1(dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.9 dJICameraAbstraction$90) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onFailure(Ccode ccode0) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onSuccess(Object object0) {
                        }
                    }

                }
            };
            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.10 dJICameraAbstraction$100 = new Runnable(dJISDKCacheHWAbstraction$InnerCallback0, dJICameraAbstraction$80) {
                final DJICameraAbstraction lRC;
                final Runnable lRD;
                final InnerCallback val$callback;

                @Override
                public void run() {

                    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.10.1 implements DJIDataCallBack {
                        final dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.10 lRE;

                        dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.10.1(dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.10 dJICameraAbstraction$100) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onFailure(Ccode ccode0) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onSuccess(Object object0) {
                            this.lRE.lRC.handler.post(this.lRE.lRD);
                        }
                    }

                }
            };
            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.11 dJICameraAbstraction$110 = new Runnable(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraAbstraction lRC;
                final InnerCallback val$callback;

                @Override
                public void run() {

                    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.11.1 implements DJIDataCallBack {
                        final DataEyeSetPseudoCameraControl lRF;
                        final dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.11 lRG;

                        dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.11.1(dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.11 dJICameraAbstraction$110, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onFailure(Ccode ccode0) {
                            if(DJICameraError.getDJIError(ccode0) == DJIError.COMMON_TIMEOUT) {
                                CallbackUtils.onSuccess(this.lRG.val$callback, null);
                                return;
                            }
                            DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                            CallbackUtils.onFailure(this.lRG.val$callback, dJIError0);
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onSuccess(Object object0) {
                        }
                    }

                }
            };
            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.12 dJICameraAbstraction$120 = new Runnable(dJICameraAbstraction$110) {
                final DJICameraAbstraction lRC;
                final Runnable lRH;

                @Override
                public void run() {

                    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.12.1 implements DJISetCallback {
                        final dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.12 lRI;

                        dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.12.1(dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.12 dJICameraAbstraction$120) {
                        }

                        @Override  // dji.sdksharedlib.listener.DJISetCallback
                        public void onFails(DJIError dJIError0) {
                        }

                        @Override  // dji.sdksharedlib.listener.DJISetCallback
                        public void onSuccess() {
                        }
                    }

                }
            };
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.TIME_LAPSE) {
                if(this.isTimeLapseSupported()) {
                    arr_v[0] = ShootPhotoMode.TIME_LAPSE.getInternalTypeValue();
                    this.handler.post(dJICameraAbstraction$90);
                    return;
                }
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.SINGLE) {
                arr_v[0] = ShootPhotoMode.SINGLE.getInternalTypeValue();
                this.handler.post(dJICameraAbstraction$80);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.HDR) {
                if(this.dTe()) {
                    arr_v[0] = ShootPhotoMode.HDR.getInternalTypeValue();
                    this.handler.post(dJICameraAbstraction$80);
                    return;
                }
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.BURST) {
                arr_v[0] = ShootPhotoMode.BURST.getInternalTypeValue();
                this.handler.post(dJICameraAbstraction$80);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.RAW_BURST) {
                arr_v[0] = ShootPhotoMode.RAW_BURST.getInternalTypeValue();
                this.handler.post(dJICameraAbstraction$80);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.AEB) {
                arr_v[0] = ShootPhotoMode.AEB.getInternalTypeValue();
                this.handler.post(dJICameraAbstraction$80);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.INTERVAL) {
                arr_v[0] = ShootPhotoMode.INTERVAL.getInternalTypeValue();
                this.handler.post(dJICameraAbstraction$100);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.PANORAMA && settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.SHALLOW_FOCUS) {
                if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.EHDR) {
                    arr_v[0] = ShootPhotoMode.EHDR.getInternalTypeValue();
                    this.handler.post(dJICameraAbstraction$80);
                    return;
                }
                if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.HYPER_LIGHT) {
                    arr_v[0] = ShootPhotoMode.HYPER_LIGHT.getInternalTypeValue();
                    this.handler.post(dJICameraAbstraction$80);
                    return;
                }
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_ILLEGAL);
                return;
            }
            if(!this.dTt()) {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
                return;
            }
            if(this.dTs()) {
                if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.PANORAMA) {
                    this.handler.post(dJICameraAbstraction$120);
                    return;
                }
                this.handler.post(dJICameraAbstraction$110);
                return;
            }
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
    }

    @Action("FormatInternalStorage")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, StorageLocation settingsDefinitions$StorageLocation0) {
        if(settingsDefinitions$StorageLocation0 != null && settingsDefinitions$StorageLocation0 != StorageLocation.UNKNOWN) {
            DataCameraFormatSDCard dataCameraFormatSDCard0 = new DataCameraFormatSDCard();
            dataCameraFormatSDCard0.setStorageLocation(Storage.find(settingsDefinitions$StorageLocation0.value()));
            dataCameraFormatSDCard0.setReceiverId(this.dTr());
            dataCameraFormatSDCard0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CameraState dataSingleSendAppStateForStabilization$CameraState0) {
        new DataSingleSendAppStateForStabilization().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSingleSendAppStateForStabilization$CameraState0).start();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Boolean boolean0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    protected boolean bdN() {
    }

    protected boolean byF() {
    }

    protected boolean cXN() {
        return false;
    }

    protected boolean cXO() {
    }

    protected boolean cXP() {
    }

    private void dSR() {
    }

    protected void dSS() {
    }

    protected void dST() {
    }

    protected boolean dSU() {
    }

    protected boolean dSV() {
    }

    protected boolean dSW() {
    }

    protected boolean dSX() {
        return false;
    }

    protected boolean dSY() {
    }

    protected boolean dSZ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dSh() {
    }

    protected boolean dTa() {
    }

    protected boolean dTb() {
    }

    protected boolean dTc() {
        return false;
    }

    protected boolean dTd() {
        return false;
    }

    protected boolean dTe() {
    }

    protected boolean dTf() {
        return false;
    }

    public boolean dTg() {
    }

    protected boolean dTh() {
    }

    protected boolean dTi() {
    }

    protected boolean dTj() {
    }

    protected boolean dTk() {
    }

    protected boolean dTl() {
    }

    public boolean dTm() {
    }

    protected boolean dTn() {
    }

    protected boolean dTo() {
    }

    protected boolean dTp() {
        return false;
    }

    private boolean dTq() {
    }

    public int dTr() {
    }

    protected boolean dTs() {
        Model model0 = (Model)CacheHelper.AB("ModelName");
        return model0 == Model.Spark || model0 == Model.MAVIC_AIR || (CommonUtil.isMavic2SeriesProduct());
    }

    protected boolean dTt() {
    }

    protected boolean dTu() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(CameraKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    protected String getDisplayName() {
    }

    public int getExpectedSenderIdByIndex() {
        return DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, ComponentType.CAMERA);
    }

    public boolean isAFCSupported() {
    }

    protected boolean isAdjustableApertureSupported() {
    }

    protected boolean isAdjustableFocalPointSupported() {
    }

    protected boolean isCaptureInVideoSupported() {
    }

    protected boolean isEIModeSupported() {
    }

    protected boolean isFlatCameraModeSupported() {
    }

    protected boolean isHybridZoomSupported() {
    }

    protected boolean isInternalStorageSupported() {
        return false;
    }

    protected boolean isMechanicalShutterSupported() {
    }

    protected boolean isMediaDownloadModeSupported() {
        return false;
    }

    protected boolean isNDFilterModeSupported() {
    }

    protected boolean isOpticalZoomSupported() {
        return false;
    }

    protected boolean isPhotoQuickViewSupported() {
    }

    protected boolean isPlaybackSupported() {
        return false;
    }

    protected boolean isSSDSupported() {
    }

    protected boolean isTapZoomSupported() {
    }

    protected boolean isTimeLapseSupported() {
    }

    public void onEvent3BackgroundThread(DJIVersionCamera dJIVersionCamera0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushRecordingName dataCameraGetPushRecordingName0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
        if(dataCameraGetPushStateInfo0 != null && (this.Gn(dataCameraGetPushStateInfo0.getSenderId())) && (dataCameraGetPushStateInfo0.isGetted())) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushStateInfo0);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushStorageInfo dataCameraGetPushStorageInfo0) {
        if(dataCameraGetPushStorageInfo0 != null && (this.Gn(dataCameraGetPushStorageInfo0.getSenderId())) && (dataCameraGetPushStorageInfo0.isGetted())) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushStorageInfo0);
        }
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPseudoCameraShotState dataEyeGetPushPseudoCameraShotState0) {
    }

    public void onEvent3BackgroundThread(BokehEvent bokehEvent0) {
    }

    public void onEvent3BackgroundThread(RecorderStatus recorderBase$RecorderStatus0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void vM(boolean z) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.2 implements DJIGetCallback {
            final DJICameraAbstraction lRC;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.2() {
                DJICameraAbstraction.this = dJICameraAbstraction0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {

                class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.2.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.2 lRJ;

                    dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.2.1(dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.2 dJICameraAbstraction$20) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }


        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.3 implements DJIDataCallBack {
            final DJICameraAbstraction lRC;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.3(DJICameraAbstraction dJICameraAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJICameraAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lRC, false);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.1 implements Runnable {
        final DJICameraAbstraction lRC;

        dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction.1(DJICameraAbstraction dJICameraAbstraction0) {
        }

        @Override
        public void run() {
        }
    }

}

