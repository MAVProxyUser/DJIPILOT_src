package dji.internal.version;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.dji.frame.util.V_JsonUtil;
import dji.log.DJILog;
import dji.thirdparty.afinal.FinalHttp;
import dji.thirdparty.afinal.http.AjaxCallBack;

public class DJIRemoteVersionInfo extends BroadcastReceiver {
    static final class SingletonHolder {
        private static final DJIRemoteVersionInfo jNU;

        static {
        }

        static DJIRemoteVersionInfo dhc() {
        }
    }

    private static boolean DEBUG;
    private static final String TAG;
    private FinalHttp finalHttp;
    private static final String jNI;
    private static final String jNJ;
    private static final String jNK;
    private String jNL;
    private String jNM;
    private DJIModelUpgradePackList jNN;
    private DJIModelUpgradePackList jNO;
    private boolean jNP;
    private String jNQ;
    private String jNR;
    private String jNS;

    static {
    }

    private DJIRemoteVersionInfo() {
    }

    DJIRemoteVersionInfo(dji.internal.version.DJIRemoteVersionInfo.1 dJIRemoteVersionInfo$10) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0) {
        return dJIRemoteVersionInfo0.jNQ;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, String s) {
    }

    static DJIModelUpgradePackList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, DJIModelUpgradePackList dJIModelUpgradePackList0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, String s) {
        dJIRemoteVersionInfo0.jNR = s;
        return s;
    }

    static DJIModelUpgradeDate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0) {
    }

    static DJIModelUpgradePackList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, DJIModelUpgradePackList dJIModelUpgradePackList0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, String s, String s1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRemoteVersionInfo dJIRemoteVersionInfo0, boolean z) {
    }

    public void cN(Context context0) {
    }

    public DJIModelUpgradePackList dgT() {
        return this.jNN;
    }

    public DJIModelUpgradePackList dgU() {
    }

    private void dgV() {

        class dji.internal.version.DJIRemoteVersionInfo.1 extends AjaxCallBack {
            final DJIRemoteVersionInfo jNT;

            dji.internal.version.DJIRemoteVersionInfo.1(DJIRemoteVersionInfo dJIRemoteVersionInfo0) {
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

    protected void dgW() {

        class dji.internal.version.DJIRemoteVersionInfo.2 extends AjaxCallBack {
            final DJIRemoteVersionInfo jNT;

            dji.internal.version.DJIRemoteVersionInfo.2(DJIRemoteVersionInfo dJIRemoteVersionInfo0) {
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
                this.onSuccess(((String)object0));
            }

            public void onSuccess(String s) {
            }
        }

    }

    protected void dgX() {

        class dji.internal.version.DJIRemoteVersionInfo.3 extends AjaxCallBack {
            final DJIRemoteVersionInfo jNT;

            dji.internal.version.DJIRemoteVersionInfo.3() {
                DJIRemoteVersionInfo.this = dJIRemoteVersionInfo0;
                super();
            }

            private void bgr() {
            }

            public static void lambda$60cUr62wYJkFTCsK15qkz-C32ZI(dji.internal.version.DJIRemoteVersionInfo.3 dJIRemoteVersionInfo$30) {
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

    private DJIModelUpgradeDate dgY() {
    }

    private DJIModelUpgradePackList dgZ() {
    }

    private DJIModelUpgradePackList dha() {
        String s = this.wY("br_list");
        return TextUtils.isEmpty(s) ? null : ((DJIModelUpgradePackList)V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, DJIModelUpgradePackList.class));
    }

    static boolean dhb() {
        return DJIRemoteVersionInfo.DEBUG;
    }

    public static DJIRemoteVersionInfo getInstance() {
    }

    public void init(Context context0) {
    }

    private void j(String s, String s1) {
    }

    private void log(String s) {
        DJILog.d("DJIRemoteVersionInfo", s, new Object[0]);
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
    }

    private String wY(String s) {
    }
}

