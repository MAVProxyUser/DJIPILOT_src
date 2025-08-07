package dji.logic.mc;

import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.interfaces.DJIDataCallBack;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJILogicHomePoint {
    private static DJILogicHomePoint jSo;
    private volatile int jSp;
    private volatile int jSq;

    static {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILogicHomePoint dJILogicHomePoint0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILogicHomePoint dJILogicHomePoint0, int v) {
    }

    public void destroy() {
    }

    public static DJILogicHomePoint getInstance() {
    }

    public void init() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        this.jSp = 0;
        this.jSq = 0;
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {

        class dji.logic.mc.DJILogicHomePoint.1 implements DJIDataCallBack {
            final boolean jSr;
            final DJILogicHomePoint jSs;

            dji.logic.mc.DJILogicHomePoint.1(DJILogicHomePoint dJILogicHomePoint0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJILogicHomePoint.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jSs, 2);
                DJILogHelper.getInstance().LOGD("Hehe", "setArea isInCEArea success ", false, true);
            }
        }


        class dji.logic.mc.DJILogicHomePoint.2 implements DJIDataCallBack {
            final DJILogicHomePoint jSs;

            dji.logic.mc.DJILogicHomePoint.2(DJILogicHomePoint dJILogicHomePoint0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJILogicHomePoint.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jSs, 2);
                DJILogHelper.getInstance().LOGD("Hehe", "setArea osd isInCEArea success ", false, true);
            }
        }

    }
}

