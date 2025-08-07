package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.battery.LowVoltageBehavior;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.concurrent.CountDownLatch;

public class NonSmartA3BatteryAbstraction extends NonSmartBatteryAbstraction {
    private static final String TAG;
    public static final String lQT;
    private static final String lQU;
    private static final String lQV;
    private static final String lQW;
    private static final String lQX;
    private int lQY;
    private int lQZ;

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    @Getter("NumberOfCells")
    public void Illlllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(new String[]{"g_config.voltage.battery_cell_0"}).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final NonSmartA3BatteryAbstraction lRa;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void O0(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.8 implements DJIDataCallBack {
            final NonSmartA3BatteryAbstraction lRa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                NonSmartA3BatteryAbstraction.this = nonSmartA3BatteryAbstraction0;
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

    public void O00(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.6 implements DJIDataCallBack {
            final NonSmartA3BatteryAbstraction lRa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.6(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("Level1CellVoltageThreshold")
    public void O000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(new String[]{"g_config.voltage.level_1_protect_0"}).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final NonSmartA3BatteryAbstraction lRa;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void OO000000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.10 implements DJIDataCallBack {
            final NonSmartA3BatteryAbstraction lRa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.10(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Th(int v) {

        class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.1 implements DJIDataCallBack {
            final NonSmartA3BatteryAbstraction lRa;
            final CountDownLatch val$cdl;

            dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.1(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, CountDownLatch countDownLatch0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.7 implements Runnable {
            final NonSmartA3BatteryAbstraction lRa;
            final int lRb;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.7(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.7.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.7 lRd;

                    dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.7.1(dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.7 nonSmartA3BatteryAbstraction$70) {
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

    }

    @Setter("Level1CellVoltageThreshold")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(v >= 3600 && v <= 4000) {
            new Thread(new Runnable(v, dJISDKCacheHWAbstraction$InnerCallback0) {
                final NonSmartA3BatteryAbstraction lRa;
                final int lRb;
                final InnerCallback val$callback;

                @Override
                public void run() {

                    class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.5.1 implements DJIDataCallBack {
                        final dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.5 lRc;

                        dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.5.1(dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.5 nonSmartA3BatteryAbstraction$50) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onFailure(Ccode ccode0) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onSuccess(Object object0) {
                        }
                    }

                }
            }, "a3Battery").start();
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    @Setter("NumberOfCells")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataOsdGetPushCommon.getInstance().isMotorUp()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        if(v >= 3 && v <= 12) {
            DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
            dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"g_config.voltage.battery_cell_0"});
            dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Number[]{v});
            dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final NonSmartA3BatteryAbstraction lRa;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                    CallbackUtils.onFailure(this.val$callback, ccode0);
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LowVoltageBehavior lowVoltageBehavior0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.11 implements DJIDataCallBack {
            final NonSmartA3BatteryAbstraction lRa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.11(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, int v) {
        nonSmartA3BatteryAbstraction0.lQY = v;
        return v;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LowVoltageBehavior lowVoltageBehavior0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.9 implements DJIDataCallBack {
            final NonSmartA3BatteryAbstraction lRa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.NonSmartA3BatteryAbstraction.9(NonSmartA3BatteryAbstraction nonSmartA3BatteryAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.NonSmartBatteryAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.NonSmartBatteryAbstraction
    public void destroy() {
        DJIEventBusUtil.fj(this);
        super.destroy();
    }
}

