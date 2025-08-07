package dji.dbox.upgrade.p4.utils;

import com.dji.frame.util.MD5;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetCfgFile;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BytesUtil;
import dji.p4upgrade.reflect.P4InjectManager;
import dji.thirdparty.afinal.FinalHttp;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.AjaxParams;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Queue;

public class DJIP4UpgradeLogUtils {
    public interface DJIDownLogListener {
        void GU();

        void onProgress(int arg1);

        void onSuccess();
    }

    public interface DJIUpLogListener {
        void kL(String arg1);

        void onSuccess();
    }

    private int LC;
    private final Object LOCK;
    private static String TAG;
    private final String iWm;
    private FileOutputStream jaA;
    private long jaB;
    private long jaC;
    private long jaD;
    private byte[] jaE;
    private long jaF;
    private long jaG;
    private DJIDownLogListener jaH;
    private DJIUpLogListener jaI;
    private AjaxParams jaJ;
    private FinalHttp jaK;
    private static DJIP4UpgradeLogUtils jaL;
    private DJIDataCallBack jaM;
    private AjaxCallBack jaN;
    private boolean jau;
    private int jav;
    private Queue jaw;
    private Queue jax;
    private Queue jay;
    private Queue jaz;
    private int mBufferSize;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static void Wwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static DJIDownLogListener Wwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0, long v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0, long v) {
    }

    static Queue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0, long v) {
    }

    static FileOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0, FileOutputStream fileOutputStream0) {
    }

    static Queue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDownLogListener dJIP4UpgradeLogUtils$DJIDownLogListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, DJIUpLogListener dJIP4UpgradeLogUtils$DJIUpLogListener0) {
    }

    private void cQL() {
    }

    private void cQM() {
        Object object0 = this.LOCK;
        synchronized(object0) {
            this.jaw.poll();
        }
        if(this.jaw.isEmpty()) {
            boolean z = false;
            boolean z1 = false;
            for(int v = 0; !this.jax.isEmpty(); ++v) {
                if(((Boolean)this.jax.poll()).booleanValue()) {
                    StringBuilder stringBuilder0 = new StringBuilder();
                    stringBuilder0.append("Down index=");
                    stringBuilder0.append(v);
                    stringBuilder0.append(",Success");
                    z1 = true;
                }
                else {
                    StringBuilder stringBuilder1 = new StringBuilder();
                    stringBuilder1.append("Down index=");
                    stringBuilder1.append(v);
                    stringBuilder1.append(",onFailed,but may be down part!!!");
                }
            }
            File file0 = new File(DJIUpConstants.getFileName());
            if(file0.exists()) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("starDownNext finish, today log of app ");
                stringBuilder2.append(file0);
                stringBuilder2.append(" exists!, add  mUpQueue!!");
                this.jay.add(file0);
                z = true;
            }
            else {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("starDownNext finish, but today log of app ");
                stringBuilder3.append(file0);
                stringBuilder3.append("is not exists!,not nessssray add  mUpQueue!!");
            }
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("starDownNext->isExistAppLog=");
            stringBuilder4.append(z);
            stringBuilder4.append(",isExistRcOr1860log=");
            stringBuilder4.append(z1);
            if(!z && !z1) {
                DJIDownLogListener dJIP4UpgradeLogUtils$DJIDownLogListener0 = this.jaH;
                if(dJIP4UpgradeLogUtils$DJIDownLogListener0 != null) {
                    dJIP4UpgradeLogUtils$DJIDownLogListener0.GU();
                    return;
                }
            }
            else {
                if(this.jau) {
                    this.cQP();
                    return;
                }
                DJIDownLogListener dJIP4UpgradeLogUtils$DJIDownLogListener1 = this.jaH;
                if(dJIP4UpgradeLogUtils$DJIDownLogListener1 != null) {
                    dJIP4UpgradeLogUtils$DJIDownLogListener1.onSuccess();
                    return;
                }
            }
        }
        else {
            this.reset();
            this.cQL();
        }
    }

    private void cQN() throws IOException {
    }

    private File cQO() {
    }

    private void cQP() {
        if(!P4InjectManager.dKt().GH()) {
            return;
        }
        File file0 = (File)this.jay.peek();
        if(file0 == null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("error,file=");
            stringBuilder0.append(null);
            return;
        }
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("startUpLog:");
        stringBuilder1.append(DJIUpConstants.iWs);
        stringBuilder1.append(":param=[");
        stringBuilder1.append(this.jaJ.toString());
        stringBuilder1.append("]");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("file=");
        stringBuilder2.append(file0);
        try {
            this.jaJ.put("md5", BytesUtil.Llllllll(MD5.Wwwwww(file0)));
            this.jaJ.put("log", file0);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            fileNotFoundException0.printStackTrace();
            this.cQP();
            return;
        }
        this.jaK.post(DJIUpConstants.iWs, this.jaJ, this.jaN);
    }

    private void cQQ() {
    }

    public static DJIP4UpgradeLogUtils getInstance() {
    }

    private void reset() {
    }

    class dji.dbox.upgrade.p4.utils.DJIP4UpgradeLogUtils.2 extends AjaxCallBack {
        final DJIP4UpgradeLogUtils jaO;

        dji.dbox.upgrade.p4.utils.DJIP4UpgradeLogUtils.2(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
        }

        @Override  // dji.thirdparty.afinal.http.AjaxCallBack
        public void onFailure(Throwable throwable0, int v, String s) {
        }

        @Override  // dji.thirdparty.afinal.http.AjaxCallBack
        public void onLoading(long v, long v1) {
        }

        @Override  // dji.thirdparty.afinal.http.AjaxCallBack
        public void onStart(boolean z) {
        }

        @Override  // dji.thirdparty.afinal.http.AjaxCallBack
        public void onSuccess(Object object0) {
        }
    }


    class dji.dbox.upgrade.p4.utils.DJIP4UpgradeLogUtils.1 implements DJIDataCallBack {
        final DJIP4UpgradeLogUtils jaO;

        dji.dbox.upgrade.p4.utils.DJIP4UpgradeLogUtils.1(DJIP4UpgradeLogUtils dJIP4UpgradeLogUtils0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("mInnerDownCallBack->onFailure, ccode=");
            stringBuilder0.append(ccode0);
            stringBuilder0.append(" may be down part!!!,,continue download the next");
            DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO).add(Boolean.valueOf(false));
            DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO, null);
            DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO);
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
            DataCommonGetCfgFile dataCommonGetCfgFile0 = (DataCommonGetCfgFile)DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO).peek();
            Boolean boolean0 = Boolean.valueOf(false);
            if(dataCommonGetCfgFile0 == null) {
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO).add(boolean0);
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO);
                return;
            }
            if(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO) == DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO)) {
                long v = dataCommonGetCfgFile0.getRelLength();
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO, v);
            }
            DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO, dataCommonGetCfgFile0.getBuffer(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO)));
            DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO, DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO) + ((long)DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO)));
            long v1 = dataCommonGetCfgFile0.getRemainLength();
            DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO, v1);
            try {
                this.jaO.cQN();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("writeToLocal->onFailure, IOException=");
                stringBuilder0.append(iOException0);
                stringBuilder0.append(",continue download the next");
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO).add(boolean0);
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO);
                return;
            }
            if(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jaO) == 0L) {
                this.jaO.jaF = DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwww(this.jaO);
                StringBuilder stringBuilder1 = new StringBuilder();
                stringBuilder1.append(" mTotalLen = ");
                stringBuilder1.append(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jaO));
                stringBuilder1.append("B = ");
                stringBuilder1.append(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jaO) / 0x400L / 0x400L);
                stringBuilder1.append("MB");
            }
            int v2 = (DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jaO) == 0L ? 100 : Math.round(((float)(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jaO) - DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwww(this.jaO))) * 100.0f / ((float)DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jaO)))) * 100 / DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwww(this.jaO);
            if(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwww(this.jaO) < v2) {
                this.jaO.LC = v2;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("mInnerDownCallBack->onSuccess() mProgress=");
                stringBuilder2.append(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwww(this.jaO));
                stringBuilder2.append(",mReadLen=");
                stringBuilder2.append(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO));
                stringBuilder2.append(" mBufferSize=");
                stringBuilder2.append(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO));
                stringBuilder2.append(" mRemainLen=");
                stringBuilder2.append(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwww(this.jaO));
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwww(this.jaO).onProgress(v2);
            }
            if(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwww(this.jaO) > 0L) {
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwww(this.jaO);
                return;
            }
            if(DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwww(this.jaO) == 0L) {
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO).add(Boolean.valueOf(true));
                DJIP4UpgradeLogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaO);
            }
        }
    }

}

