package com.dji.realname.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.dji.realname.IRealNameInject.IRealNameAreaCodeCallback;
import com.dji.realname.IRealNameInject;
import com.dji.realname.bean.DJIVerifyPhoneModel.CAACStatus;
import com.dji.realname.bean.DJIVerifyPhoneModel;
import com.dji.realname.protocol.PhoneVerifyProtocolBox.VerifyPhoneCallBack;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataFlycSetGetVerPhone.FlycPhoneStatus;
import dji.midware.data.model.P3.DataFlycSetGetVerPhone;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import dji.publics.event.ExploreEvent;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

public class DJIVerifyPhoneManager implements DJIParamAccessListener {
    public interface CheckSnPhoneCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Object[] arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel arg1, Object[] arg2);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SnPhoneStatus extends Enum {
        public static final enum SnPhoneStatus BindOk;
        public static final enum SnPhoneStatus NeedBind;
        public static final enum SnPhoneStatus NeedBindLock;
        public static final enum SnPhoneStatus NotBind;
        public static final enum SnPhoneStatus Unknown;
        int data;
        private static final SnPhoneStatus[] hhN;

        static {
        }

        private SnPhoneStatus(String s, int v, int v1) {
        }

        public static SnPhoneStatus find(int v) {
        }

        public static SnPhoneStatus valueOf(String s) {
        }

        public static SnPhoneStatus[] values() {
        }
    }

    private final String STR_AREA_CODE_CHINA;
    private String eyb;
    private String hhA;
    private int hhB;
    private String hhC;
    private boolean hhD;
    private static DJIVerifyPhoneManager hhh;
    public String hhi;
    private FlycPhoneStatus hhj;
    private static final String hhk;
    private static final String hhl;
    private static final String hhm;
    private final int hhn;
    private final int hho;
    private final int hhp;
    private DJIVerifyPhoneModel hhq;
    private boolean hhr;
    private Map hhs;
    public DJIVerifyPhoneModel hht;
    private DJISDKCacheKey hhu;
    public static final int hhv;
    public static final int hhw;
    public static final int hhx;
    private boolean hhy;
    private String hhz;
    private Context mContext;
    private Handler mHandler;
    private IRealNameInject realNameInject;

    static {
        DJIVerifyPhoneManager.hhh = new DJIVerifyPhoneManager();
    }

    public boolean FQ() {
        return this.mContext != null;
    }

    private void HB() {
        if(!DJIEventBusUtil.getDefault().isRegistered(this)) {
            DJIEventBusUtil.getDefault().register(this);
        }
    }

    public void HN() {
    }

    static FlycPhoneStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel dJIVerifyPhoneModel0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0) {
    }

    static FlycPhoneStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, FlycPhoneStatus dataFlycSetGetVerPhone$FlycPhoneStatus0) {
        dJIVerifyPhoneManager0.hhj = dataFlycSetGetVerPhone$FlycPhoneStatus0;
        return dataFlycSetGetVerPhone$FlycPhoneStatus0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SnPhoneStatus dJIVerifyPhoneManager$SnPhoneStatus0, String s, String s1) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.5 implements CheckSnPhoneCallback {
            final String bGQ;
            final DJIVerifyPhoneManager hhE;
            final SnPhoneStatus hhH;
            final String hhI;

            com.dji.realname.controller.DJIVerifyPhoneManager.5(SnPhoneStatus dJIVerifyPhoneManager$SnPhoneStatus0, String s, String s1) {
                DJIVerifyPhoneManager.this = dJIVerifyPhoneManager0;
                this.hhH = dJIVerifyPhoneManager$SnPhoneStatus0;
                this.bGQ = s;
                this.hhI = s1;
                super();
            }

            @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
            }

            @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel dJIVerifyPhoneModel0, Object[] arr_object) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, SnPhoneStatus dJIVerifyPhoneManager$SnPhoneStatus0, String s, String s1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, String s, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, DJIVerifyPhoneModel dJIVerifyPhoneModel0, Object[] arr_object) {
        dJIVerifyPhoneManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, dJIVerifyPhoneManager$CheckSnPhoneCallback0, dJIVerifyPhoneModel0, arr_object);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, String s, String s1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, String s, String s1, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, Object[] arr_object) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneManager dJIVerifyPhoneManager0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, DJIVerifyPhoneModel dJIVerifyPhoneModel0, Object[] arr_object) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.14 implements VerifyPhoneCallBack {
            final Object[] cUp;
            final DJIVerifyPhoneManager hhE;
            final CheckSnPhoneCallback hhF;
            final DJIVerifyPhoneModel hhG;

            com.dji.realname.controller.DJIVerifyPhoneManager.14(DJIVerifyPhoneModel dJIVerifyPhoneModel0, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, Object[] arr_object) {
                DJIVerifyPhoneManager.this = dJIVerifyPhoneManager0;
                this.hhG = dJIVerifyPhoneModel0;
                this.hhF = dJIVerifyPhoneManager$CheckSnPhoneCallback0;
                this.cUp = arr_object;
                super();
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, Object[] arr_object) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.12 implements Runnable {
            final Object[] cUp;
            final DJIVerifyPhoneManager hhE;
            final CheckSnPhoneCallback hhF;

            com.dji.realname.controller.DJIVerifyPhoneManager.12(DJIVerifyPhoneManager dJIVerifyPhoneManager0, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, Object[] arr_object) {
            }

            @Override
            public void run() {
                DJIVerifyPhoneModel dJIVerifyPhoneModel0 = new DJIVerifyPhoneModel();
                dJIVerifyPhoneModel0.status = SnPhoneStatus.NotBind;
                dJIVerifyPhoneModel0.caacStatus = CAACStatus.NotNeedRegister;
                this.hhF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIVerifyPhoneModel0, this.cUp);
            }
        }


        class com.dji.realname.controller.DJIVerifyPhoneManager.13 implements VerifyPhoneCallBack {
            final String bGQ;
            final Object[] cUp;
            final DJIVerifyPhoneManager hhE;
            final CheckSnPhoneCallback hhF;

            com.dji.realname.controller.DJIVerifyPhoneManager.13(DJIVerifyPhoneManager dJIVerifyPhoneManager0, String s, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, Object[] arr_object) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel dJIVerifyPhoneModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPhoneStatus dataFlycSetGetVerPhone$FlycPhoneStatus0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlycSetGetVerPhone$FlycPhoneStatus0, null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPhoneStatus dataFlycSetGetVerPhone$FlycPhoneStatus0, String s) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.7 implements DJIDataCallBack {
            final DJIVerifyPhoneManager hhE;
            final FlycPhoneStatus hhL;

            com.dji.realname.controller.DJIVerifyPhoneManager.7(DJIVerifyPhoneManager dJIVerifyPhoneManager0, FlycPhoneStatus dataFlycSetGetVerPhone$FlycPhoneStatus0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v, DJIVerifyPhoneModel dJIVerifyPhoneModel0) {
        if(this.mContext == null) {
            return;
        }
        synchronized("KEY_VER_PHONE_STORE_SN") {
            Map map0 = this.bZy();
            if(map0 == null) {
                map0 = new HashMap();
            }
            map0.put(s, dJIVerifyPhoneModel0);
            String s1 = new GsonBuilder().enableComplexMapKeySerialization().setPrettyPrinting().setDateFormat("yyyy-MM-dd HH:mm:ss").create().toJson(map0);
            DjiSharedPreferencesManager.Wwwwwwww(this.mContext, "KEY_VER_PHONE_STORE_SN", s1);
            this.hhs = null;
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, Object[] arr_object) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.11 implements IRealNameAreaCodeCallback {
            final String bGQ;
            final Object[] cUp;
            final DJIVerifyPhoneManager hhE;
            final CheckSnPhoneCallback hhF;

            com.dji.realname.controller.DJIVerifyPhoneManager.11(DJIVerifyPhoneManager dJIVerifyPhoneManager0, String s, CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0, Object[] arr_object) {
            }

            @Override  // com.dji.realname.IRealNameInject$IRealNameAreaCodeCallback
            public void Wwwwwwww(String s, boolean z) {
            }

            @Override  // com.dji.realname.IRealNameInject$IRealNameAreaCodeCallback
            public void onFailure(int v) {
                DJIVerifyPhoneManager.logRelease("get ac failure code=%s", new Object[]{v});
                CheckSnPhoneCallback dJIVerifyPhoneManager$CheckSnPhoneCallback0 = this.hhF;
                if(dJIVerifyPhoneManager$CheckSnPhoneCallback0 != null) {
                    dJIVerifyPhoneManager$CheckSnPhoneCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.cUp);
                }
            }
        }

    }

    private void Xxxxxxxxxx(String s, String s1) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.8 implements VerifyPhoneCallBack {
            final DJIVerifyPhoneManager hhE;

            com.dji.realname.controller.DJIVerifyPhoneManager.8(DJIVerifyPhoneManager dJIVerifyPhoneManager0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }


        class com.dji.realname.controller.DJIVerifyPhoneManager.9 implements VerifyPhoneCallBack {
            final String bGQ;
            final DJIVerifyPhoneManager hhE;
            final String hhI;

            com.dji.realname.controller.DJIVerifyPhoneManager.9(DJIVerifyPhoneManager dJIVerifyPhoneManager0, String s, String s1) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {

                class com.dji.realname.controller.DJIVerifyPhoneManager.9.1 implements VerifyPhoneCallBack {
                    final com.dji.realname.controller.DJIVerifyPhoneManager.9 hhM;

                    com.dji.realname.controller.DJIVerifyPhoneManager.9.1(com.dji.realname.controller.DJIVerifyPhoneManager.9 dJIVerifyPhoneManager$90) {
                    }

                    @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
                        DJIVerifyPhoneManager.logRelease("success bindByPhoneFromToken", new Object[0]);
                    }

                    @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
                    public void eN(int v) {
                    }
                }

            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    public void bZA() {
        this.realNameInject.bZm();
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static long bZB() {
    }

    public String bZC() {
    }

    public String bZD() {
    }

    public int bZE() {
    }

    public boolean bZF() {
    }

    private void bZt() {

        class com.dji.realname.controller.DJIVerifyPhoneManager.2 implements VerifyPhoneCallBack {
            final String cRq;
            final DJIVerifyPhoneManager hhE;

            com.dji.realname.controller.DJIVerifyPhoneManager.2(DJIVerifyPhoneManager dJIVerifyPhoneManager0, String s) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    private void bZu() {
    }

    private void bZv() {
    }

    public DJIVerifyPhoneModel bZw() {
        return this.hhq;
    }

    public void bZx() {
    }

    private Map bZy() {

        class com.dji.realname.controller.DJIVerifyPhoneManager.15 extends TypeToken {
            final DJIVerifyPhoneManager hhE;

            com.dji.realname.controller.DJIVerifyPhoneManager.15(DJIVerifyPhoneManager dJIVerifyPhoneManager0) {
            }
        }

    }

    private void bZz() {
        DJIVerifyPhoneManager.logRelease("onRemoteDisconnect*****************", new Object[0]);
        this.hhi = "";
        this.hht = null;
    }

    public static DJIVerifyPhoneManager getInstance() {
    }

    public void init(Context context0) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.1 extends Handler {
            final DJIVerifyPhoneManager hhE;

            com.dji.realname.controller.DJIVerifyPhoneManager.1(DJIVerifyPhoneManager dJIVerifyPhoneManager0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    public static void log(String s, Object[] arr_object) {
    }

    public static void logRelease(String s, Object[] arr_object) {
    }

    private void mD(boolean z) {
    }

    private void mE(boolean z) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.6 implements DJIDataCallBack {
            final DJIVerifyPhoneManager hhE;
            final DataFlycSetGetVerPhone hhJ;
            final boolean hhK;

            com.dji.realname.controller.DJIVerifyPhoneManager.6(DJIVerifyPhoneManager dJIVerifyPhoneManager0, DataFlycSetGetVerPhone dataFlycSetGetVerPhone0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void mF(boolean z) {

        class com.dji.realname.controller.DJIVerifyPhoneManager.10 implements CheckSnPhoneCallback {
            final DJIVerifyPhoneManager hhE;

            com.dji.realname.controller.DJIVerifyPhoneManager.10(DJIVerifyPhoneManager dJIVerifyPhoneManager0) {
            }

            @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
            }

            @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel dJIVerifyPhoneModel0, Object[] arr_object) {
                String s;
                DJIVerifyPhoneManager.logRelease("success onFlycPhoneStatusUnknown status=%s, curFlycState=%s", new Object[]{dJIVerifyPhoneModel0, DJIVerifyPhoneManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hhE)});
                if(arr_object.length > 0) {
                    s = (String)arr_object[0];
                    this.hhE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, 0x65F9FE7DL, dJIVerifyPhoneModel0);
                }
                else {
                    s = "";
                }
                if((s.equals(this.hhE.hhi)) && !TextUtils.isEmpty(this.hhE.hhi)) {
                    if(dJIVerifyPhoneModel0.status == SnPhoneStatus.BindOk) {
                        this.hhE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPhoneStatus.BindOk);
                    }
                    else if(dJIVerifyPhoneModel0.status == SnPhoneStatus.NotBind) {
                        this.hhE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPhoneStatus.NotBind);
                    }
                    else {
                        this.hhE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycPhoneStatus.NeedBind);
                    }
                }
                DJIVerifyPhoneManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hhE, false);
            }
        }

    }

    public void mG(boolean z) {
    }

    public void mH(boolean z) {
        this.hhD = z;
    }

    public String[] oK(String s) {
        String s1 = DjiSharedPreferencesManager.Wwwwwww(this.mContext, s, null);
        return s1 == null ? null : s1.split("@");
    }

    public void oL(String s) {
    }

    public boolean oM(String s) {
    }

    public void oN(String s) {
        if(!this.FQ()) {
            return;
        }
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "KEY_VER_PHONE_STORE_SN_SKIP_CAAC" + s, true);
    }

    public DJIVerifyPhoneModel oO(String s) {
    }

    public void oP(String s) {
        this.hhA = s;
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(FlycSnGetted dJIPublicObject$FlycSnGetted0) {
        if(dJIPublicObject$FlycSnGetted0 == FlycSnGetted.SUCCESS) {
            Handler handler0 = this.mHandler;
            if(handler0 != null) {
                handler0.sendEmptyMessage(0);
            }
        }
    }

    public void onEvent3MainThread(ExploreEvent exploreEvent0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void test() {

        class com.dji.realname.controller.DJIVerifyPhoneManager.3 implements CheckSnPhoneCallback {
            final DJIVerifyPhoneManager hhE;

            com.dji.realname.controller.DJIVerifyPhoneManager.3(DJIVerifyPhoneManager dJIVerifyPhoneManager0) {
            }

            @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
            }

            @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel dJIVerifyPhoneModel0, Object[] arr_object) {
            }
        }


        class com.dji.realname.controller.DJIVerifyPhoneManager.4 implements VerifyPhoneCallBack {
            final DJIVerifyPhoneManager hhE;

            com.dji.realname.controller.DJIVerifyPhoneManager.4() {
                DJIVerifyPhoneManager.this = dJIVerifyPhoneManager0;
                super();
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    public void unInit() {
    }

    public void yZ(int v) {
    }
}

