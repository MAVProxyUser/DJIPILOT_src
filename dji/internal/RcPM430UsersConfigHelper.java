package dji.internal;

import dji.common.remotecontroller.C3SDRUsersConfig;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.ProRCConfigBean;
import dji.internal.remotecontroller.PM430UsersConfig.PM430RcConfigBean;
import dji.internal.remotecontroller.PM430UsersConfig.PM430RcUserBean;
import dji.internal.remotecontroller.PM430UsersConfig;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcGetButtonFunction;
import dji.midware.data.model.P3.DataRcSetButtonFunction;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.List;

public class RcPM430UsersConfigHelper extends RcC3SdrUsersConfigHelper {
    private static final String TAG;
    private final int jkE;
    private final int jkF;

    static {
    }

    public RcPM430UsersConfigHelper() {
        this.jkE = 2;
        this.jkF = 306;
        RcPM430UsersConfigHelper.jks = 2;
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    public boolean FZ(int v) {
    }

    private boolean IIllll(byte[] arr_b) {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    public boolean Mmmmmmmmmmm(String s, String s1) {
    }

    private PM430RcUserBean Wwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcPM430UsersConfigHelper rcPM430UsersConfigHelper0, byte[] arr_b) {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcPM430UsersConfigHelper.3 implements DJIDataCallBack {
            final int jkB;
            final RcPM430UsersConfigHelper jkG;
            final DJIDataCallBack jkz;

            dji.internal.RcPM430UsersConfigHelper.3(DJIDataCallBack dJIDataCallBack0, int v) {
                RcPM430UsersConfigHelper.this = rcPM430UsersConfigHelper0;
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

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {
        synchronized(this) {
            this.jkw = this.cVL();
            new DataRcSetButtonFunction().Ssssss(new byte[]{1, 0}).start(new DJIDataCallBack(dJIDataCallBack0) {
                final RcPM430UsersConfigHelper jkG;
                final DJIDataCallBack jkz;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcPM430UsersConfigHelper.2 implements DJIDataCallBack {
            final int jkB;
            final boolean jkC;
            final RcPM430UsersConfigHelper jkG;
            final DJIDataCallBack jkz;

            dji.internal.RcPM430UsersConfigHelper.2(RcPM430UsersConfigHelper rcPM430UsersConfigHelper0, boolean z, DJIDataCallBack dJIDataCallBack0, int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                byte[] arr_b = ((DataRcGetButtonFunction)object0).getRecData();
                System.arraycopy(arr_b, 0, this.jkG.jkx, 0, arr_b.length);
                if(RcPM430UsersConfigHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkG, arr_b)) {
                    this.jkG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkC, this.jkG.jkw);
                    if(this.jkC) {
                        this.jkG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkz);
                        return;
                    }
                    this.jkG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkz, object0);
                    return;
                }
                this.jkG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkC, this.jkB + 1, this.jkz);
            }
        }

    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, C3SDRUsersConfig c3SDRUsersConfig0) {
    }

    static String access$000() {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    protected int cVD() {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    protected List cVF() {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    protected ProRCConfigBean cVH() {
    }

    private PM430UsersConfig cVL() {
    }

    public PM430RcConfigBean cVM() {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    public boolean vA(String s) {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    public boolean vw(String s) {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    protected int vy(String s) {
    }

    @Override  // dji.internal.RcC3SdrUsersConfigHelper
    public boolean vz(String s) {
    }
}

