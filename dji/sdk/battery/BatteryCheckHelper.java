package dji.sdk.battery;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.dji.frame.util.V_JsonUtil;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataBatteryActiveStatus;
import dji.sdk.base.BaseProduct;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class BatteryCheckHelper {
    public static class BanSN {
        public List lDB;
        public int status;

    }

    public interface DJIBatteryCheckListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BanSN arg1);

        void cZl();
    }

    private CountDownLatch countDownLatch;
    private List jOt;
    private static final String lDn;
    private static final String lDo;
    private static final int lDp;
    private static BatteryCheckHelper lDq;
    private BanSN lDr;
    private String lDs;
    private HandlerThread lDt;
    private Handler lDu;
    private boolean lDv;
    private boolean lDw;
    private DJIParamAccessListener lDx;
    private String pushSN;

    static {
    }

    private BatteryCheckHelper() {
        this.lDv = false;
        this.lDx = new DJIParamAccessListener() {
            final BatteryCheckHelper lDy;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
        this.lDt = new HandlerThread("battery validating thread");
        this.lDt.start();
        this.lDu = new Handler(this.lDt.getLooper(), new Handler.Callback() {
            final BatteryCheckHelper lDy;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        });
        this.jOt = new LinkedList();
        this.dNf();
    }

    private boolean SB(int v) throws InterruptedException {

        class dji.sdk.battery.BatteryCheckHelper.4 extends AjaxCallBack {
            final BatteryCheckHelper lDy;

            dji.sdk.battery.BatteryCheckHelper.4(BatteryCheckHelper batteryCheckHelper0) {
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
                if(s != null) {
                    BanSN batteryCheckHelper$BanSN0 = (BanSN)V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, BanSN.class);
                    DJILog.d("BatteryCheck", "battery list json string 1: " + s, true, true);
                    if(batteryCheckHelper$BanSN0 != null && batteryCheckHelper$BanSN0.status == 0) {
                        if(BatteryCheckHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lDy)) {
                            batteryCheckHelper$BanSN0.lDB.add(BatteryCheckHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lDy));
                        }
                        DJILog.d("BatteryCheck", "battery SN object: " + batteryCheckHelper$BanSN0, true, true);
                        StringBuilder stringBuilder0 = new StringBuilder();
                        stringBuilder0.append("battery SN list: ");
                        String s1 = batteryCheckHelper$BanSN0.lDB == null ? "Null" : batteryCheckHelper$BanSN0.lDB;
                        stringBuilder0.append(s1);
                        DJILog.d("BatteryCheck", stringBuilder0.toString(), true, true);
                        BatteryCheckHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lDy, batteryCheckHelper$BanSN0);
                        BatteryCheckHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lDy).post(new Runnable(s) {
                            final dji.sdk.battery.BatteryCheckHelper.4 lDA;
                            final String lDz;

                            @Override
                            public void run() {
                            }
                        });
                        BatteryCheckHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lDy, true);
                    }
                    BatteryCheckHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lDy).countDown();
                }
            }
        }

    }

    private boolean SC(int v) throws InterruptedException {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0) {
    }

    static CountDownLatch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBatteryCheckListener batteryCheckHelper$DJIBatteryCheckListener0) {
    }

    static BanSN Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0, BanSN batteryCheckHelper$BanSN0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0, String s) {
        batteryCheckHelper0.pushSN = s;
        return s;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0, int v) throws InterruptedException {
        return batteryCheckHelper0.SC(v);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCheckHelper batteryCheckHelper0, boolean z) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBatteryCheckListener batteryCheckHelper$DJIBatteryCheckListener0) {
    }

    public void clearListener() {
    }

    private String dNa() throws InterruptedException {
        this.pushSN = DataBatteryActiveStatus.getInstance().getPushSN();
        if(this.pushSN != null && !this.pushSN.equals("")) {
            return this.pushSN;
        }
        BaseProduct baseProduct0 = DJISDKManager.getInstance().getProduct();
        if(baseProduct0 != null && (baseProduct0.isConnected()) && baseProduct0.getBattery() != null) {
            this.countDownLatch = new CountDownLatch(1);
            baseProduct0.getBattery().getSerialNumber(new CompletionCallbackWith() {
                final BatteryCheckHelper lDy;

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                }

                public void onSuccess(String s) {
                }
            });
            this.countDownLatch.await(3L, TimeUnit.SECONDS);
        }
        return this.pushSN;
    }

    private void dNb() {
    }

    private String dNc() {
    }

    private void dNd() {
    }

    public boolean dNe() {
    }

    private boolean dNf() {
    }

    private void dNg() {
    }

    public void dNh() {
    }

    public void dNi() {
    }

    static String dNj() {
        return BatteryCheckHelper.lDo;
    }

    public void destroy() {
    }

    public static BatteryCheckHelper getInstance() {
    }

    public void vv(boolean z) {
    }
}

