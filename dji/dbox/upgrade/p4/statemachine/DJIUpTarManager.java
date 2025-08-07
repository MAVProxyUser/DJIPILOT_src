package dji.dbox.upgrade.p4.statemachine;

import dji.dbox.upgrade.collectpacks.UpBaseCollector;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel.DJIUpModule;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.server.DJIUpServerManager.TarCallBack;
import dji.dbox.upgrade.p4.server.DJIUpServerManager;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DJIUpTarManager {
    private static final String TAG;

    private static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0, UpBaseCollector upBaseCollector0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0, UpBaseCollector upBaseCollector0, String s) {
        upBaseCollector0.cOJ();
        List list0 = new ArrayList();
        for(Object object0: dJIUpListElement0.cfgModel.iWJ) {
            DJIUpModule dJIUpCfgModel$DJIUpModule0 = (DJIUpModule)object0;
            DJIUpConstants.LOGD("DJIUpTarManager", "pickModules name=" + dJIUpCfgModel$DJIUpModule0.name + " getGroupList=" + upBaseCollector0.cOK() + " group=" + dJIUpCfgModel$DJIUpModule0.iWR);
            if(!upBaseCollector0.cOK().contains(dJIUpCfgModel$DJIUpModule0.iWR)) {
                continue;
            }
            ((ArrayList)list0).add(s + dJIUpCfgModel$DJIUpModule0.name);
        }
        return list0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus dJIUpStatus0, TarCallBack dJIUpServerManager$TarCallBack0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TarCallBack dJIUpServerManager$TarCallBack0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, TarCallBack dJIUpServerManager$TarCallBack0) {
    }

    public static List cPQ() {
        DJIUpStatus dJIUpStatus0 = DJIUpStatusHelper.cRr();
        DJIUpServerManager dJIUpServerManager0 = dJIUpStatus0.cPr();
        UpBaseCollector upBaseCollector0 = dJIUpStatus0.cPs();
        DJIUpListElement dJIUpListElement0 = dJIUpStatus0.cPl();
        DJIUpConstants.LOGD("DJIUpTarManager", "getUpgradeFiles deviceType=" + dJIUpStatus0.cPn());
        if(dJIUpListElement0 == null) {
            DJIUpConstants.LOGD("DJIUpTarManager", "choiceElement element==null");
            return null;
        }
        DJIUpConstants.LOGD("DJIUpTarManager", "choiceElement code=" + dJIUpStatus0.cPl().product_version);
        ArrayList arrayList0 = DJIUpTarManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIUpListElement0, upBaseCollector0);
        return dJIUpServerManager0.Wwwwwwwwwwwwwwwwwwwwwwww(dJIUpListElement0.cfgModel.iWE, arrayList0);
    }

    public static String cPR() {
    }

    public static boolean cPS() {
        return new File("").exists();
    }

    public static boolean cPT() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String cPy() {
    }
}

