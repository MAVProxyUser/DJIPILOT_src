package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import dji.common.error.DJIError;
import dji.common.error.DJINarrowBandModuleError;
import dji.common.error.DJIRemoteControllerError;
import dji.common.remotecontroller.AuthorizationInfo;
import dji.common.util.CallbackUtils;
import dji.internal.narrowband.NarrowBandSlaveMode;
import dji.internal.narrowband.SlaveChannelState;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataNarrowBandBaseInfoConfig;
import dji.midware.data.model.P3.DataNarrowBandExchangeMode;
import dji.midware.data.model.P3.DataNarrowBandGetPushDeviceList;
import dji.midware.data.model.P3.DataNarrowBandGetPushStateInfo;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataRcMasterSlaveId;
import dji.midware.data.model.P3.DataRcSetAppSpecialControl.CmdType;
import dji.midware.data.model.P3.DataRcSetAppSpecialControl;
import dji.midware.data.model.P3.DataWifiGetPushMasterSlaveStatus;
import dji.midware.data.model.P3.DataWifiSetMasterSlaveAuthCode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIRCInspire2Abstraction extends DJIRCAbstraction {
    public void IIlll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.12 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final boolean mcZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.12(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void IIllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.15 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.15(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("SetMasterAuthCode")
    public void Wwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(((Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getRemoteControllerKey("IsNarrowBandModuleConnected"), Boolean.valueOf(false))).booleanValue()) {
            new DataNarrowBandBaseInfoConfig().yg(s).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIRCInspire2Abstraction mcY;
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
        DataWifiSetMasterSlaveAuthCode.getInstance().yy(s).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.2 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.2(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.8 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.8(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("NarrowBandDisConnect")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s, String s1) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 == null) {
            return;
        }
        if(s != null && s1 != null) {
            new DataNarrowBandBaseInfoConfig().r(s, s1).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIRCInspire2Abstraction mcY;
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
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_INVALID);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NarrowBandSlaveMode narrowBandSlaveMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.14 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final NarrowBandSlaveMode mdb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.14(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, NarrowBandSlaveMode narrowBandSlaveMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, this.mdb);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, AuthorizationInfo authorizationInfo0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.6 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final AuthorizationInfo mdc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.6(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, AuthorizationInfo authorizationInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.6.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.6 mdd;

                    dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.6.1(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.6 dJIRCInspire2Abstraction$60) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        DJIError dJIError0 = DJIRemoteControllerError.getDJIError(ccode0);
                        this.mdd.val$callback.onFails(dJIError0);
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }


        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.5 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.5(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("NarrowBandExchangeMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, NarrowBandSlaveMode narrowBandSlaveMode0, NarrowBandSlaveMode narrowBandSlaveMode1) {
        if(narrowBandSlaveMode0 != null && narrowBandSlaveMode1 != null) {
            new DataNarrowBandExchangeMode().cA(narrowBandSlaveMode0.getValue(), narrowBandSlaveMode1.getValue()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIRCInspire2Abstraction mcY;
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
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_INVALID);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s, String s1, NarrowBandSlaveMode narrowBandSlaveMode0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.17 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.17(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.11 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.11(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dQH() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected String dVD() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected boolean dVM() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected boolean dec() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dej() {
        super.dej();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(0), this.AY("controllingGimbalIndex"));
        this.onEvent3BackgroundThread(DataOnboardGetPushMixInfo.getInstance());
        this.onEvent3BackgroundThread(DataNarrowBandBaseInfoConfig.getInstance());
        this.onEvent3BackgroundThread(DataNarrowBandGetPushStateInfo.getInstance());
        this.onEvent3BackgroundThread(DataNarrowBandGetPushDeviceList.getInstance());
        this.onEvent3BackgroundThread(DataNarrowBandExchangeMode.getInstance());
        if(DataWifiGetPushMasterSlaveStatus.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataWifiGetPushMasterSlaveStatus.getInstance());
        }
        if(DataRcGetPushParams.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataRcGetPushParams.getInstance());
        }
    }

    public void eq(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.1 implements DJIDataCallBack {
            final DataRcMasterSlaveId mcX;
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.1(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataRcMasterSlaveId dataRcMasterSlaveId0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void er(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.7 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final String[] mde;
            final InnerCallback val$callback;
            final List val$list;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.7(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, List list0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String[] arr_s) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("ReleaseGimbalControl")
    public void es(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.mcm) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIRemoteControllerError.COMMON_UNSUPPORTED);
            return;
        }
        DataRcSetAppSpecialControl.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdType.SET_GIMBAL_CONTROL).Wwwwwwwww(0).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void et(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.10 implements DJIDataCallBack {
            final DJIRCInspire2Abstraction mcY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCInspire2Abstraction.10(DJIRCInspire2Abstraction dJIRCInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("NarrowBandSlaveMode")
    public void eu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataNarrowBandBaseInfoConfig dataNarrowBandBaseInfoConfig0 = new DataNarrowBandBaseInfoConfig();
        dataNarrowBandBaseInfoConfig0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataNarrowBandBaseInfoConfig.CmdType.NARROW_BAND_STATUS).Wwwwwwwwwwwww(0);
        dataNarrowBandBaseInfoConfig0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataNarrowBandBaseInfoConfig0) {
            final DJIRCInspire2Abstraction mcY;
            final DataNarrowBandBaseInfoConfig mda;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJINarrowBandModuleError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void onEvent3BackgroundThread(DataNarrowBandBaseInfoConfig dataNarrowBandBaseInfoConfig0) {
    }

    public void onEvent3BackgroundThread(DataNarrowBandExchangeMode dataNarrowBandExchangeMode0) {
    }

    public void onEvent3BackgroundThread(DataNarrowBandGetPushDeviceList dataNarrowBandGetPushDeviceList0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataNarrowBandGetPushStateInfo dataNarrowBandGetPushStateInfo0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SlaveChannelState(dataNarrowBandGetPushStateInfo0), this.Bf("NarrowBandSlaveState"));
    }

    public void onEvent3BackgroundThread(DataOnboardGetPushMixInfo dataOnboardGetPushMixInfo0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataWifiGetPushMasterSlaveStatus dataWifiGetPushMasterSlaveStatus0) {
    }
}

