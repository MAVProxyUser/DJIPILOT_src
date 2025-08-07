package com.dji.industry.pilot.upgrade2.batterybox;

import com.dji.industry.pandora.media.FetchCompleteCallback;
import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import dji.common.batterybox.BoxType;
import dji.keysdk.BatteryBoxKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Map;

public class BatteryBoxVersionHelper {
    private static final String TAG;
    private MediaFetcher cRw;
    private final int ejd;
    private boolean gya;
    private final int gym;
    private KeyManagerDataRepository gyn;
    private BehaviorSubject gyo;
    private List gyp;
    private Map gyq;
    private CompositeDisposable gyr;
    private CompositeDisposable gys;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public BatteryBoxVersionHelper(KeyManagerDataRepository keyManagerDataRepository0) {
    }

    private void Wwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoxType boxType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoxType boxType0) {
        UpgradeLog.LOGD("BatteryBoxVersionHelper", "onBatteryBoxConnected type=" + boxType0);
        this.gyr = new CompositeDisposable();
        this.gys = new CompositeDisposable();
        this.wx(15);
        if(boxType0 == BoxType.SLOT_NUM_12) {
            for(int v = 0; v < 8; ++v) {
                BatteryBoxKey batteryBoxKey0 = BatteryBoxKey.createBigBatteryKey("Connection", v);
                if(((Boolean)this.gyn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryBoxKey0, Boolean.valueOf(false))).booleanValue()) {
                    UpgradeLog.LOGD("BatteryBoxVersionHelper", "电池连接 = true index=" + v);
                    this.ao(v, 15);
                }
                this.gyr.Wwwwwwwwwwwwwwwwwwwwwwww(this.gyn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryBoxKey0, false).map(-..Lambda.BatteryBoxVersionHelper.CPpvCwm6yRf-6BLw0x1InwVSw5o.INSTANCE).subscribe(new -..Lambda.BatteryBoxVersionHelper.x9R9vjSt40KnI63yB2nN0lHyC8M(this, v)));
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, FetchCompleteCallback fetchCompleteCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, FetchCompleteCallback fetchCompleteCallback0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FetchCompleteCallback fetchCompleteCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FetchCompleteCallback fetchCompleteCallback0, String s) throws Exception {
        UpgradeLog.LOGD(BatteryBoxVersionHelper.TAG, "fetchBatteryVersion success version=" + s + " index=" + v);
        ((BehaviorSubject)this.gyp.get(v)).onNext(s);
        this.gyq.put(Integer.valueOf(v), s);
        fetchCompleteCallback0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FetchCompleteCallback fetchCompleteCallback0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchCompleteCallback fetchCompleteCallback0, String s) throws Exception {
        UpgradeLog.LOGD(BatteryBoxVersionHelper.TAG, "fetchBatteryBoxVersion version=" + s);
        this.gyo.onNext(s);
        fetchCompleteCallback0.onComplete();
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, String s) {
    }

    private void ao(int v, int v1) {
    }

    public Observable bJB() {
    }

    public void bJC() {
        UpgradeLog.LOGD(BatteryBoxVersionHelper.TAG, "refreshBatteryBoxVersion");
        BatteryBoxKey batteryBoxKey0 = BatteryBoxKey.create("FirmwareVersion");
        KeyManager.getInstance().removeKey(batteryBoxKey0);
        this.wx(15);
    }

    private static Boolean cA(Object object0) throws Exception {
    }

    private static String cx(Object object0) throws Exception {
    }

    private static String cy(Object object0) throws Exception {
    }

    private static Boolean cz(Object object0) throws Exception {
    }

    public static String lambda$1CSYqv9ooeN7c19xeTCaIn0nLqU(Object object0) {
        return (String)object0;
    }

    public static String lambda$B4kAhzEFfdQKDcW5VdlRtRAn4Ss(Object object0) {
    }

    public static Boolean lambda$CPpvCwm6yRf-6BLw0x1InwVSw5o(Object object0) {
    }

    public static void lambda$LNDAOgtaAEsA3cmfO7Na2Jgt_QU(BatteryBoxVersionHelper batteryBoxVersionHelper0, int v, FetchCompleteCallback fetchCompleteCallback0, String s) {
    }

    public static Boolean lambda$MHYU7VOWNIT86E_yChiDTOxZtRI(Object object0) {
    }

    public static void lambda$Ntbo2pWa7_OgYwtZFBeJJb7mQRM(BatteryBoxVersionHelper batteryBoxVersionHelper0, int v, int v1, FetchCompleteCallback fetchCompleteCallback0, Throwable throwable0) {
    }

    public static void lambda$WvmGPA7Z1omX7YCZ1TRbzivw8Ow(BatteryBoxVersionHelper batteryBoxVersionHelper0, int v, int v1, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$lV6uTmDSE4pgj52LZhXGRFU7UDE(BatteryBoxVersionHelper batteryBoxVersionHelper0, DJIKey dJIKey0, Boolean boolean0) {
    }

    public static void lambda$xP-7Y6vezQC2Uv12Rzu8Jvi9JLY(BatteryBoxVersionHelper batteryBoxVersionHelper0, int v, FetchCompleteCallback fetchCompleteCallback0, Throwable throwable0) {
    }

    public static void lambda$xf1nn3uGFIaYG1OUTw2k4syF-Do(BatteryBoxVersionHelper batteryBoxVersionHelper0, int v, FetchCompleteCallback fetchCompleteCallback0) {
        batteryBoxVersionHelper0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, fetchCompleteCallback0);
    }

    public Observable wv(int v) {
    }

    public void ww(int v) {
    }

    private void wx(int v) {
    }
}

