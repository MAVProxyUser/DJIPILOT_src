package dji.logic.ofdm;

import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushMaxMcs;
import dji.midware.data.model.P3.DataOsdSetMaxMcs;
import dji.midware.interfaces.DJIDataCallBack;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJILogicMaxMcs {
    private static DJILogicMaxMcs jSJ;
    private int jSK;

    static {
    }

    public static DJILogicMaxMcs getInstance() {
        DJILogicMaxMcs dJILogicMaxMcs0;
        Class class0 = DJILogicMaxMcs.class;
        synchronized(class0) {
            if(DJILogicMaxMcs.jSJ == null) {
                DJILogicMaxMcs.jSJ = new DJILogicMaxMcs();
            }
            dJILogicMaxMcs0 = DJILogicMaxMcs.jSJ;
        }
        return dJILogicMaxMcs0;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushMaxMcs dataOsdGetPushMaxMcs0) {
        int v = dataOsdGetPushMaxMcs0.getMaxMcs();
        if(this.jSK != v) {
            this.jSK = v;
            DJILogHelper.getInstance().LOGD("", "++++++++++++++++++pushMaxMcs=" + v, true, true);
            dataOsdGetPushMaxMcs0.start();
            if(v > 4) {
                DataOsdSetMaxMcs.getInstance().OB(4).start(new DJIDataCallBack() {
                    final DJILogicMaxMcs jSL;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        DJILogHelper.getInstance().LOGD("", "++++++++++++++++++setMaxMcs ok", true, true);
                    }
                });
            }
        }
    }
}

