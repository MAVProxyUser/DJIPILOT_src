package dji.pilot.flyunlimit;

import android.content.Context;
import android.text.TextUtils;
import dji.common.DJIFlyForbidError;
import dji.flyforbid.R.string;
import dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener;
import dji.log.DJILog;
import dji.midware.broadcastReceivers.DJINetWorkReceiver;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.forbid.DJIFlyForbidController;
import dji.midware.data.forbid.db.FlyfrbInfoDbManager;
import dji.midware.data.forbid.model.FlyfrbLicenseV3GroupData;
import dji.midware.data.forbid.model.FlyfrbLicenseV3Info;
import dji.midware.data.forbid.util.FlyfrbSupportUtil;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.data.model.P3.DataADSBGetLicenseId;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.interfaces.DJIDataCallBack;
import dji.nfz.AccManager;
import dji.pilot.flyunlimit.interfaces.ApplyLicenseCallback;
import dji.pilot.flyunlimit.interfaces.DJIApplyUnlockCallback;
import dji.pilot.flyunlimit.interfaces.DJIUnlockConfirmCallback;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallbackWith;
import dji.pilot.flyunlimit.util.FUUtils.KeyVersionCmpState;
import dji.pilot.flyunlimit.util.FUUtils;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FlyUnlockPipeline {
    private static final String TAG;
    private int lyN;
    private Context mContext;
    private int mErrorCode;

    static {
    }

    private String St(int v) {
        List list0 = FlyfrbInfoDbManager.getInstance().findAllByWhere(FlyfrbLicenseV3GroupData.class, String.format(Locale.US, "id=%d", v));
        return list0 == null || (list0.isEmpty()) ? null : ((FlyfrbLicenseV3GroupData)list0.get(0)).getLicenseDataByVersion();
    }

    private KeyVersionCmpState Su(int v) {
        List list0 = FlyfrbInfoDbManager.getInstance().findAllByWhere(FlyfrbLicenseV3GroupData.class, String.format(Locale.US, "id=%d", v));
        return list0 == null || (list0.isEmpty()) ? KeyVersionCmpState.OTHER : FUUtils.zQ(((FlyfrbLicenseV3GroupData)list0.get(0)).onboard_license_v3);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0) {
        int v = flyUnlockPipeline0.lyN + 1;
        flyUnlockPipeline0.lyN = v;
        return v;
    }

    static KeyVersionCmpState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0, int v) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0) {
    }

    static FlyfrbLicenseV3Info Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0, String s, String s1, List list0) {
    }

    private FlyfrbLicenseV3Info Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, List list0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyUnlockPipeline flyUnlockPipeline0, KeyVersionCmpState fUUtils$KeyVersionCmpState0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyVersionCmpState fUUtils$KeyVersionCmpState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJIUnlockConfirmCallback dJIUnlockConfirmCallback0) {

        class dji.pilot.flyunlimit.FlyUnlockPipeline.2 implements Callback {
            final DJIUnlockConfirmCallback lyO;
            final FlyUnlockPipeline lyP;
            final List lyR;

            dji.pilot.flyunlimit.FlyUnlockPipeline.2(FlyUnlockPipeline flyUnlockPipeline0, DJIUnlockConfirmCallback dJIUnlockConfirmCallback0, List list0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {

                class dji.pilot.flyunlimit.FlyUnlockPipeline.2.1 implements Runnable {
                    final dji.pilot.flyunlimit.FlyUnlockPipeline.2 lyS;

                    dji.pilot.flyunlimit.FlyUnlockPipeline.2.1(dji.pilot.flyunlimit.FlyUnlockPipeline.2 flyUnlockPipeline$20) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(Integer.valueOf(v));
        DataADSBGetLicenseId.getInstance().setAreaIds(arrayList0).start(new DJIDataCallBack(flyfrbCommonCallbacks$CompletionCallbackWith0, arrayList0) {
            final CompletionCallbackWith jBd;
            final FlyUnlockPipeline lyP;
            final List lyU;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(((DataADSBGetLicenseId)object0).getResult() == 0) {
                    Integer integer0 = ((DataADSBGetLicenseId)object0).getLicenseId();
                    this.jBd.onSuccess(integer0);
                    return;
                }
                String s = AccManager.dKm();
                FlyfrbLicenseV3Info flyfrbLicenseV3Info0 = FlyUnlockPipeline.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyP, s, "", this.lyU);
                if(flyfrbLicenseV3Info0 != null) {
                    String s1 = FlyUnlockPipeline.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyP, flyfrbLicenseV3Info0.group_id);
                    if(TextUtils.isEmpty(s1)) {
                        this.jBd.onFailure(DJIFlyForbidError.COMMON_EXECUTION_FAILED);
                        return;
                    }
                    UnlockCompatManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, new SendEncryptedListToAircraftEventListener(flyfrbLicenseV3Info0) {
                        final FlyfrbLicenseV3Info lyW;
                        final dji.pilot.flyunlimit.FlyUnlockPipeline.5 lzd;

                        @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                        public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
                        }

                        @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                        public void onProgressChange(int v) {
                        }

                        @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                        public void onSucceed() {
                            this.lzd.jBd.onSuccess(Integer.valueOf(this.lyW.id));
                        }
                    });
                }
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUnlockConfirmCallback dJIUnlockConfirmCallback0) {

        class dji.pilot.flyunlimit.FlyUnlockPipeline.4 implements DJIDataCallBack {
            final DJIUnlockConfirmCallback lyO;
            final FlyUnlockPipeline lyP;
            final List lyU;
            final List lza;

            dji.pilot.flyunlimit.FlyUnlockPipeline.4(DJIUnlockConfirmCallback dJIUnlockConfirmCallback0, List list0, List list1) {
                FlyUnlockPipeline.this = flyUnlockPipeline0;
                this.lyO = dJIUnlockConfirmCallback0;
                this.lyU = list0;
                this.lza = list1;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(((DataADSBGetLicenseId)object0).getResult() != 0) {
                    this.lyO.wU("has no license: " + this.lyU.get(0));
                    return;
                }
                UnlockCompatManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DataADSBGetLicenseId)object0).getLicenseId(), true, new CompletionCallbackWith(((DataADSBGetLicenseId)object0)) {
                    final DataADSBGetLicenseId lzb;
                    final dji.pilot.flyunlimit.FlyUnlockPipeline.4 lzc;

                    @Override  // dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks$CompletionCallbackWith
                    public void onFailure(DJIFlyForbidError dJIFlyForbidError0) {
                    }

                    @Override  // dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks$CompletionCallbackWith
                    public void onSuccess(Object object0) {
                    }

                    public void onSuccess(List list0) {
                    }
                });
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, DJIUnlockConfirmCallback dJIUnlockConfirmCallback0) {
        if(DJIFlyForbidController.getInstance() == null) {
            if(dJIUnlockConfirmCallback0 != null) {
                dJIUnlockConfirmCallback0.wU(this.mContext.getString(string.nfz_unlimit_fail_toast_txt) + 304);
            }
            return;
        }
        DataOsdGetPushCommon dataOsdGetPushCommon0 = DataOsdGetPushCommon.getInstance();
        dataOsdGetPushCommon0.getLatitude();
        dataOsdGetPushCommon0.getLongitude();
        new ArrayList();
        if(arrayList0 != null && !arrayList0.isEmpty()) {
            List list0 = DJIFlyForbidController.getInstance().getFlyForbidElementsByIds(arrayList0);
            DJILog.d("FlyUnlockPipeline", "UNLIMIT!!! can remove area size: " + list0.size(), new Object[0]);
            if(list0.isEmpty()) {
                DJILog.d("FlyUnlockPipeline", "CANNOT UNLIMIT!!!", new Object[0]);
                this.mErrorCode = 17;
                if(dJIUnlockConfirmCallback0 == null) {
                    return;
                }
                dJIUnlockConfirmCallback0.wU(this.mContext.getString(string.nfz_unlimit_fail_toast_txt) + 301);
                return;
            }
            if(DJIFlyForbidController.useLicenseUnlock()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, new DJIApplyUnlockCallback(dJIUnlockConfirmCallback0) {
                    final DJIUnlockConfirmCallback lyO;
                    final FlyUnlockPipeline lyP;

                    @Override  // dji.pilot.flyunlimit.interfaces.DJIApplyUnlockCallback
                    public void Sv(int v) {

                        class dji.pilot.flyunlimit.FlyUnlockPipeline.1.1 implements CompletionCallbackWith {
                            final dji.pilot.flyunlimit.FlyUnlockPipeline.1 lyQ;

                            dji.pilot.flyunlimit.FlyUnlockPipeline.1.1(dji.pilot.flyunlimit.FlyUnlockPipeline.1 flyUnlockPipeline$10) {
                            }

                            @Override  // dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks$CompletionCallbackWith
                            public void onFailure(DJIFlyForbidError dJIFlyForbidError0) {
                            }

                            @Override  // dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks$CompletionCallbackWith
                            public void onSuccess(Object object0) {
                            }

                            public void onSuccess(List list0) {
                            }
                        }

                    }

                    @Override  // dji.pilot.flyunlimit.interfaces.DJIApplyUnlockCallback
                    public void dLE() {
                    }

                    @Override  // dji.pilot.flyunlimit.interfaces.DJIApplyUnlockCallback
                    public void wU(String s) {
                    }
                });
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, dJIUnlockConfirmCallback0);
            return;
        }
        if(dJIUnlockConfirmCallback0 != null) {
            dJIUnlockConfirmCallback0.wU(this.mContext.getString(string.setting_ui_flyfrb_unlock_refresh_empty) + 301);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ApplyLicenseCallback applyLicenseCallback0) {

        class dji.pilot.flyunlimit.FlyUnlockPipeline.6 implements Callback {
            final FlyUnlockPipeline lyP;
            final ApplyLicenseCallback lze;

            dji.pilot.flyunlimit.FlyUnlockPipeline.6(FlyUnlockPipeline flyUnlockPipeline0, ApplyLicenseCallback applyLicenseCallback0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJIApplyUnlockCallback dJIApplyUnlockCallback0) {

        class dji.pilot.flyunlimit.FlyUnlockPipeline.3 implements DJIDataCallBack {
            final FlyUnlockPipeline lyP;
            final DJIApplyUnlockCallback lyT;
            final List lyU;
            final List lyV;

            dji.pilot.flyunlimit.FlyUnlockPipeline.3(FlyUnlockPipeline flyUnlockPipeline0, DJIApplyUnlockCallback dJIApplyUnlockCallback0, List list0, List list1) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(((DataADSBGetLicenseId)object0).getResult() == 0) {
                    int v = ((DataADSBGetLicenseId)object0).getLicenseId();
                    this.lyT.Sv(v);
                    return;
                }
                String s = AccManager.dKm();
                String s1 = AccManager.dKo();
                FlyfrbLicenseV3Info flyfrbLicenseV3Info0 = FlyUnlockPipeline.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyP, s, s1, this.lyU);
                if(flyfrbLicenseV3Info0 != null) {
                    NFZLogUtil.savedLOGD("license unlock local exist!");
                    String s2 = FlyUnlockPipeline.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyP, flyfrbLicenseV3Info0.group_id);
                    if(TextUtils.isEmpty(s2)) {
                        KeyVersionCmpState fUUtils$KeyVersionCmpState0 = FlyUnlockPipeline.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyP, flyfrbLicenseV3Info0.group_id);
                        String s3 = FlyUnlockPipeline.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyP, fUUtils$KeyVersionCmpState0);
                        DJIApplyUnlockCallback dJIApplyUnlockCallback0 = this.lyT;
                        if(dJIApplyUnlockCallback0 != null) {
                            dJIApplyUnlockCallback0.wU(s3);
                        }
                        return;
                    }
                    UnlockCompatManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s2, new SendEncryptedListToAircraftEventListener(flyfrbLicenseV3Info0) {
                        final FlyfrbLicenseV3Info lyW;
                        final dji.pilot.flyunlimit.FlyUnlockPipeline.3 lyX;

                        @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                        public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
                        }

                        @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                        public void onProgressChange(int v) {
                        }

                        @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                        public void onSucceed() {
                            this.lyX.lyT.Sv(this.lyW.id);
                        }
                    });
                    return;
                }
                if(!DJINetWorkReceiver.cR(FlyUnlockPipeline.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyP)) && (FlyfrbSupportUtil.notSpprtGeoOnlineCheck())) {
                    NFZLogUtil.savedLOGD("license unlock local not exist!");
                    this.lyT.dLE();
                    return;
                }
                dji.pilot.flyunlimit.FlyUnlockPipeline.3.2 flyUnlockPipeline$3$20 = new ApplyLicenseCallback() {
                    final dji.pilot.flyunlimit.FlyUnlockPipeline.3 lyX;

                    {
                        dji.pilot.flyunlimit.FlyUnlockPipeline.3.this = flyUnlockPipeline$30;
                        super();
                    }

                    @Override  // dji.pilot.flyunlimit.interfaces.ApplyLicenseCallback
                    public void Kkkkkkkkkkkkkkkkkkkk(int v, String s) {

                        class dji.pilot.flyunlimit.FlyUnlockPipeline.3.2.1 implements SendEncryptedListToAircraftEventListener {
                            final int lyY;
                            final dji.pilot.flyunlimit.FlyUnlockPipeline.3.2 lyZ;

                            dji.pilot.flyunlimit.FlyUnlockPipeline.3.2.1(dji.pilot.flyunlimit.FlyUnlockPipeline.3.2 flyUnlockPipeline$3$20, int v) {
                            }

                            @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                            public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
                                NFZLogUtil.savedLOGD("handleLicenseUnlock, after applyLicenseFromServer getting data, sendEncryptedLicenseToAircraft onFail");
                                dji.pilot.flyunlimit.FlyUnlockPipeline.3.this.lyT.wU(dJIFlyForbidError0.toString());
                            }

                            @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                            public void onProgressChange(int v) {
                            }

                            @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                            public void onSucceed() {
                            }
                        }

                    }

                    @Override  // dji.pilot.flyunlimit.interfaces.ApplyLicenseCallback
                    public void wU(String s) {
                    }
                };
                this.lyP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyV, flyUnlockPipeline$3$20);
            }
        }

    }

    static String access$000() {
    }
}

