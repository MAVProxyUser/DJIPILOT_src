package dji.data.upgrade.logic;

import android.content.Context;
import com.dji.api.FlyForbidHttpApi;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.data.upgrade.models.ForceDbUpgradeVersionInfo;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.forbid.DJIFlyForbidController.FlyfrbDatabaseInitEvent;
import dji.midware.data.forbid.db.FlyfrbInfoDbManager;
import dji.midware.data.forbid.model.IFlyfrbInfoDbTable;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.pilot.aes.AES;
import dji.pilot.flyunlimit.util.FlyfrbHttpHelper;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.List;

public class ForceDataUpgradeManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ForceFrbDataUpgradeFlag extends Enum {
        public static final enum ForceFrbDataUpgradeFlag FALSE;
        public static final enum ForceFrbDataUpgradeFlag TRUE;
        private static final ForceFrbDataUpgradeFlag[] iUV;

        static {
            ForceFrbDataUpgradeFlag.TRUE = new ForceFrbDataUpgradeFlag("TRUE", 0);
            ForceFrbDataUpgradeFlag.FALSE = new ForceFrbDataUpgradeFlag("FALSE", 1);
            ForceFrbDataUpgradeFlag.iUV = new ForceFrbDataUpgradeFlag[]{ForceFrbDataUpgradeFlag.TRUE, ForceFrbDataUpgradeFlag.FALSE};
        }

        private ForceFrbDataUpgradeFlag(String s, int v) {
        }

        public static ForceFrbDataUpgradeFlag valueOf(String s) {
        }

        public static ForceFrbDataUpgradeFlag[] values() {
        }
    }

    private String TAG;
    private static ForceDataUpgradeManager iUN;
    private FlyfrbInfoDbManager iUO;
    private boolean iUP;
    private String iUQ;
    private Runnable iUR;
    private Context mContext;

    ForceDataUpgradeManager(Context context0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForceDataUpgradeManager forceDataUpgradeManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForceDataUpgradeManager forceDataUpgradeManager0, IFlyfrbInfoDbTable iFlyfrbInfoDbTable0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFlyfrbInfoDbTable iFlyfrbInfoDbTable0, String s) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, boolean z, boolean z1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    public boolean Zz(String s, String s1) {
    }

    private void Zzz(String s, String s1) {
    }

    public boolean cOA() {
    }

    public void cOB() {
    }

    public void cOC() {
        List list0 = this.iUO.findAll(ForceDbUpgradeVersionInfo.class);
        if(list0 != null && list0.size() != 0) {
            String s = "";
            for(Object object0: list0) {
                s = s + ((ForceDbUpgradeVersionInfo)object0).remote_db_version + ",";
            }
            String s1 = s.substring(0, s.length() - 1);
            long v = System.currentTimeMillis() / 1000L;
            Request request0 = FlyfrbHttpHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpUrl.parse(FlyForbidHttpApi.LS()).newBuilder().addQueryParameter("version", s1).addQueryParameter("timestamp", String.valueOf(v)).addQueryParameter("signature", AES.encryptHmacSha256(("" + s1 + v), "YTS7yyTAkmHkMwut")).build(), "GET", FlyforbidUtils.getCurTimeStamp(this.mContext), "").build();
            FlyfrbHttpHelper.PH().newCall(request0).enqueue(new Callback(v, list0) {
                final long iUS;
                final List iUT;
                final ForceDataUpgradeManager iUU;

                @Override  // dji.thirdparty.okhttp3.Callback
                public void onFailure(Call call0, IOException iOException0) {
                }

                @Override  // dji.thirdparty.okhttp3.Callback
                public void onResponse(Call call0, Response response0) throws IOException {
                }
            });
            return;
        }
        DJIUpConstants.Uuuuuuu(this.TAG, "fetching from server, remote version not exist");
    }

    public static ForceDataUpgradeManager getInstance(Context context0) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3BackgroundThread(FlyfrbDatabaseInitEvent dJIFlyForbidController$FlyfrbDatabaseInitEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void pl(boolean z) {
    }

    class dji.data.upgrade.logic.ForceDataUpgradeManager.2 implements Runnable {
        final ForceDataUpgradeManager iUU;

        dji.data.upgrade.logic.ForceDataUpgradeManager.2(ForceDataUpgradeManager forceDataUpgradeManager0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.data.upgrade.logic.ForceDataUpgradeManager.3 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DataCameraEvent;
        static final int[] bHJ;
        static final int[] iUI;

        static {
        }
    }

}

