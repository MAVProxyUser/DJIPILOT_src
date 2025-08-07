package dji.dbox.upgrade.p4.model;

import dji.dbox.upgrade.collectpacks.UpBaseCollector;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.server.DJIUpServerManager;
import dji.midware.data.config.P3.DeviceType;
import java.util.List;

public class DJIUpStatus {
    private final String TAG;
    private DJIUpCfgModel cfgModel;
    private boolean dSL;
    private DeviceType deviceType;
    private DJIUpDeviceType iVD;
    private DJIUpServerManager iVE;
    private boolean iWS;
    private boolean iWT;
    private boolean iWU;
    private List iWV;
    private DJIUpListElement iWW;
    private DJIUpListElement iWX;
    private String iWY;
    private UpBaseCollector iWZ;
    private int iXa;

    public DJIUpStatus(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public void Fu(int v) {
    }

    public boolean Gi() {
        return this.dSL;
    }

    public static DJIUpStatus Illlllllllllllllllllllll(int v, int v1, int v2) {
    }

    public static DJIUpDeviceType Illllllllllllllllllllllll(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
        this.iWX = dJIUpListElement0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpServerManager dJIUpServerManager0) {
        this.iVE = dJIUpServerManager0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBaseCollector upBaseCollector0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
    }

    public boolean bMo() {
    }

    public boolean cPj() {
    }

    public String cPk() {
    }

    public DJIUpListElement cPl() {
    }

    public DJIUpCfgModel cPm() {
    }

    public DJIUpDeviceType cPn() {
    }

    public List cPo() {
    }

    public DJIUpListElement cPp() {
    }

    public void cPq() {
    }

    public DJIUpServerManager cPr() {
    }

    public UpBaseCollector cPs() {
    }

    public boolean cPt() {
        return this.iWT;
    }

    public String cPu() {
    }

    public int cPv() {
    }

    public void eJ(List list0) {
        this.iWV = list0;
    }

    public int getDeviceId() {
    }

    public DeviceType getDeviceType() {
    }

    public boolean isNeedVerify() {
        return this.cPn() == null || (this.cPn().isNeedVerify());
    }

    public boolean isUseMultiFile() {
    }

    public boolean isUseTar() {
    }

    public void kT(boolean z) {
    }

    public void pm(boolean z) {
    }

    public void pn(boolean z) {
    }

    public void reset() {
    }

    public void tl(String s) {
    }

    @Override
    public String toString() {
    }

    class dji.dbox.upgrade.p4.model.DJIUpStatus.1 {
        static final int[] gsv;

        static {
            dji.dbox.upgrade.p4.model.DJIUpStatus.1.gsv = new int[DJIUpDeviceType.values().length];
            try {
                dji.dbox.upgrade.p4.model.DJIUpStatus.1.gsv[DJIUpDeviceType.gl811.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.dbox.upgrade.p4.model.DJIUpStatus.1.gsv[DJIUpDeviceType.ag410.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.dbox.upgrade.p4.model.DJIUpStatus.1.gsv[DJIUpDeviceType.wm334.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

