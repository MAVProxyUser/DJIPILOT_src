package dji.sdksharedlib.hardware.module.camera;

import android.os.Handler;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.configs.ShootRecordConfig;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJISetCallback;

public class ShootRecordWM247Module extends BaseCameraModule {
    protected Handler handler;
    private ShootRecordConfig mga;

    public ShootRecordWM247Module(ShootRecordConfig shootRecordConfig0) {
    }

    @Action("StartShootPhoto")
    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, ((ShootPhotoMode)DJISDKCache.getInstance().getAvailableValue(KeyHelper.getCameraKey(this.componentIndex, "ShootPhotoMode")).getData()));
    }

    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.9 implements DJIDataCallBack {
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.9(ShootRecordWM247Module shootRecordWM247Module0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.8 implements DJIDataCallBack {
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.8(ShootRecordWM247Module shootRecordWM247Module0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.6 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.6(ShootRecordWM247Module shootRecordWM247Module0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.7 implements DJIDataCallBack {
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                ShootRecordWM247Module.this = shootRecordWM247Module0;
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
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordWM247Module shootRecordWM247Module0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordWM247Module shootRecordWM247Module0) {
        return shootRecordWM247Module0.componentIndex;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordWM247Module shootRecordWM247Module0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordWM247Module shootRecordWM247Module0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordWM247Module shootRecordWM247Module0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootRecordWM247Module shootRecordWM247Module0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {

        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.1 implements Runnable {
            final int[] lRL;
            final int lRM;
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.1(ShootRecordWM247Module shootRecordWM247Module0, int[] arr_v, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.1.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.1 mgc;

                    dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.1.1(dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.1 shootRecordWM247Module$10) {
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


        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.2 implements Runnable {
            final Runnable lRD;
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Runnable runnable0) {
                ShootRecordWM247Module.this = shootRecordWM247Module0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lRD = runnable0;
                super();
            }

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.2.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.2 mgd;

                    dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.2.1(dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.2 shootRecordWM247Module$20) {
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


        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.3 implements Runnable {
            final Runnable lRD;
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.3(ShootRecordWM247Module shootRecordWM247Module0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Runnable runnable0) {
            }

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.3.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.3 mge;

                    dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.3.1(dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.3 shootRecordWM247Module$30) {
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


        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.4 implements Runnable {
            final ShootRecordWM247Module mgb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.4(ShootRecordWM247Module shootRecordWM247Module0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.4.1 implements DJIDataCallBack {
                    final DataEyeSetPseudoCameraControl lRF;
                    final dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.4 mgf;

                    dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.4.1(dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.4 shootRecordWM247Module$40, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0) {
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


        class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.5 implements Runnable {
            final Runnable lRH;
            final ShootRecordWM247Module mgb;

            dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.5(ShootRecordWM247Module shootRecordWM247Module0, Runnable runnable0) {
            }

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.5.1 implements DJISetCallback {
                    final dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.5 mgg;

                    dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.5.1(dji.sdksharedlib.hardware.module.camera.ShootRecordWM247Module.5 shootRecordWM247Module$50) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onSuccess() {
                        this.mgg.lRH.run();
                    }
                }

            }
        }

    }

    protected boolean dTt() {
    }

    private boolean dWp() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }
}

