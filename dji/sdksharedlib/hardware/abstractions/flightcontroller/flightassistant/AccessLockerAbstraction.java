package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import dji.common.error.DJIAccessLockerError;
import dji.common.error.DJIError;
import dji.common.flightcontroller.accesslocker.AccessLockerState;
import dji.common.flightcontroller.accesslocker.FormattingProgressState;
import dji.common.flightcontroller.accesslocker.FormattingState;
import dji.common.flightcontroller.accesslocker.UserAccountInfo;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonDataLocker.DataLockerCmdType;
import dji.midware.data.model.P3.DataCommonDataLockerChangeSecurityCode;
import dji.midware.data.model.P3.DataCommonDataLockerCommonRequest;
import dji.midware.data.model.P3.DataCommonDataLockerEnabled;
import dji.midware.data.model.P3.DataCommonDataLockerRequestFormatState;
import dji.midware.data.model.P3.DataCommonDataLockerRequestStatus;
import dji.midware.data.model.P3.DataCommonDataLockerRequestVersion;
import dji.midware.data.model.P3.DataCommonDataLockerResetting;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.CallbackResult;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action1;

public class AccessLockerAbstraction extends DJISubComponentHWAbstraction {
    private static final boolean DEBUG;
    private static final String TAG;
    private Handler handler;
    private static final int lWZ;
    private static final int lXa;
    private static final int lXb;
    private static final int lXc;
    private static final int lXd;

    static {
    }

    static void Bd(String s) {
    }

    private void Ty(int v) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) {
        return integer0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIError0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIError0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.7 implements InnerCallback {
            final AccessLockerAbstraction lXe;
            final Subscriber val$subscriber;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.7(AccessLockerAbstraction accessLockerAbstraction0, Subscriber subscriber0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, String s) {
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CallbackResult callbackResult0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        accessLockerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.10 implements DJIDataCallBack {
            final AccessLockerAbstraction lXe;
            final DataCommonDataLockerRequestStatus lXf;
            final Subscriber val$subscriber;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.10(AccessLockerAbstraction accessLockerAbstraction0, DataCommonDataLockerRequestStatus dataCommonDataLockerRequestStatus0, Subscriber subscriber0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, UserAccountInfo userAccountInfo0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, String s) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, CallbackResult callbackResult0) {
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CallbackResult callbackResult0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIError0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.11 implements DJIDataCallBack {
            final AccessLockerAbstraction lXe;
            final DataCommonDataLockerRequestFormatState lXg;
            final Subscriber val$subscriber;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.11(AccessLockerAbstraction accessLockerAbstraction0, DataCommonDataLockerRequestFormatState dataCommonDataLockerRequestFormatState0, Subscriber subscriber0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                FormattingProgressState formattingProgressState0 = FormattingProgressState.NONE;
                AccessLockerAbstraction.Bd(("get formatting state:" + this.lXg.dse() + "get error:" + this.lXg.getErrorCode()));
                DJIError dJIError0 = null;
                switch(this.lXg.dse()) {
                    case 0: {
                        formattingProgressState0 = FormattingProgressState.NONE;
                        goto label_14;
                    }
                    case 1: {
                        formattingProgressState0 = FormattingProgressState.FORMATTING;
                        goto label_14;
                    }
                    case 2: {
                        formattingProgressState0 = FormattingProgressState.SUCCESSFUL;
                        goto label_14;
                    }
                    case 3: {
                        formattingProgressState0 = FormattingProgressState.FAILURE;
                        dJIError0 = DJIAccessLockerError.getDJIError(this.lXg.getErrorCode());
                    label_14:
                        FormattingState formattingState0 = new FormattingState(formattingProgressState0, dJIError0);
                        this.val$subscriber.onNext(formattingState0);
                        this.val$subscriber.onCompleted();
                        return;
                    }
                    default: {
                        goto label_14;
                    }
                }
            }
        }

    }

    @Action("login")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, UserAccountInfo userAccountInfo0) {
        if(userAccountInfo0 == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        AccessLockerState accessLockerState0 = (AccessLockerState)CacheHelper.AJ("AccessLockerState");
        if(accessLockerState0 == AccessLockerState.NOT_INITIALIZED) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIAccessLockerError.NOT_SET_UP_ERROR);
            return;
        }
        if(accessLockerState0 == AccessLockerState.UNLOCKED) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIAccessLockerError.ALREADY_UNLOCKED);
            return;
        }
        String s = (String)CacheHelper.AJ("AccessLockerUsername");
        if(TextUtils.isEmpty(s)) {
            this.dUN().filter(new -..Lambda.AccessLockerAbstraction.EZtfZX59OWjQ3em471TnnCLO4qk(this, userAccountInfo0, dJISDKCacheHWAbstraction$InnerCallback0)).flatMap(new -..Lambda.AccessLockerAbstraction.Po5aS0mIRm55zS1tUxHTriEi6xQ(this, userAccountInfo0)).subscribe(new -..Lambda.AccessLockerAbstraction.kYcNW-b1iNR3PJTb65TLEoesmyM(this, dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        if(!s.equals(userAccountInfo0.getUsername())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIAccessLockerError.USERNAME_NOT_EXIST);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userAccountInfo0, DataLockerCmdType.VERIFY_SECURITY_CODE).subscribe(new -..Lambda.AccessLockerAbstraction.uIDyjiWLM6CskYO_nkGlisGIpyU(this, dJISDKCacheHWAbstraction$InnerCallback0));
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, String s) {
        return accessLockerAbstraction0.AY(s);
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, UserAccountInfo userAccountInfo1, CallbackResult callbackResult0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userAccountInfo0.getSecurityCode(), userAccountInfo1);
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, DataLockerCmdType dataCommonDataLocker$DataLockerCmdType0) {
        return Observable.create(new OnSubscribe(dataCommonDataLocker$DataLockerCmdType0, userAccountInfo0) {
            final AccessLockerAbstraction lXe;
            final UserAccountInfo lXk;
            final DataLockerCmdType lXm;

            public void call(Subscriber subscriber0) {
                DataCommonDataLockerEnabled dataCommonDataLockerEnabled0 = new DataCommonDataLockerEnabled(this.lXm);
                dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.8.1 accessLockerAbstraction$8$10 = new DJIDataCallBack(dataCommonDataLockerEnabled0, subscriber0) {
                    final DataCommonDataLockerEnabled lXj;
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.8 lXn;
                    final Subscriber val$subscriber;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        AccessLockerAbstraction.Bd(("verify user info sucess:" + this.lXj.getResult() + " cmdType:" + this.lXn.lXm));
                        if(this.lXj.getResult() == 0xF0) {
                            this.val$subscriber.onNext(null);
                        }
                        else {
                            DJIError dJIError0 = DJIAccessLockerError.getDJIError(this.lXj.getResult());
                            this.val$subscriber.onNext(dJIError0);
                        }
                        this.val$subscriber.onCompleted();
                    }
                };
                dataCommonDataLockerEnabled0.xS(this.lXk.getUsername()).xT(this.lXk.getSecurityCode()).start(accessLockerAbstraction$8$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        });
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, CallbackResult callbackResult0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, UserAccountInfo userAccountInfo0) {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CallbackResult callbackResult0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountInfo userAccountInfo0, String s, Subscriber subscriber0) {
        if(!TextUtils.isEmpty(userAccountInfo0.getSecurityCode()) && (this.iV(userAccountInfo0.getSecurityCode()))) {
            DataCommonDataLockerChangeSecurityCode dataCommonDataLockerChangeSecurityCode0 = new DataCommonDataLockerChangeSecurityCode(DataLockerCmdType.CHANGE_SECURITY_CODE);
            dataCommonDataLockerChangeSecurityCode0.xP(userAccountInfo0.getUsername()).xQ(s).xR(userAccountInfo0.getSecurityCode()).start(new DJIDataCallBack(dataCommonDataLockerChangeSecurityCode0, subscriber0, userAccountInfo0) {
                final AccessLockerAbstraction lXe;
                final DataCommonDataLockerChangeSecurityCode lXo;
                final UserAccountInfo lXp;
                final Subscriber val$subscriber;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        subscriber0.onNext(DJIAccessLockerError.SECURITY_CODE_FORMAT_INVALID);
        subscriber0.onCompleted();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessLockerAbstraction accessLockerAbstraction0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CallbackResult callbackResult0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(callbackResult0.getError() != null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, callbackResult0.getError());
            return false;
        }
        if(!callbackResult0.getValue().equals(s)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIAccessLockerError.USERNAME_NOT_EXIST);
            return false;
        }
        return true;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, UserAccountInfo userAccountInfo0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.4 implements DJIDataCallBack {
            final AccessLockerAbstraction lXe;
            final DataCommonDataLockerEnabled lXj;
            final UserAccountInfo lXk;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.4(AccessLockerAbstraction accessLockerAbstraction0, DataCommonDataLockerEnabled dataCommonDataLockerEnabled0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, UserAccountInfo userAccountInfo0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, UserAccountInfo userAccountInfo0, UserAccountInfo userAccountInfo1) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void aA(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.2 implements DJIDataCallBack {
            final AccessLockerAbstraction lXe;
            final DataCommonDataLockerRequestVersion lXi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.2(DataCommonDataLockerRequestVersion dataCommonDataLockerRequestVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                AccessLockerAbstraction.this = accessLockerAbstraction0;
                this.lXi = dataCommonDataLockerRequestVersion0;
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

    public void aB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.3 implements DJIDataCallBack {
            final AccessLockerAbstraction lXe;
            final DataCommonDataLockerRequestStatus lXf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.3(AccessLockerAbstraction accessLockerAbstraction0, DataCommonDataLockerRequestStatus dataCommonDataLockerRequestStatus0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aC(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.5 implements DJIDataCallBack {
            final AccessLockerAbstraction lXe;
            final DataCommonDataLockerResetting lXl;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.5(AccessLockerAbstraction accessLockerAbstraction0, DataCommonDataLockerResetting dataCommonDataLockerResetting0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private Observable dUN() {
        return Observable.create(new -..Lambda.AccessLockerAbstraction.Q4OnCNvu3anOvyNCN3NZ140Q4Ow(this));
    }

    private Observable dUO() {
        return Observable.create(new -..Lambda.AccessLockerAbstraction.7cUvjS1jnsCP3y7uFE24YTfp5V8(this));
    }

    private Observable dUP() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
        DJIEventBusUtil.fj(this);
        Handler handler0 = this.handler;
        if(handler0 != null) {
            handler0.removeCallbacksAndMessages(null);
        }
        super.destroy();
    }

    private static void eW(String s) {
    }

    private static Observable fm(Object object0) {
    }

    private void fn(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, this.AY("AccessLockerState"));
    }

    private static Observable fo(Object object0) {
    }

    private boolean iV(String s) {
    }

    public static void lambda$7cUvjS1jnsCP3y7uFE24YTfp5V8(AccessLockerAbstraction accessLockerAbstraction0, Subscriber subscriber0) {
    }

    public static Observable lambda$AMqxQzLAagGVnVJSrsP5SptFN8E(Object object0) {
    }

    public static Observable lambda$AdmIAdfqInVrPEGbJ8fMOPKCzdA(Observable observable0) {
    }

    public static void lambda$BEyE3DDtOFnREf_z90L2GZd-UM8(AccessLockerAbstraction accessLockerAbstraction0, UserAccountInfo userAccountInfo0, String s, Subscriber subscriber0) {
    }

    public static Boolean lambda$EZtfZX59OWjQ3em471TnnCLO4qk(AccessLockerAbstraction accessLockerAbstraction0, UserAccountInfo userAccountInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CallbackResult callbackResult0) {
    }

    public static Boolean lambda$GGZ0tZ9Xx34JhGGl90ZyB-HBkfw(AccessLockerAbstraction accessLockerAbstraction0, UserAccountInfo userAccountInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CallbackResult callbackResult0) {
    }

    public static Observable lambda$GXF8p_IeQF940t4zr1cW32j9ocw(AccessLockerAbstraction accessLockerAbstraction0, UserAccountInfo userAccountInfo0, UserAccountInfo userAccountInfo1, CallbackResult callbackResult0) {
        return accessLockerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userAccountInfo0, userAccountInfo1, callbackResult0);
    }

    public static void lambda$LoWGv2xNKx0tePx1XdYDR5hBTic(AccessLockerAbstraction accessLockerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    public static Observable lambda$Po5aS0mIRm55zS1tUxHTriEi6xQ(AccessLockerAbstraction accessLockerAbstraction0, UserAccountInfo userAccountInfo0, CallbackResult callbackResult0) {
        return accessLockerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userAccountInfo0, callbackResult0);
    }

    public static void lambda$Q4OnCNvu3anOvyNCN3NZ140Q4Ow(AccessLockerAbstraction accessLockerAbstraction0, Subscriber subscriber0) {
        accessLockerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscriber0);
    }

    public static void lambda$QZR--GiglK5emHstxYro87UF0l0(AccessLockerAbstraction accessLockerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
        accessLockerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, dJIError0);
    }

    public static void lambda$UpV3wFcYQYdxHFzm6vVpxPK6Wjs(AccessLockerAbstraction accessLockerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    public static Observable lambda$XTQoKiLiQ_z6KO00iIZXiQIGQmw(Observable observable0) {
    }

    public static Object lambda$g3kTDy29ahRCgvRbRkbehSidYmk(Throwable throwable0, Integer integer0) {
    }

    public static void lambda$h4z1Qqn0yhfvPuU85uW5DMwWF7Q(AccessLockerAbstraction accessLockerAbstraction0, Subscriber subscriber0) {
    }

    public static void lambda$kYcNW-b1iNR3PJTb65TLEoesmyM(AccessLockerAbstraction accessLockerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    public static Boolean lambda$l3PAruAYkHj1rNPOiEWrncT0H18(AccessLockerAbstraction accessLockerAbstraction0, UserAccountInfo userAccountInfo0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CallbackResult callbackResult0) {
        return accessLockerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userAccountInfo0, dJISDKCacheHWAbstraction$InnerCallback0, callbackResult0);
    }

    public static Observable lambda$sXFkdxWmpq5XkZkf72GeDDeQQDQ(AccessLockerAbstraction accessLockerAbstraction0, UserAccountInfo userAccountInfo0, CallbackResult callbackResult0) {
    }

    public static Observable lambda$tgzVAxa97ojzgl7f0Q0UsyM71hs(Object object0) {
    }

    public static void lambda$uIDyjiWLM6CskYO_nkGlisGIpyU(AccessLockerAbstraction accessLockerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIError dJIError0) {
    }

    public static void lambda$vC4oe6UML08lV5VGCbn6m2RmNiE(AccessLockerAbstraction accessLockerAbstraction0, Object object0) {
    }

    public static Object lambda$yZrvxlf1OwbQ3aBg5veXbOByao8(Throwable throwable0, Integer integer0) {
    }

    public void onEvent3BackgroundThread(DataCommonDataLockerCommonRequest dataCommonDataLockerCommonRequest0) {
    }

    private void vN(boolean z) {
    }

    private void vO(boolean z) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.6 implements Action1 {
            final AccessLockerAbstraction lXe;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.6(AccessLockerAbstraction accessLockerAbstraction0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.12 {
        static final int[] lXh;

        static {
            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.12.lXh = new int[DataLockerCmdType.values().length];
            try {
                dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.12.lXh[DataLockerCmdType.VERIFYING.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.12.lXh[DataLockerCmdType.FORMATING.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }


    class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.1 extends Handler {
        final AccessLockerAbstraction lXe;

        dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.AccessLockerAbstraction.1(Looper looper0) {
            AccessLockerAbstraction.this = accessLockerAbstraction0;
            super(looper0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

