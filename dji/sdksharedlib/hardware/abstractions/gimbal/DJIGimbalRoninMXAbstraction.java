package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.error.DJIError;
import dji.common.error.DJIGimbalError;
import dji.common.gimbal.BalanceTestResult;
import dji.common.gimbal.MotorControlPreset;
import dji.common.util.LatchHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIGimbalParamInfoManager;
import dji.midware.data.model.P3.DataGimbalGetUserParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIGimbalRoninMXAbstraction extends DJIGimbalHandheldAbstraction {
    boolean lGR;
    private LatchHelper lZZ;
    private static final int[][] maa;

    static {
    }

    public void Illlllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Illllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.8 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.8(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illlllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("YawMotorControlPreControl")
    public void Illlllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("YawMotorControlPreControl", v, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void Illllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("YawMotorControlStiffness")
    public void Illllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("YawMotorControlStiffness", v, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void Illlllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void Illlllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void Illllllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void Kk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.5 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.5(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.val$callback.onSuccess(object0);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void Kkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.4 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.4(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIGimbalError.getDJIError(ccode0);
                this.val$callback.onFails(dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.3 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final Strategy mae;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.3(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, Strategy gimbalKeyStrategy$Strategy0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                int v = DJIGimbalParamInfoManager.read(this.mae.command).value.intValue();
                this.val$callback.onSuccess(Integer.valueOf(v));
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0) {
    }

    static LatchHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, MotorControlPreset motorControlPreset0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.2 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.2(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                this.mab.lGR = false;
                DJIGimbalRoninMXAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mab).countDownLatch();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.1 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.1(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bR(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.10 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.10(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIGimbalError.getDJIError(ccode0);
                this.val$callback.onFails(dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void cA(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cC(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cD(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cE(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cF(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cH(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cI(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("PitchMotorControlPreControl")
    public void cJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwww("PitchMotorControlPreControl", dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Getter("RollMotorControlPreControl")
    public void cK(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwww("RollMotorControlPreControl", dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void cL(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cM(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("PitchDownEndpoint")
    public void cN(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwww("PitchDownEndpoint", dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void cO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cP(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cR(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void cc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.6 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.6(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void cd(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.7 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.7(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void ce(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void cf(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void ci(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void cj(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.12 implements DJIDataCallBack {
            final DJIGimbalRoninMXAbstraction mab;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.12(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.val$callback.onSuccess(object0);
                DJIGimbalRoninMXAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mab);
            }
        }

    }

    private void dOm() {
        this.lGR = false;
        this.lZZ.setUpLatch(1);
        long v = System.currentTimeMillis();
        dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.9 dJIGimbalRoninMXAbstraction$90 = new Runnable() {
            final DJIGimbalRoninMXAbstraction mab;

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.9.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.9 maf;

                    dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.9.1(dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.9 dJIGimbalRoninMXAbstraction$90) {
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
        while(System.currentTimeMillis() - v < 30000L) {
            try {
                this.dOn();
                Thread.sleep(2000L);
                new Thread(dJIGimbalRoninMXAbstraction$90, "ronimMxAbs1").start();
            }
            catch(InterruptedException interruptedException0) {
                interruptedException0.printStackTrace();
            }
        }
        this.lZZ.waitForLatch(0x1FL);
        if(!this.lGR) {
            this.isCalibrating = false;
            this.isCalibrationSuccessful = false;
        }
        this.dOn();
    }

    private void dOn() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isCalibrating), this.AY("IsCalibrating"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isCalibrationSuccessful), this.AY("IsCalibrationSuccessful"));
    }

    private void dOo() {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.11 implements Runnable {
            final DJIGimbalRoninMXAbstraction mab;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.11(DJIGimbalRoninMXAbstraction dJIGimbalRoninMXAbstraction0) {
            }

            @Override
            public void run() {
                new DataGimbalGetUserParams().setInfos(new String[]{"balance_test"}).start(new DJIDataCallBack() {
                    final dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.11 mad;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        int v = DJIGimbalParamInfoManager.read("balance_test").value.intValue();
                        if((v >> 6 & 3) == 2) {
                            this.mad.mab.lGR = true;
                            this.mad.mab.vB(false);
                            BalanceTestResult balanceTestResult0 = BalanceTestResult.values()[v >> 2 & 3];
                            this.mad.mab.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(balanceTestResult0);
                            BalanceTestResult balanceTestResult1 = BalanceTestResult.values()[v >> 4 & 3];
                            this.mad.mab.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(balanceTestResult1);
                            DJIGimbalRoninMXAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mad.mab).countDownLatch();
                            return;
                        }
                        this.mad.mab.vB(true);
                    }
                });
            }
        }

    }

    private void dOp() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.lGv), this.AY("IsTestingBalance"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lGw, this.AY("PitchTestResult"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lGx, this.AY("RollTestResult"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction
    public void dVa() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalHandheldAbstraction
    public void deb() {
        super.deb();
    }

    class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction.13 {
        static final int[] lGY;

        static {
        }
    }

}

