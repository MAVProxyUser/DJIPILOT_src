package dji.internal.logics.whitelist;

import android.content.Context;
import dji.common.DJIFlyForbidError;
import dji.internal.logics.whitelist.licenses.CircleUnlockAreaLicense;
import dji.internal.logics.whitelist.licenses.CountryUnlockLicense;
import dji.internal.logics.whitelist.licenses.GeoUnlockLicense;
import dji.internal.logics.whitelist.licenses.HeightUnlockLicense;
import dji.internal.logics.whitelist.licenses.LicenseType;
import dji.internal.logics.whitelist.licenses.PentagonUnlockAreaLicense;
import dji.internal.logics.whitelist.licenses.WhiteListLicense;
import dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener;
import dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener;
import dji.internal.logics.whitelist.listeners.WhiteListLicensesChangeListener;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.model.P3.DataWhiteListRequestLicense;
import dji.midware.data.model.P3.DataWhiteListSendWhiteList;
import dji.midware.data.model.P3.DataWhiteListSetLicenseEnabled;
import dji.midware.interfaces.DJIDataCallBack;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallback;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallbackWith;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.util.ArrayList;
import java.util.List;

public class DJIWhiteListManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EnableLicenseErrorType extends Enum {
        public static final enum EnableLicenseErrorType INDEX_ILLEGAL;
        public static final enum EnableLicenseErrorType LICENSE_IS_INVALID;
        public static final enum EnableLicenseErrorType LICENSE_IS_NOT_SUPPORT;
        public static final enum EnableLicenseErrorType NEED_TO_CONNECT_NETWORK;
        public static final enum EnableLicenseErrorType OPERATE_CODE_ERROR;
        public static final enum EnableLicenseErrorType REQ_ID_NOT_MATCH;
        private int data;
        private static final EnableLicenseErrorType[] jBl;

        static {
        }

        private EnableLicenseErrorType(String s, int v, int v1) {
        }

        public int value() {
            return this.data;
        }

        public static EnableLicenseErrorType valueOf(String s) {
        }

        public static EnableLicenseErrorType[] values() {
            return (EnableLicenseErrorType[])EnableLicenseErrorType.jBl.clone();
        }
    }

    private static final int SUCCESS;
    private static final String jAG;
    private static final String jAH;
    private static final String jAI;
    private static DJIWhiteListManager jAJ;
    private static final int jAK;
    private static final int jAL;
    public static final int jAM;
    public static final int jAN;
    public static final int jAO;
    public static final int jAP;
    public static final int jAQ;
    private byte[] jAR;
    private byte[] jAS;
    ArrayList jAT;
    private boolean jAU;
    private final DataWhiteListSendWhiteList jAV;
    private WhiteListLicensesChangeListener jAW;
    private Context mContext;

    static {
    }

    public DJIWhiteListManager(Context context0) {
    }

    private int GN(int v) {
    }

    private byte[] Wwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    static WhiteListLicensesChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0, DataWhiteListSetLicenseEnabled dataWhiteListSetLicenseEnabled0, ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataWhiteListSetLicenseEnabled dataWhiteListSetLicenseEnabled0, ArrayList arrayList0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0) {
        return dJIWhiteListManager0.jAS;
    }

    static WhiteListLicense Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0, DataWhiteListRequestLicense dataWhiteListRequestLicense0, int v) {
    }

    private WhiteListLicense Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataWhiteListRequestLicense dataWhiteListRequestLicense0, int v) {
        switch(dji.internal.logics.whitelist.DJIWhiteListManager.7.jBk[LicenseType.find(dataWhiteListRequestLicense0.getType()).ordinal()]) {
            case 1: {
                return new GeoUnlockLicense(dataWhiteListRequestLicense0, v);
            }
            case 2: {
                return new CircleUnlockAreaLicense(dataWhiteListRequestLicense0, v);
            }
            case 3: {
                return new CountryUnlockLicense(dataWhiteListRequestLicense0, v);
            }
            case 4: {
                return new HeightUnlockLicense(dataWhiteListRequestLicense0, v);
            }
            case 5: {
                return new PentagonUnlockAreaLicense(dataWhiteListRequestLicense0, v);
            }
            default: {
                return null;
            }
        }
    }

    static DataWhiteListSendWhiteList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0, ArrayList arrayList0) {

        class dji.internal.logics.whitelist.DJIWhiteListManager.3 implements DJIDataCallBack {
            final DJIWhiteListManager jAZ;
            final DataWhiteListRequestLicense jBb;
            final ArrayList jBc;
            final CompletionCallbackWith jBd;
            final int val$index;

            dji.internal.logics.whitelist.DJIWhiteListManager.3(DJIWhiteListManager dJIWhiteListManager0, DataWhiteListRequestLicense dataWhiteListRequestLicense0, int v, ArrayList arrayList0, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0 = this.jBd;
                if(flyfrbCommonCallbacks$CompletionCallbackWith0 != null) {
                    flyfrbCommonCallbacks$CompletionCallbackWith0.onFailure(FlyforbidUtils.getDJIFlyForbidError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0, int v, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0, ArrayList arrayList0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0, DataWhiteListSetLicenseEnabled dataWhiteListSetLicenseEnabled0, ArrayList arrayList0) {
        dJIWhiteListManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataWhiteListSetLicenseEnabled0, arrayList0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0, byte[] arr_b, int v, int v1, SendEncryptedListToAircraftEventListener sendEncryptedListToAircraftEventListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataWhiteListSetLicenseEnabled dataWhiteListSetLicenseEnabled0, ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, SendEncryptedListToAircraftEventListener sendEncryptedListToAircraftEventListener0) {

        class dji.internal.logics.whitelist.DJIWhiteListManager.1 implements DJIDataCallBack {
            final int jAX;
            final SendEncryptedListToAircraftEventListener jAY;
            final DJIWhiteListManager jAZ;
            final byte[] val$bytes;
            final int val$index;

            dji.internal.logics.whitelist.DJIWhiteListManager.1(int v, int v1, SendEncryptedListToAircraftEventListener sendEncryptedListToAircraftEventListener0, byte[] arr_b) {
                DJIWhiteListManager.this = dJIWhiteListManager0;
                this.val$index = v;
                this.jAX = v1;
                this.jAY = sendEncryptedListToAircraftEventListener0;
                this.val$bytes = arr_b;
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

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWhiteListManager dJIWhiteListManager0, byte[] arr_b) {
        dJIWhiteListManager0.jAS = arr_b;
        return arr_b;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {

        class dji.internal.logics.whitelist.DJIWhiteListManager.4 implements DJIDataCallBack {
            final DJIWhiteListManager jAZ;
            final CompletionCallbackWith jBd;
            final DataWhiteListSetLicenseEnabled jBe;

            dji.internal.logics.whitelist.DJIWhiteListManager.4(DJIWhiteListManager dJIWhiteListManager0, DataWhiteListSetLicenseEnabled dataWhiteListSetLicenseEnabled0, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteListLicensesChangeListener whiteListLicensesChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
        this.jAU = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, flyfrbCommonCallbacks$CompletionCallbackWith0, new ArrayList());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, FetchEncryptedListFromServerEventListener fetchEncryptedListFromServerEventListener0) {

        class dji.internal.logics.whitelist.DJIWhiteListManager.2 extends AjaxCallBack {
            final DJIWhiteListManager jAZ;
            final FetchEncryptedListFromServerEventListener jBa;

            dji.internal.logics.whitelist.DJIWhiteListManager.2(FetchEncryptedListFromServerEventListener fetchEncryptedListFromServerEventListener0) {
                DJIWhiteListManager.this = dJIWhiteListManager0;
                this.jBa = fetchEncryptedListFromServerEventListener0;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, CompletionCallback flyfrbCommonCallbacks$CompletionCallback0) {

        class dji.internal.logics.whitelist.DJIWhiteListManager.6 implements FetchEncryptedListFromServerEventListener {
            final DJIWhiteListManager jAZ;
            final CompletionCallback jBi;

            dji.internal.logics.whitelist.DJIWhiteListManager.6(DJIWhiteListManager dJIWhiteListManager0, CompletionCallback flyfrbCommonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void O0000000000(byte[] arr_b) {
                dji.internal.logics.whitelist.DJIWhiteListManager.6.1 dJIWhiteListManager$6$10 = new SendEncryptedListToAircraftEventListener() {
                    final dji.internal.logics.whitelist.DJIWhiteListManager.6 jBj;

                    @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                    public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
                    }

                    @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                    public void onProgressChange(int v) {
                    }

                    @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                    public void onSucceed() {
                    }
                };
                this.jAZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, dJIWhiteListManager$6$10);
            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void onProgressChange(int v) {
            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void onStart() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, z, new FetchEncryptedListFromServerEventListener(flyfrbCommonCallbacks$CompletionCallbackWith0) {
            final DJIWhiteListManager jAZ;
            final CompletionCallbackWith jBf;

            {
                DJIWhiteListManager.this = dJIWhiteListManager0;
                this.jBf = flyfrbCommonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void O0000000000(byte[] arr_b) {

                class dji.internal.logics.whitelist.DJIWhiteListManager.5.1 implements SendEncryptedListToAircraftEventListener {
                    final dji.internal.logics.whitelist.DJIWhiteListManager.5 jBg;

                    dji.internal.logics.whitelist.DJIWhiteListManager.5.1(dji.internal.logics.whitelist.DJIWhiteListManager.5 dJIWhiteListManager$50) {
                    }

                    @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                    public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
                    }

                    @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                    public void onProgressChange(int v) {
                    }

                    @Override  // dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener
                    public void onSucceed() {

                        class dji.internal.logics.whitelist.DJIWhiteListManager.5.1.1 implements CompletionCallbackWith {
                            final dji.internal.logics.whitelist.DJIWhiteListManager.5.1 jBh;

                            dji.internal.logics.whitelist.DJIWhiteListManager.5.1.1(dji.internal.logics.whitelist.DJIWhiteListManager.5.1 dJIWhiteListManager$5$10) {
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
                }

            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void onFail(DJIFlyForbidError dJIFlyForbidError0) {
                this.jBf.onFailure(dJIFlyForbidError0);
            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void onProgressChange(int v) {
            }

            @Override  // dji.internal.logics.whitelist.listeners.FetchEncryptedListFromServerEventListener
            public void onStart() {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, SendEncryptedListToAircraftEventListener sendEncryptedListToAircraftEventListener0) {
    }

    public byte[] dbr() {
    }

    public ArrayList dbs() {
        return this.jAT;
    }

    public static DJIWhiteListManager getInstance() {
    }

    public static DJIWhiteListManager getInstance(Context context0) {
        DJIWhiteListManager dJIWhiteListManager0;
        Class class0 = DJIWhiteListManager.class;
        synchronized(class0) {
            if(DJIWhiteListManager.jAJ == null) {
                DJIWhiteListManager.jAJ = new DJIWhiteListManager(context0);
            }
            dJIWhiteListManager0 = DJIWhiteListManager.jAJ;
        }
        return dJIWhiteListManager0;
    }

    public static void init(Context context0) {
    }

    public void onDestroy() {
    }

    class dji.internal.logics.whitelist.DJIWhiteListManager.7 {
        static final int[] jBk;

        static {
        }
    }

}

