package dji.fr.logic;

import android.content.Context;
import android.graphics.Bitmap;
import com.dji.mapkit.core.models.DJILatLng;
import dji.fr.adapter.FRAppAdapter;
import dji.fr.adapter.FRBatteryAdapter;
import dji.fr.adapter.FRCameraAdapter;
import dji.fr.adapter.FRCommonAdapter;
import dji.fr.adapter.FRFCAdapter;
import dji.fr.adapter.FRGimbalAdapter;
import dji.fr.adapter.FRMissionAdapter;
import dji.fr.adapter.FRRCAdapter;
import dji.fr.adapter.FRVisionAdapter;
import dji.fr.inject.FRLibToP3Injectable;
import dji.fr.model.PopViewItem.ErrorModel;
import dji.log.DJILogHelper;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import java.util.ArrayList;

public class FREngine {
    private static final String TAG;
    private ArrayList jdA;
    private volatile boolean jdB;
    private FRAppAdapter jdC;
    private FRVisionAdapter jdD;
    public static final String jdy;
    private static volatile FREngine jdz;
    private Context mContext;

    static {
        FREngine.TAG = FREngine.class.getSimpleName();
    }

    private FREngine(Context context0, FRLibToP3Injectable fRLibToP3Injectable0) {
    }

    public void Illllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    public void Illlllllllllllllllllllllll(Bitmap bitmap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FRLibToP3Injectable fRLibToP3Injectable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FRLibToP3Injectable fRLibToP3Injectable0) {
        if(FREngine.jdz == null) {
            Class class0 = FREngine.class;
            synchronized(class0) {
                if(FREngine.jdz == null) {
                    FREngine.jdz = new FREngine(context0, fRLibToP3Injectable0);
                }
                return;
            }
        }
        DJILogHelper.getInstance().LOGE("FREngine", "FREngine Already Init");
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ErrorModel popViewItem$ErrorModel0) {
        FRAppAdapter fRAppAdapter0 = this.jdC;
        if(fRAppAdapter0 != null && popViewItem$ErrorModel0 != null) {
            fRAppAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(popViewItem$ErrorModel0);
        }
    }

    public void cTo() {
    }

    public static boolean cTt() {
    }

    public String cTu() {
    }

    private void cTv() {
        this.jdA = new ArrayList();
        this.jdC = new FRAppAdapter(this.mContext);
        this.jdA.add(this.jdC);
        this.jdA.add(new FRBatteryAdapter(this.mContext));
        this.jdA.add(new FRCameraAdapter(this.mContext));
        this.jdA.add(new FRCommonAdapter(this.mContext));
        this.jdA.add(new FRFCAdapter(this.mContext));
        this.jdA.add(new FRGimbalAdapter(this.mContext));
        this.jdA.add(new FRRCAdapter(this.mContext));
        this.jdD = new FRVisionAdapter(this.mContext);
        this.jdA.add(this.jdD);
        this.jdA.add(new FRMissionAdapter(this.mContext));
    }

    private void cTw() {
    }

    private boolean cTx() {
    }

    private void cTy() {
    }

    private void cTz() {
    }

    public static void destroy() {
    }

    public static FREngine getInstance() {
    }

    private void init() {
    }

    private void initState() {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    private void unregisterAll() {
    }

    public void updateAppVisionWarning(String s) {
        FRAppAdapter fRAppAdapter0 = this.jdC;
        if(fRAppAdapter0 != null) {
            fRAppAdapter0.updateAppVisionWarning(s);
        }
    }
}

