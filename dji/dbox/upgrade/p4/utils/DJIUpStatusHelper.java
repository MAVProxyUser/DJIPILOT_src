package dji.dbox.upgrade.p4.utils;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeService.DJIUpP4Event;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import java.util.List;

public class DJIUpStatusHelper {
    private static final String TAG;
    private static boolean dSK;
    private static String gwq;
    private static String gws;
    private static DJIUpP4Event jal;
    private static DJIUpStatus jbA;
    private static String jbB;
    private static boolean jbC;
    private static boolean jbD;
    private static boolean jbE;
    private static boolean jbF;
    private static boolean jbG;
    private static boolean jbH;
    private static String jbI;
    private static DJIUpDeviceType jbJ;
    private static long jbK;
    private static DJIUpStatus jbL;
    private static boolean jbM;
    private static boolean jbN;
    private static boolean jbO;
    private static boolean jbP;
    public static int jbv;
    private static boolean jbw;
    private static boolean jbx;
    private static List jby;
    private static List jbz;

    static {
    }

    // String Decryptor: 2 succeeded, 0 failed
    public static boolean Gb() {
    }

    public static boolean Gh() {
    }

    public static boolean Gi() {
    }

    public static boolean Gj() {
    }

    public static boolean Gy() {
    }

    public static void Kkkkkkkkkkkkkkkkkkkkkkkkkk(boolean z, boolean z1) {
    }

    public static void Wwwwww(boolean z, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus dJIUpStatus0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus dJIUpStatus0) {
        DJIUpStatusHelper.jbA = dJIUpStatus0;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus dJIUpStatus0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpP4Event dJIUpgradeService$DJIUpP4Event0) {
        DJIUpStatusHelper.jal = dJIUpgradeService$DJIUpP4Event0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus[] arr_dJIUpStatus) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus[] arr_dJIUpStatus) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpDeviceType dJIUpDeviceType0, DJIUpListElement dJIUpListElement0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpListElement dJIUpListElement0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpStatus dJIUpStatus0) {
        if(dJIUpStatus0 == null) {
            DJIUpConstants.LOGD("DJIUpStatusHelper", "check firmware -> No exists!!! status is null");
            return false;
        }
        return DJIUpStatusHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, dJIUpStatus0.cPn(), dJIUpStatus0.cPp());
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpListElement[] arr_dJIUpListElement) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneType dataOsdGetPushCommon$DroneType0) {
    }

    public static DJIUpDeviceType aRR() {
        return DJIUpStatusHelper.jbJ;
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String ajI() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean bGt() {
    }

    public static boolean bIE() {
    }

    public static String bIS() {
    }

    public static boolean cPj() {
        DJIUpConstants.LOGD("", " isNeedLock =" + DJIUpStatusHelper.jbM);
        return DJIUpStatusHelper.jbM;
    }

    public static boolean cPt() {
    }

    public static boolean cQY() {
    }

    public static boolean cRA() {
    }

    public static boolean cRB() {
    }

    public static String cRC() {
        return DJIUpStatusHelper.jbI;
    }

    public static boolean cRD() {
    }

    public static boolean cRE() {
    }

    public static boolean cRF() {
    }

    public static boolean cRG() {
    }

    public static DJIUpP4Event cRc() {
    }

    public static boolean cRd() {
    }

    public static boolean cRe() {
    }

    public static boolean cRf() {
    }

    public static boolean cRg() {
    }

    public static boolean cRh() {
    }

    public static boolean cRi() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String cRj() {
    }

    public static DJIUpStatus cRk() {
    }

    private static DJIUpStatus cRl() {
    }

    public static boolean cRm() {
    }

    public static boolean cRn() {
    }

    public static int cRo() {
    }

    public static int cRp() {
    }

    public static List cRq() {
    }

    public static DJIUpStatus cRr() {
    }

    public static DJIUpDeviceType cRs() {
    }

    public static boolean cRt() {
    }

    public static DJIUpStatus cRu() {
    }

    public static List cRv() {
        return DJIUpStatusHelper.jbz;
    }

    public static boolean cRw() {
        return DJIUpStatusHelper.cRk() == DJIUpStatusHelper.cRu();
    }

    public static boolean cRx() {
    }

    public static boolean cRy() {
        return DJIUpStatusHelper.jbF;
    }

    public static boolean cRz() {
    }

    public static void pA(boolean z) {
    }

    public static void pB(boolean z) {
    }

    public static void pC(boolean z) {
    }

    public static void pD(boolean z) {
    }

    public static boolean pt(boolean z) {
    }

    public static boolean pu(boolean z) {
    }

    public static void pv(boolean z) {
        DJIUpStatusHelper.jbM = z;
    }

    public static void pw(boolean z) {
        DJIUpStatusHelper.jbN = z;
    }

    public static void px(boolean z) {
        if(z) {
            DJIUpStatusHelper.jbA = DJIUpStatusHelper.cRl();
            DJIUpStatusHelper.jbP = false;
            return;
        }
        DJIUpStatusHelper.jbA = DJIUpStatusHelper.cRu();
        DJIUpStatusHelper.jbP = true;
    }

    public static void py(boolean z) {
    }

    public static void pz(boolean z) {
    }

    public static void resetStatus() {
    }

    public static void tD(String s) {
        DJIUpStatusHelper.jbB = s;
    }

    public static void tE(String s) {
    }

    public static void tF(String s) {
    }

    public static void tG(String s) {
    }
}

