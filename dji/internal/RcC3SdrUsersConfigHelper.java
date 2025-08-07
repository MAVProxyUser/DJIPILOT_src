package dji.internal;

import android.text.TextUtils;
import dji.common.remotecontroller.C3SDRUsersConfig;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.ProRCConfigBean;
import dji.common.remotecontroller.ProfessionalRC.ProRCFuncMapBean;
import dji.common.remotecontroller.ProfessionalRC.ProRCUserBean;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.List;

public class RcC3SdrUsersConfigHelper {
    static class Holder {
        private static RcC3SdrUsersConfigHelper jkD;

        static {
        }

        static RcC3SdrUsersConfigHelper cVK() {
        }
    }

    public static final int CONFIG_COUNT;
    private static final int DATA_LEN;
    private static final String TAG;
    private static final int USER_CONFIG_LEN;
    protected static int jks;
    private static final int jkt;
    protected static final int jku;
    private static String[] jkv;
    protected C3SDRUsersConfig jkw;
    protected byte[] jkx;
    private C3SDRUsersConfig jky;

    static {
    }

    public boolean FY(int v) {
    }

    public boolean FZ(int v) {
    }

    private ProRCUserBean IIlllll(byte[] arr_b) {
    }

    private boolean IIllllll(byte[] arr_b) {
    }

    public boolean Kk(String s, int v) {
    }

    public boolean Mmmmmmmmmmm(String s, String s1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProRCConfigBean professionalRC$ProRCConfigBean0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcC3SdrUsersConfigHelper rcC3SdrUsersConfigHelper0) {
        return rcC3SdrUsersConfigHelper0.cVI();
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcC3SdrUsersConfigHelper.2 implements DJIDataCallBack {
            final RcC3SdrUsersConfigHelper jkA;
            final int jkB;
            final DJIDataCallBack jkz;

            dji.internal.RcC3SdrUsersConfigHelper.2(DJIDataCallBack dJIDataCallBack0, int v) {
                RcC3SdrUsersConfigHelper.this = rcC3SdrUsersConfigHelper0;
                this.jkz = dJIDataCallBack0;
                this.jkB = v;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcC3SdrUsersConfigHelper.1 implements DJIDataCallBack {
            final RcC3SdrUsersConfigHelper jkA;
            final DJIDataCallBack jkz;

            dji.internal.RcC3SdrUsersConfigHelper.1(RcC3SdrUsersConfigHelper rcC3SdrUsersConfigHelper0, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0, Ccode ccode0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0, Object object0) {
        if(dJIDataCallBack0 != null) {
            dJIDataCallBack0.onSuccess(object0);
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcC3SdrUsersConfigHelper.3 implements DJIDataCallBack {
            final RcC3SdrUsersConfigHelper jkA;
            final int jkB;
            final boolean jkC;
            final DJIDataCallBack jkz;

            dji.internal.RcC3SdrUsersConfigHelper.3(boolean z, int v, DJIDataCallBack dJIDataCallBack0) {
                RcC3SdrUsersConfigHelper.this = rcC3SdrUsersConfigHelper0;
                this.jkC = z;
                this.jkB = v;
                this.jkz = dJIDataCallBack0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(C3SDRUsersConfig c3SDRUsersConfig0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, C3SDRUsersConfig c3SDRUsersConfig0) {
    }

    public void aLi() {
    }

    static String access$100() {
        return "RcC3SdrUsersConfigHelper";
    }

    public String cVA() {
        return this.getCurrentUser() == null ? null : this.getCurrentUser().getUsername();
    }

    public ProRCConfigBean cVB() {
    }

    private int cVC() {
    }

    protected int cVD() {
    }

    public String[] cVE() {
    }

    protected List cVF() {
    }

    private String cVG() {
    }

    protected ProRCConfigBean cVH() {
    }

    private boolean cVI() {
    }

    static int cVJ() {
    }

    public C3SDRUsersConfig cVx() {
    }

    public void cVy() {
    }

    public C3SDRUsersConfig cVz() {
    }

    public boolean ca(int v, int v1) {
    }

    private ProRCFuncMapBean cb(int v, int v1) {
    }

    public boolean fk(List list0) {
    }

    public int getCurrentConfigIndex() {
    }

    protected ProRCUserBean getCurrentUser() {
    }

    public int getCurrentUserIndex() {
    }

    public static RcC3SdrUsersConfigHelper getInstance() {
    }

    public int getUserCount() {
    }

    public boolean vA(String s) {
        if(TextUtils.isEmpty(s)) {
            return false;
        }
        this.FZ(this.vy(s));
        return true;
    }

    protected boolean vB(String s) {
    }

    public boolean vC(String s) {
        if(s != null && s.length() <= 12 && s.length() > 0) {
            char[] arr_c = s.toCharArray();
            int v = 0;
            while(v < arr_c.length) {
                int v1 = arr_c[v];
                if(v1 >= 0x20 && v1 <= 0x7E) {
                    ++v;
                    continue;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean vw(String s) {
    }

    private int vx(String s) {
    }

    protected int vy(String s) {
    }

    public boolean vz(String s) {
    }
}

