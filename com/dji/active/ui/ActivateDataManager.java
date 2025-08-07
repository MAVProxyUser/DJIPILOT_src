package com.dji.active.ui;

import android.content.Context;
import com.dji.active.ActivateStatusEvent;
import com.dji.active.ActiveInjectManager;
import com.dji.active.IActiveInject;

public class ActivateDataManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActivateProductType extends Enum {
        public static final enum ActivateProductType SDR;
        public static final enum ActivateProductType WIFI;
        private static final ActivateProductType[] bKq;

        static {
        }

        private ActivateProductType(String s, int v) {
        }

        public static ActivateProductType valueOf(String s) {
            return (ActivateProductType)Enum.valueOf(ActivateProductType.class, s);
        }

        public static ActivateProductType[] values() {
            return (ActivateProductType[])ActivateProductType.bKq.clone();
        }
    }

    private IActiveInject bJK;
    private static ActivateDataManager bJY;
    private String bJZ;
    private String bKa;
    private boolean bKb;
    private boolean bKc;
    private boolean bKd;
    private boolean bKe;
    private ActivateStatusEvent bKf;
    private int bKg;
    private String bKh;
    private ActivateProductType bKi;
    private String bKj;
    private boolean bKk;
    private boolean bKl;
    public boolean bKm;
    private boolean bKn;
    private boolean bKo;
    private String bKp;

    static {
    }

    private ActivateDataManager() {
        this.bJZ = "1.1";
        this.bKa = "2.0";
        this.bKb = false;
        this.bKf = ActivateStatusEvent.Unknown;
        this.bJK = ActiveInjectManager.getInstance.getActiveInject();
        this.bKi = ActivateProductType.SDR;
        this.bKj = "";
        this.bKk = false;
        this.bKn = false;
        this.bKo = false;
        this.bKp = "";
    }

    public int FR() {
        return this.bKg;
    }

    public String FW() {
    }

    public boolean IA() {
    }

    public boolean IB() {
    }

    public boolean IC() {
    }

    public ActivateStatusEvent ID() {
    }

    public boolean IE() {
    }

    public boolean Illllll(Context context0) {
    }

    public String Ip() {
    }

    public String Iq() {
    }

    public boolean Ir() {
    }

    public boolean Is() {
    }

    public boolean It() {
    }

    public boolean Iu() {
    }

    public ActivateProductType Iv() {
    }

    public String Iw() {
        return this.bKj;
    }

    public boolean Ix() {
    }

    public Boolean Iy() {
    }

    public boolean Iz() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateStatusEvent activateStatusEvent0) {
        this.bKf = activateStatusEvent0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateProductType activateDataManager$ActivateProductType0) {
    }

    public void aA(String s) {
        this.bKp = s;
    }

    public void aw(String s) {
        this.bKh = s;
    }

    public void ax(String s) {
    }

    public void ay(String s) {
    }

    public void az(String s) {
    }

    public void eK(int v) {
    }

    public String getCc() {
    }

    public static ActivateDataManager getInstance() {
    }

    public void q(boolean z) {
        this.bKb = z;
    }

    public void r(boolean z) {
        this.bKc = z;
    }

    public void s(boolean z) {
    }

    public void t(boolean z) {
    }

    public void u(boolean z) {
    }

    public void v(boolean z) {
    }

    public void w(boolean z) {
    }

    public void x(boolean z) {
    }

    public void y(boolean z) {
    }
}

