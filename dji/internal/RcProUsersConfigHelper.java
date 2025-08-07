package dji.internal;

import com.dji.frame.util.V_FileUtil;
import com.dji.frame.util.V_JsonUtil;
import dji.common.remotecontroller.ProfessionalRC.ProRCConfigBean;
import dji.common.remotecontroller.ProfessionalRC.ProRCFuncMapBean;
import dji.common.remotecontroller.ProfessionalRC.ProRCUserBean;
import dji.common.remotecontroller.RcProUsersConfig;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcSetCustomFuction.ProCustomButton;
import dji.midware.data.model.P3.DataRcSetMCU407;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BytesUtil;
import dji.midware.util.ContextUtil;
import dji.sdkcache.R.raw;
import java.io.File;
import java.util.Iterator;
import java.util.List;

public class RcProUsersConfigHelper {
    private static final String TAG;
    private String filePath;
    private boolean isCached;
    private static RcProUsersConfigHelper jkH;
    private RcProUsersConfig jkI;
    private String jkJ;
    protected RcProUsersConfig jkK;
    protected static String[] jkv;
    protected byte[] jkx;
    private int retryTimes;

    static {
        RcProUsersConfigHelper.jkv = new String[]{"User 1", "User 2", "User 3", "User 4", "User 5", "User 6"};
    }

    public int Ga(int v) {
        for(Object object0: this.jkK.getUserNow().getConfigNow().getFuncMaps()) {
            ProRCFuncMapBean professionalRC$ProRCFuncMapBean0 = (ProRCFuncMapBean)object0;
            if(professionalRC$ProRCFuncMapBean0.getFuncValue() != v) {
                continue;
            }
            return professionalRC$ProRCFuncMapBean0.getBtnID();
        }
        return -1;
    }

    private ProRCUserBean IIlll(byte[] arr_b) {
    }

    public void Illllllllllllllllllllllllllll(String s, int v) {
        ((ProRCUserBean)this.jkK.getUsers().get(this.vH(s))).setConfigIndex(v);
    }

    public void Mmmmmmmmmm(String s, String s1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcProUsersConfigHelper.6 implements DJIDataCallBack {
            final RcProUsersConfigHelper jkN;
            final DJIDataCallBack jkz;

            dji.internal.RcProUsersConfigHelper.6(DJIDataCallBack dJIDataCallBack0) {
                RcProUsersConfigHelper.this = rcProUsersConfigHelper0;
                this.jkz = dJIDataCallBack0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIDataCallBack dJIDataCallBack0 = this.jkz;
                if(dJIDataCallBack0 != null) {
                    dJIDataCallBack0.onFailure(ccode0);
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcProUsersConfigHelper.5 implements DJIDataCallBack {
            final DataRcSetMCU407 jkL;
            final RcProUsersConfigHelper jkN;
            final DJIDataCallBack jkz;

            dji.internal.RcProUsersConfigHelper.5(RcProUsersConfigHelper rcProUsersConfigHelper0, DataRcSetMCU407 dataRcSetMCU4070, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcProUsersConfigHelper.3 implements DJIDataCallBack {
            final RcProUsersConfigHelper jkN;
            final DJIDataCallBack jkz;

            dji.internal.RcProUsersConfigHelper.3(RcProUsersConfigHelper rcProUsersConfigHelper0, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJIDataCallBack dJIDataCallBack0 = this.jkz;
                if(dJIDataCallBack0 != null) {
                    dJIDataCallBack0.onSuccess(object0);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcProUsersConfigHelper.4 implements DJIDataCallBack {
            final DataRcSetMCU407 jkL;
            final RcProUsersConfigHelper jkN;
            final DJIDataCallBack jkz;
            final int val$index;

            dji.internal.RcProUsersConfigHelper.4(RcProUsersConfigHelper rcProUsersConfigHelper0, DataRcSetMCU407 dataRcSetMCU4070, DJIDataCallBack dJIDataCallBack0, int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.jkL.dwQ().equals(BytesUtil.Kkkkkkkkkkkkkkkkkkkk(this.jkL.dwP()))) {
                    RcProUsersConfigHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkN, 0);
                    this.jkN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkz);
                    return;
                }
                if(RcProUsersConfigHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkN) <= 5) {
                    RcProUsersConfigHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkN);
                    this.jkN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$index, this.jkz);
                    return;
                }
                RcProUsersConfigHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jkN, 0);
                DJIDataCallBack dJIDataCallBack0 = this.jkz;
                if(dJIDataCallBack0 != null) {
                    dJIDataCallBack0.onFailure(null);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProUsersConfigHelper rcProUsersConfigHelper0) {
        int v = rcProUsersConfigHelper0.retryTimes;
        rcProUsersConfigHelper0.retryTimes = v + 1;
        return v;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcProUsersConfigHelper.2 implements DJIDataCallBack {
            final int jkM;
            final RcProUsersConfigHelper jkN;
            final int jkO;
            final DJIDataCallBack jkz;

            dji.internal.RcProUsersConfigHelper.2(RcProUsersConfigHelper rcProUsersConfigHelper0, int v, int v1, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProUsersConfigHelper rcProUsersConfigHelper0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProUsersConfigHelper rcProUsersConfigHelper0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProUsersConfig rcProUsersConfig0) {
        if(rcProUsersConfig0.getUsers() != null && rcProUsersConfig0.getUsers().size() > 0 && rcProUsersConfig0.getUsers().get(0) != null && rcProUsersConfig0.getUserNow() != null) {
            Iterator iterator0 = rcProUsersConfig0.getUsers().iterator();
        label_2:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                if(((ProRCUserBean)object0).getUsername() != null && ((ProRCUserBean)object0).getUsername().length() > 0 && ((ProRCUserBean)object0).getUsername().charAt(0) != 0) {
                    Iterator iterator1 = ((ProRCUserBean)object0).getConfigs().iterator();
                    while(true) {
                    label_6:
                        if(!iterator1.hasNext()) {
                            continue label_2;
                        }
                        Object object1 = iterator1.next();
                        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ProRCConfigBean)object1))) {
                            goto label_6;
                        }
                        return false;
                    }
                }
                return false;
            }
            return true;
        }
        return false;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProUsersConfigHelper rcProUsersConfigHelper0, DJIDataCallBack dJIDataCallBack0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIDataCallBack dJIDataCallBack0) {

        class dji.internal.RcProUsersConfigHelper.1 implements DJIDataCallBack {
            final DataRcSetMCU407 jkL;
            final int jkM;
            final RcProUsersConfigHelper jkN;
            final DJIDataCallBack jkz;

            dji.internal.RcProUsersConfigHelper.1(RcProUsersConfigHelper rcProUsersConfigHelper0, DataRcSetMCU407 dataRcSetMCU4070, int v, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, ProCustomButton dataRcSetCustomFuction$ProCustomButton0, int v1) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProRCConfigBean professionalRC$ProRCConfigBean0) {
        Iterator iterator0 = professionalRC$ProRCConfigBean0.getFuncMaps().iterator();
        int v;
        for(v = 0; iterator0.hasNext(); v += ((ProRCFuncMapBean)object0).getFuncValue()) {
            Object object0 = iterator0.next();
        }
        return v != 0;
    }

    public void aLi() {
    }

    public String cVG() {
    }

    public RcProUsersConfig cVN() {
    }

    public RcProUsersConfig cVO() {
    }

    public void cVP() {
        this.jkK = (RcProUsersConfig)V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V_FileUtil.Wwwwwww(ContextUtil.getContext(), raw.rc_pro_user), RcProUsersConfig.class);
        this.pH(true);
    }

    public String[] cVQ() {
    }

    public String[] cVR() {
    }

    public int cVS() {
        return this.vH(this.jkK.getUsernameNow());
    }

    public String[] cVT() {
        List list0 = this.jkK.getUsers();
        int v = list0.size();
        String[] arr_s = new String[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_s[v1] = ((ProRCUserBean)list0.get(v1)).getUsername();
        }
        return arr_s;
    }

    public void cVU() {
    }

    public String cVV() {
    }

    public void cVy() {
    }

    public boolean deleteFile(String s) {
    }

    public static RcProUsersConfigHelper getInstance() {
        RcProUsersConfigHelper rcProUsersConfigHelper0;
        Class class0 = RcProUsersConfigHelper.class;
        synchronized(class0) {
            if(RcProUsersConfigHelper.jkH == null) {
                RcProUsersConfigHelper.jkH = new RcProUsersConfigHelper();
            }
            rcProUsersConfigHelper0 = RcProUsersConfigHelper.jkH;
        }
        return rcProUsersConfigHelper0;
    }

    public ProRCUserBean getUserNow() {
    }

    public String getUsernameNow() {
    }

    public List getUsers() {
    }

    public boolean isCached() {
    }

    public void pH(boolean z) {
    }

    public boolean vA(String s) {
        int v = this.vH(s);
        if(v != -1 && this.jkK.getUsers().size() > 1) {
            this.jkK.getUsers().remove(v);
            if(this.jkK.getUsernameNow().equals(s)) {
                this.vG(this.cVT()[0]);
            }
            return true;
        }
        return false;
    }

    public boolean vC(String s) {
    }

    public String vD(String s) {
        String s1 = V_JsonUtil.toJson(this.jkK);
        if(!new File(this.filePath).mkdirs()) {
            return null;
        }
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.filePath, s, s1);
        return this.filePath + s;
    }

    public void vE(String s) {
    }

    public void vF(String s) {
    }

    public void vG(String s) {
    }

    public int vH(String s) {
    }

    public ProRCUserBean vI(String s) {
        int v = this.vH(s);
        return v == -1 || this.jkK.getUsers().size() <= 0 ? null : ((ProRCUserBean)this.jkK.getUsers().get(v));
    }

    public int vJ(String s) {
        int v = this.vH(s);
        return ((ProRCUserBean)this.jkK.getUsers().get(v)).getConfigIndex();
    }
}

