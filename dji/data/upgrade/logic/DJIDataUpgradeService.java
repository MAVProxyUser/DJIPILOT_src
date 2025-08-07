package dji.data.upgrade.logic;

import android.content.Context;
import dji.data.upgrade.basic.DataUpgradeModuleInterface.TypeDataUpgrade;
import dji.data.upgrade.basic.DataUpgradeModuleSet;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObjMonitorListener;
import dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.OnBasicDbJniListener;
import dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper.OnPreciseDbJniListener;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataFlycPushForbidDataInfos;
import dji.midware.util.BackgroundLooper;
import java.util.ArrayList;
import java.util.List;

public class DJIDataUpgradeService {
    private static final String DEFAULT_VERSION_APP_POLYGON_DB;
    private String TAG;
    private String appVersion;
    private final Context context;
    private String guT;
    private static final String guU;
    private DJIDataUpgradeListener iTY;
    private static DJIDataUpgradeService iUA;
    private String iUB;
    private boolean iUC;
    private DataUpgradeModuleSet iUD;
    private String iUE;
    private static final String iUF;
    private boolean iUG;
    private ArrayList listeners;

    private DJIDataUpgradeService(Context context0, String s) {

        class dji.data.upgrade.logic.DJIDataUpgradeService.1 implements UpAsyncObjMonitorListener {
            final DJIDataUpgradeService iUH;

            dji.data.upgrade.logic.DJIDataUpgradeService.1(DJIDataUpgradeService dJIDataUpgradeService0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNV() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNW() {
            }
        }


        class dji.data.upgrade.logic.DJIDataUpgradeService.2 implements DJIDataUpgradeListener {
            final DJIDataUpgradeService iUH;

            dji.data.upgrade.logic.DJIDataUpgradeService.2(DJIDataUpgradeService dJIDataUpgradeService0) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
                this.iUH.iUG = false;
                for(Object object0: this.iUH.listeners) {
                    ((DJIDataUpgradeListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIDataUpgradeListener$DataFailReason0);
                }
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSv() {
                for(Object object0: this.iUH.listeners) {
                    ((DJIDataUpgradeListener)object0).aSv();
                }
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSw() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSx() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void gS(boolean z) {
                for(Object object0: this.iUH.listeners) {
                    ((DJIDataUpgradeListener)object0).gS(z);
                }
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onStart() {
                this.iUH.iUG = true;
                for(Object object0: this.iUH.listeners) {
                    ((DJIDataUpgradeListener)object0).onStart();
                }
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onSuccess() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qd(int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qe(int v) {
            }
        }


        class dji.data.upgrade.logic.DJIDataUpgradeService.3 implements OnPreciseDbJniListener {
            final DJIDataUpgradeService iUH;

            dji.data.upgrade.logic.DJIDataUpgradeService.3(DJIDataUpgradeService dJIDataUpgradeService0) {
            }

            @Override  // dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper$OnPreciseDbJniListener
            public void onDbVersionChanged(String s) {
                DJIDataUpgradeService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUH, s);
            }
        }


        class dji.data.upgrade.logic.DJIDataUpgradeService.4 implements OnBasicDbJniListener {
            final DJIDataUpgradeService iUH;
            final Context val$context;

            dji.data.upgrade.logic.DJIDataUpgradeService.4(Context context0) {
                DJIDataUpgradeService.this = dJIDataUpgradeService0;
                this.val$context = context0;
                super();
            }

            @Override  // dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper$OnBasicDbJniListener
            public void onDbVersionChanged(String s) {
            }
        }

    }

    public static void Kkkkkk(Context context0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    static DataUpgradeModuleSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeService dJIDataUpgradeService0) {
    }

    static DJIDataUpgradeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeService dJIDataUpgradeService0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeService dJIDataUpgradeService0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeService dJIDataUpgradeService0, String s) {
        dJIDataUpgradeService0.appVersion = s;
        return s;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeService dJIDataUpgradeService0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ForceFrbDataUpgradeFlag forceDataUpgradeManager$ForceFrbDataUpgradeFlag0) {
    }

    public boolean bHM() {
    }

    public String bHN() {
    }

    public String bHO() {
    }

    public void bHh() {
    }

    public boolean cOl() {
    }

    private static String cOm() {
    }

    public String cOn() {
    }

    public String cOo() {
    }

    private void cOp() {
        String s = this.appVersion;
        String s1 = this.iUB;
        DJIUpConstants.Uuuuuuu(this.TAG, "aversion=" + s);
        DJIUpConstants.Uuuuuuu(this.TAG, "rversion=" + s1);
        if(s.compareTo(s1) > 0) {
            this.cOr();
            return;
        }
        if(s.compareTo(s1) < 0) {
            this.cOq();
        }
    }

    private void cOq() {
    }

    private void cOr() {
    }

    public void cOs() {
    }

    public void cOt() {
    }

    private void cOu() {
    }

    private void cOv() {
    }

    private void eG(List list0) {
    }

    public String getAppVersion() {
    }

    public static DJIDataUpgradeService getInstance() {
    }

    public void kK(boolean z) {
        BackgroundLooper.postDelayed(new Runnable() {
            final DJIDataUpgradeService iUH;

            @Override
            public void run() {
                this.iUH.iUB = null;
                DataFlycPushForbidDataInfos dataFlycPushForbidDataInfos0 = DataFlycPushForbidDataInfos.getInstance();
                if((dataFlycPushForbidDataInfos0.isGetted()) && !dataFlycPushForbidDataInfos0.isPushLosed()) {
                    DataFlycPushForbidDataInfos dataFlycPushForbidDataInfos1 = DataFlycPushForbidDataInfos.getInstance();
                    this.iUH.onEvent3BackgroundThread(dataFlycPushForbidDataInfos1);
                }
            }
        }, ((long)(z ? 3000 : 0)));
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataFlycPushForbidDataInfos dataFlycPushForbidDataInfos0) {
    }

    private void setAppVersion(String s) {
    }

    public void start() {
    }

    class dji.data.upgrade.logic.DJIDataUpgradeService.6 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DataCameraEvent;
        static final int[] bHJ;
        static final int[] iUI;

        static {
        }
    }

}

