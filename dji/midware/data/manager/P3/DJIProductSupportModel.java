package dji.midware.data.manager.P3;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import java.util.HashMap;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIProductSupportModel implements IProductSupportModel {
    static final class SingletonHolder {
        private static final DJIProductSupportModel kgf;

        static {
        }

        static DJIProductSupportModel dpz() {
        }
    }

    public static final String kfS;
    private static final int kfT;
    private static final long kfU;
    private static final long kfV;
    private final HashMap kfW;
    private final HashMap kfX;
    private final HashMap kfY;
    private final HashMap kfZ;
    private volatile int kga;
    private volatile DroneType kgb;
    private volatile CameraType kgc;
    private final Handler.Callback kgd;
    private Handler mHandler;

    private DJIProductSupportModel() {
    }

    DJIProductSupportModel(dji.midware.data.manager.P3.DJIProductSupportModel.1 dJIProductSupportModel$10) {
    }

    private void IK(int v) {
    }

    public void Wwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneType dataOsdGetPushCommon$DroneType0) {
        this.kfW.remove(dataOsdGetPushCommon$DroneType0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIProductSupportModel dJIProductSupportModel0) {
    }

    public boolean dpu() {
    }

    public int dpv() {
    }

    private void dpw() {
    }

    private int dpx() {
    }

    private static boolean dpy() {
    }

    public static DJIProductSupportModel getInstance() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(ProductType productType0) {
    }

    public void onEvent3BackgroundThread(DJIProductRcEvent dJIProductManager$DJIProductRcEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    class dji.midware.data.manager.P3.DJIProductSupportModel.1 implements Handler.Callback {
        final DJIProductSupportModel kge;

        dji.midware.data.manager.P3.DJIProductSupportModel.1(DJIProductSupportModel dJIProductSupportModel0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

