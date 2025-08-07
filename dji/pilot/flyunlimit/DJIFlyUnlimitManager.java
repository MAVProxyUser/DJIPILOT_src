package dji.pilot.flyunlimit;

import android.content.Context;
import com.dji.frame.util.V_JsonUtil;
import dji.flyforbid.R.string;
import dji.internal.logics.DatabaseAvailabilityCentralController;
import dji.midware.data.forbid.UnlimitAreaRecordElement;
import dji.midware.data.forbid.db.FlyfrbInfoDbManager;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.sdk.AES;
import dji.midware.util.ContextUtil;
import dji.nfz.AccManager;
import dji.nfz.DJIFUErrorCode;
import dji.pilot.flyunlimit.interfaces.CommonHttpCallback;
import dji.pilot.flyunlimit.interfaces.DJIUnlimitCallback;
import dji.pilot.flyunlimit.interfaces.DJIUnlockConfirmCallback;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallbackWith;
import dji.pilot.flyunlimit.interfaces.GetUnlockListCallback;
import dji.pilot.flyunlimit.jsonbean.DJILicenseUnlockListResult.ListData;
import dji.pilot.flyunlimit.jsonbean.DJILicenseUnlockListResult;
import dji.pilot.flyunlimit.jsonbean.SDKUnlockListItem;
import dji.pilot.flyunlimit.jsonbean.UnlockListItem;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.ArrayList;

public class DJIFlyUnlimitManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OfflineUnlockDataType extends Enum {
        public static final enum OfflineUnlockDataType LICENSE_UNLOCK;
        public static final enum OfflineUnlockDataType OLD_GEO_UNLOCK;
        private static final OfflineUnlockDataType[] lyM;

        static {
        }

        private OfflineUnlockDataType(String s, int v) {
        }

        public static OfflineUnlockDataType valueOf(String s) {
        }

        public static OfflineUnlockDataType[] values() {
            return (OfflineUnlockDataType[])OfflineUnlockDataType.lyM.clone();
        }
    }

    private static final String TAG;
    public static final String lyD;
    private static String lyE;
    private static DJIFlyUnlimitManager lyF;
    private FlyUnlockPipeline lyG;
    private String lyH;
    private Context mContext;
    private int mErrorCode;

    static {
    }

    private DJIFlyUnlimitManager(Context context0) {
        this.mContext = null;
        this.mErrorCode = 0;
        this.lyH = "";
        this.mContext = context0.getApplicationContext();
        this.lyG = new FlyUnlockPipeline();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlyUnlimitManager dJIFlyUnlimitManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, DJIUnlimitCallback dJIUnlimitCallback0, Context context0) {

        class dji.pilot.flyunlimit.DJIFlyUnlimitManager.1 extends AjaxCallBack {
            final DJIUnlimitCallback jMX;
            final DJIFlyUnlimitManager lyI;

            dji.pilot.flyunlimit.DJIFlyUnlimitManager.1(DJIFlyUnlimitManager dJIFlyUnlimitManager0, DJIUnlimitCallback dJIUnlimitCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetUnlockListCallback getUnlockListCallback0) {

        class dji.pilot.flyunlimit.DJIFlyUnlimitManager.5 implements Callback {
            final DJIFlyUnlimitManager lyI;
            final GetUnlockListCallback lyK;

            dji.pilot.flyunlimit.DJIFlyUnlimitManager.5(DJIFlyUnlimitManager dJIFlyUnlimitManager0, GetUnlockListCallback getUnlockListCallback0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
                if(!response0.isSuccessful()) {
                    GetUnlockListCallback getUnlockListCallback0 = this.lyK;
                    if(getUnlockListCallback0 != null) {
                        getUnlockListCallback0.kL(response0.message());
                    }
                    NFZLogUtil.LOGD(("getLicenseAreaList onFailure: " + response0.message()));
                    DatabaseAvailabilityCentralController.getInstance().stopUpdatingUnlockedFlyZone();
                    return;
                }
                String s = response0.body().string();
                DJILicenseUnlockListResult dJILicenseUnlockListResult0 = (DJILicenseUnlockListResult)V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, DJILicenseUnlockListResult.class);
                NFZLogUtil.LOGD(("getLicenseAreaList onSuccess: " + s));
                if(dJILicenseUnlockListResult0 == null) {
                    NFZLogUtil.LOGD("getLicenseAreaList result null");
                    GetUnlockListCallback getUnlockListCallback1 = this.lyK;
                    if(getUnlockListCallback1 != null) {
                        getUnlockListCallback1.kL(DJIFlyUnlimitManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyI).getString(string.nfz_unlimit_fail_toast_txt) + 300);
                    }
                    return;
                }
                if(dJILicenseUnlockListResult0.signature != null && !dJILicenseUnlockListResult0.signature.equals(AES.encryptHmacSha256(("" + dJILicenseUnlockListResult0.status + dJILicenseUnlockListResult0.time), "tcbRrxEPyPTzbZqPnH2kCfthvfj3Rpfz"))) {
                    NFZLogUtil.LOGD("getLicenseAreaList result signature wrong");
                    GetUnlockListCallback getUnlockListCallback2 = this.lyK;
                    if(getUnlockListCallback2 != null) {
                        getUnlockListCallback2.kL(DJIFUErrorCode.Illllllllllllllll(DJIFlyUnlimitManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyI), 400));
                    }
                    return;
                }
                if(dJILicenseUnlockListResult0.status == 200 && !dJILicenseUnlockListResult0.data.isEmpty()) {
                    FlyfrbInfoDbManager flyfrbInfoDbManager0 = FlyfrbInfoDbManager.getInstance();
                    ArrayList arrayList0 = new ArrayList();
                    ArrayList arrayList1 = new ArrayList();
                    for(Object object0: dJILicenseUnlockListResult0.data) {
                        ListData dJILicenseUnlockListResult$ListData0 = (ListData)object0;
                        if(dJILicenseUnlockListResult$ListData0.disable.equals("1")) {
                            continue;
                        }
                        String s1 = dJILicenseUnlockListResult$ListData0.signature;
                        if(!AES.encryptHmacSha256((dJILicenseUnlockListResult$ListData0.id + dJILicenseUnlockListResult$ListData0.account + dJILicenseUnlockListResult$ListData0.begin_at + dJILicenseUnlockListResult$ListData0.end_at + dJILicenseUnlockListResult$ListData0.country + dJILicenseUnlockListResult$ListData0.city + dJILicenseUnlockListResult$ListData0.areas_type + dJILicenseUnlockListResult$ListData0.areas_id + dJILicenseUnlockListResult$ListData0.location + dJILicenseUnlockListResult$ListData0.places + dJILicenseUnlockListResult$ListData0.type + dJILicenseUnlockListResult$ListData0.sn + dJILicenseUnlockListResult$ListData0.timezone + dJILicenseUnlockListResult$ListData0.disable + dJILicenseUnlockListResult$ListData0.status + dJILicenseUnlockListResult$ListData0.begin_time + dJILicenseUnlockListResult$ListData0.end_time + dJILicenseUnlockListResult$ListData0.os), "tcbRrxEPyPTzbZqPnH2kCfthvfj3Rpfz").equals(s1)) {
                            NFZLogUtil.LOGD(("getLicenseAreaList id: " + dJILicenseUnlockListResult$ListData0.id + " signature is wrong."));
                            GetUnlockListCallback getUnlockListCallback3 = this.lyK;
                            if(getUnlockListCallback3 == null) {
                                continue;
                            }
                            getUnlockListCallback3.kL(DJIFUErrorCode.Illllllllllllllll(DJIFlyUnlimitManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyI), 400));
                            continue;
                        }
                        String[] arr_s = dJILicenseUnlockListResult$ListData0.areas_id.split(",");
                        for(int v = 0; v < arr_s.length; ++v) {
                            UnlimitAreaRecordElement unlimitAreaRecordElement0 = new UnlimitAreaRecordElement(Integer.parseInt(arr_s[v]), dJILicenseUnlockListResult$ListData0.begin_time, dJILicenseUnlockListResult$ListData0.end_time, dJILicenseUnlockListResult$ListData0.sn, AccManager.dKm(), true);
                            if(flyfrbInfoDbManager0.findAllByWhere(UnlimitAreaRecordElement.class, "area_id=" + unlimitAreaRecordElement0.area_id).size() > 0) {
                                flyfrbInfoDbManager0.deleteByWhere(UnlimitAreaRecordElement.class, "area_id=" + unlimitAreaRecordElement0.area_id);
                            }
                            flyfrbInfoDbManager0.save(unlimitAreaRecordElement0);
                            arrayList1.add(new SDKUnlockListItem(unlimitAreaRecordElement0.area_id, dJILicenseUnlockListResult$ListData0.begin_at, dJILicenseUnlockListResult$ListData0.end_at, dJILicenseUnlockListResult$ListData0.status, dJILicenseUnlockListResult$ListData0.areas_type, dJILicenseUnlockListResult$ListData0.sn));
                        }
                        arrayList0.add(new UnlockListItem(dJILicenseUnlockListResult$ListData0.places, dJILicenseUnlockListResult$ListData0.location, dJILicenseUnlockListResult$ListData0.begin_at, dJILicenseUnlockListResult$ListData0.end_at, dJILicenseUnlockListResult$ListData0.status, dJILicenseUnlockListResult$ListData0.areas_type, dJILicenseUnlockListResult$ListData0.os, dJILicenseUnlockListResult$ListData0.sn));
                    }
                    flyfrbInfoDbManager0.deleteAll(UnlockListItem.class);
                    flyfrbInfoDbManager0.saveManyTransactions(arrayList0);
                    GetUnlockListCallback getUnlockListCallback4 = this.lyK;
                    if(getUnlockListCallback4 != null) {
                        getUnlockListCallback4.gd(arrayList1);
                    }
                    DatabaseAvailabilityCentralController.getInstance().stopUpdatingUnlockedFlyZone();
                    return;
                }
                GetUnlockListCallback getUnlockListCallback5 = this.lyK;
                if(getUnlockListCallback5 != null) {
                    getUnlockListCallback5.kL(DJIFUErrorCode.Illllllllllllllll(DJIFlyUnlimitManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyI), dJILicenseUnlockListResult0.status));
                }
                NFZLogUtil.LOGD("getLicenseAreaList result status or data wrong");
                DatabaseAvailabilityCentralController.getInstance().stopUpdatingUnlockedFlyZone();
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlyUnlimitManager dJIFlyUnlimitManager0, int v) {
        dJIFlyUnlimitManager0.mErrorCode = v;
        return v;
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlyUnlimitManager dJIFlyUnlimitManager0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlyUnlimitManager dJIFlyUnlimitManager0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, String s, int v, CommonHttpCallback commonHttpCallback0) {

        class dji.pilot.flyunlimit.DJIFlyUnlimitManager.2 extends AjaxCallBack {
            final DJIFlyUnlimitManager lyI;
            final CommonHttpCallback lyJ;

            dji.pilot.flyunlimit.DJIFlyUnlimitManager.2(CommonHttpCallback commonHttpCallback0) {
                DJIFlyUnlimitManager.this = dJIFlyUnlimitManager0;
                this.lyJ = commonHttpCallback0;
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


        class dji.pilot.flyunlimit.DJIFlyUnlimitManager.3 extends AjaxCallBack {
            final DJIFlyUnlimitManager lyI;

            dji.pilot.flyunlimit.DJIFlyUnlimitManager.3() {
                DJIFlyUnlimitManager.this = dJIFlyUnlimitManager0;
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
                NFZLogUtil.LOGD(("submitErrorReport airmap onSuccess: " + s));
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineUnlockDataType dJIFlyUnlimitManager$OfflineUnlockDataType0, GetUnlockListCallback getUnlockListCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonHttpCallback commonHttpCallback0) {

        class dji.pilot.flyunlimit.DJIFlyUnlimitManager.7 implements Callback {
            final DJIFlyUnlimitManager lyI;
            final CommonHttpCallback lyL;

            dji.pilot.flyunlimit.DJIFlyUnlimitManager.7(CommonHttpCallback commonHttpCallback0) {
                DJIFlyUnlimitManager.this = dJIFlyUnlimitManager0;
                this.lyL = commonHttpCallback0;
                super();
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUnlimitCallback dJIUnlimitCallback0, Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUnlockConfirmCallback dJIUnlockConfirmCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetUnlockListCallback getUnlockListCallback0) {

        class dji.pilot.flyunlimit.DJIFlyUnlimitManager.4 implements Callback {
            final DJIFlyUnlimitManager lyI;
            final GetUnlockListCallback lyK;

            dji.pilot.flyunlimit.DJIFlyUnlimitManager.4(DJIFlyUnlimitManager dJIFlyUnlimitManager0, GetUnlockListCallback getUnlockListCallback0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, DJIUnlockConfirmCallback dJIUnlockConfirmCallback0) {
    }

    public String dLC() {
    }

    public void dLD() {

        class dji.pilot.flyunlimit.DJIFlyUnlimitManager.6 implements Callback {
            final DJIFlyUnlimitManager lyI;

            dji.pilot.flyunlimit.DJIFlyUnlimitManager.6(DJIFlyUnlimitManager dJIFlyUnlimitManager0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public int getErrorCode() {
    }

    public static DJIFlyUnlimitManager getInstance() {
        DJIFlyUnlimitManager.getInstance(ContextUtil.getContext());
        return DJIFlyUnlimitManager.lyF;
    }

    public static DJIFlyUnlimitManager getInstance(Context context0) {
        Class class0 = DJIFlyUnlimitManager.class;
        synchronized(class0) {
            if(DJIFlyUnlimitManager.lyF == null) {
                DJIFlyUnlimitManager.lyF = new DJIFlyUnlimitManager(context0);
            }
            return DJIFlyUnlimitManager.lyF;
        }
    }
}

