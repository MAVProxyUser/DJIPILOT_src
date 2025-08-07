package dji.data.upgrade.logic;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import com.dji.frame.interfaces.V_CallBack;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager.DJIUpGetServerCfgListener;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import java.util.HashMap;
import java.util.List;

public class DJIUpgradeWifiPrLogic {
    private final String TAG;
    private final V_CallBack cbw;
    private final Context context;
    private volatile int count;
    private volatile int gAz;
    private Handler handler;
    private HashMap iUJ;
    private boolean iUK;

    public DJIUpgradeWifiPrLogic(Context context0, V_CallBack v_CallBack0) {

        class dji.data.upgrade.logic.DJIUpgradeWifiPrLogic.1 implements Handler.Callback {
            final DJIUpgradeWifiPrLogic iUL;

            dji.data.upgrade.logic.DJIUpgradeWifiPrLogic.1(DJIUpgradeWifiPrLogic dJIUpgradeWifiPrLogic0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeWifiPrLogic dJIUpgradeWifiPrLogic0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeWifiPrLogic dJIUpgradeWifiPrLogic0) {
        return dJIUpgradeWifiPrLogic0.TAG;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeWifiPrLogic dJIUpgradeWifiPrLogic0) {
    }

    public void cOw() {
    }

    private void cOx() {
    }

    private void cOy() {

        class dji.data.upgrade.logic.DJIUpgradeWifiPrLogic.2 implements DJIUpGetServerCfgListener {
            final DJIUpgradeWifiPrLogic iUL;
            final String iUM;

            dji.data.upgrade.logic.DJIUpgradeWifiPrLogic.2(DJIUpgradeWifiPrLogic dJIUpgradeWifiPrLogic0, String s) {
            }

            @Override  // dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager$DJIUpGetServerCfgListener
            public void eH(List list0) {
                this.iUL.cOz();
                DJIUpConstants.Cccccccccc(DJIUpgradeWifiPrLogic.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUL), "WifiPrLogic getSuc pid=" + this.iUM);
            }

            @Override  // dji.dbox.upgrade.p4.server.DJIUpGetServerCfgManager$DJIUpGetServerCfgListener
            public void td(String s) {
            }
        }

    }

    private void cOz() {
    }

    public void onDestroy() {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    class dji.data.upgrade.logic.DJIUpgradeWifiPrLogic.3 {
        static final int[] iUI;

        static {
        }
    }

}

