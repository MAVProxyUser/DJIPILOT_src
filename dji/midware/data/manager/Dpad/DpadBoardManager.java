package dji.midware.data.manager.Dpad;

import android.os.IBinder;
import android.os.Parcel;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.util.DjiSharedPreferencesManager;

public class DpadBoardManager {
    interface FanState {
        public static final int keQ;
        public static final int keR;
        public static final int keS;

    }

    public final boolean OPEN;
    private String TAG;
    private final boolean keI;
    private final boolean keJ;
    private final boolean keK;
    private final String keL;
    private final String keM;
    private int keN;
    private IBinder keO;
    private final int keP;

    public DpadBoardManager() {
        this.TAG = "DpadBoardManager";
        this.keJ = false;
        this.keL = "video_cache_fan";
        this.keM = "android.dji.server";
        this.keN = 0;
        this.keP = 2000;
        this.OPEN = true;
        if(DpadProductManager.getInstance().bGo()) {
            boolean z = this.doT();
            this.keK = z;
            this.keI = z;
            return;
        }
        throw new RuntimeException("only for isCrystalSky!!");
    }

    private void IH(int v) {
    }

    private void II(int v) {
    }

    private void cs(int v, int v1) {
        if(this.doU()) {
            Parcel parcel0 = Parcel.obtain();
            parcel0.writeInt(v);
            parcel0.writeInt(v1);
            try {
                this.keO.transact(2000, parcel0, null, 0);
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("setFanStateInner,state=");
                stringBuilder0.append(v);
            }
            catch(Exception exception0) {
                StringBuilder stringBuilder1 = new StringBuilder();
                stringBuilder1.append("ex=");
                stringBuilder1.append(exception0);
            }
            return;
        }
    }

    public void doP() {
    }

    public void doQ() {
    }

    public void doR() {
    }

    public int doS() {
    }

    private boolean doT() {
    }

    private boolean doU() {
    }

    public boolean doV() {
    }

    private static void eW(String s) {
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void qK(boolean z) {
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceManager.getContext(), "video_cache_fan", z);
    }

    private void reset() {
    }
}

