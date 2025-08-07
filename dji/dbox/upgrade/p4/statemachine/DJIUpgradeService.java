package dji.dbox.upgrade.p4.statemachine;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import com.dji.frame.interfaces.V_CallBack;
import dji.data.upgrade.logic.DJIUpgradeWifiPrLogic;
import dji.dbox.upgrade.logics.DJIGetNewestGlassVersionLogic;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.strategy.UpgradeStrategyContext;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import java.util.Timer;
import java.util.TimerTask;

public class DJIUpgradeService {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIUpP4Event extends Enum {
        public static final enum DJIUpP4Event ConnectOther;
        public static final enum DJIUpP4Event ConnectP4MC;
        public static final enum DJIUpP4Event ConnectP4RC;
        public static final enum DJIUpP4Event Disconnect;
        private static final DJIUpP4Event[] iYZ;

        static {
        }

        private DJIUpP4Event(String s, int v) {
            super(s, v);
        }

        public static DJIUpP4Event valueOf(String s) {
        }

        public static DJIUpP4Event[] values() {
        }
    }

    private String TAG;
    private DJIUpgradeP4Manager gty;
    private Handler handler;
    private static volatile DJIUpgradeService iYI;
    private UpgradeStrategyContext iYJ;
    private static boolean iYK;
    protected static int iYL;
    private static final int iYM;
    private static final int iYN;
    private final int iYO;
    private final int iYP;
    private final int iYQ;
    private DJIGetNewestGlassVersionLogic iYR;
    private DJIUpgradeWifiPrLogic iYS;
    private boolean iYT;
    private DJICompatibilityUpgradeManager iYU;
    private Timer iYV;
    int second;

    static {
    }

    private DJIUpgradeService() {
        this.TAG = "DJIUpgradeService";
        this.iYO = 1001;
        this.iYP = 1002;
        this.iYQ = 1003;
        this.second = 0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
    }

    static UpgradeStrategyContext Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
    }

    static DJIGetNewestGlassVersionLogic Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
        dJIUpgradeService0.cQi();
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeService dJIUpgradeService0) {
        return dJIUpgradeService0.TAG;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, UpgradeStrategyContext upgradeStrategyContext0) {
    }

    public DJIUpgradeP4Manager bGk() {
    }

    public DJICompatibilityUpgradeManager cQh() {
    }

    private void cQi() {
        this.second = 0;
        Timer timer0 = this.iYV;
        if(timer0 != null) {
            timer0.cancel();
            this.iYV = null;
        }
    }

    private void cQj() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static boolean cQk() {
    }

    public static void cancelTimer() {
    }

    private void disconnect() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.3 extends TimerTask {
            final DJIUpgradeService iYW;

            dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.3(DJIUpgradeService dJIUpgradeService0) {
            }

            @Override
            public void run() {
                DJIUpConstants.LOGE(DJIUpgradeService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYW), "disconnect second=" + this.iYW.second + " isUpProgressing=" + false);
                if(this.iYW.second == DJIUpgradeService.iYL) {
                    this.iYW.gty.cQf();
                }
                DJIUpgradeService.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.iYW);
                ++this.iYW.second;
            }
        }

    }

    public static DJIUpgradeService getInstance() {
    }

    private boolean isUpgrading() {
    }

    public void onCreate(Context context0) {

        class dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.1 implements Handler.Callback {
            final DJIUpgradeService iYW;

            dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.1(DJIUpgradeService dJIUpgradeService0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }


        class dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.2 implements V_CallBack {
            final DJIUpgradeService iYW;

            dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.2(DJIUpgradeService dJIUpgradeService0) {
            }

            @Override  // com.dji.frame.interfaces.V_CallBack
            public void Ps() {

                class dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.2.1 implements Runnable {
                    final dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.2 iYX;

                    dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.2.1(dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.2 dJIUpgradeService$20) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void onDestroy() {
    }

    public void onEvent3BackgroundThread(UpgradeReDoEvent upgradeReDoEvent0) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    private void resetStatus() {
    }

    public void tA(String s) {
    }

    class dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.4 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DataCameraEvent;
        static final int[] bHJ;
        static final int[] iUI;
        static final int[] iYY;

        static {
        }
    }

}

