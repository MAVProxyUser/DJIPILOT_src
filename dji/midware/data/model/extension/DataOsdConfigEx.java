package dji.midware.data.model.extension;

import android.os.Handler;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataOsdGetPushConfig;
import dji.midware.interfaces.DJIDataCallBack;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DataOsdConfigEx implements DJIDataCallBack, Runnable {
    public final String TAG;
    private Handler handler;
    private static DataOsdConfigEx kHI;
    private DataOsdGetPushConfig kHJ;
    private int kzr;

    public DataOsdGetPushConfig dyb() {
        return this.kHJ;
    }

    public static DataOsdConfigEx get() {
        if(DataOsdConfigEx.kHI == null) {
            DataOsdConfigEx.kHI = new DataOsdConfigEx();
        }
        return DataOsdConfigEx.kHI;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        this.refresh();
        this.handler.postDelayed(new Runnable() {
            final DataOsdConfigEx kHK;

            @Override
            public void run() {
                this.kHK.refresh();
            }
        }, 2000L);
    }

    public void onEvent3BackgroundThread(DataOsdGetPushConfig dataOsdGetPushConfig0) {
    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onFailure(Ccode ccode0) {
    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onSuccess(Object object0) {
    }

    public void refresh() {
        if(ServiceManager.getInstance().isConnected()) {
            this.handler.removeCallbacks(this);
            this.handler.post(this);
            return;
        }
        this.handler.removeCallbacks(this);
    }

    @Override
    public void run() {
    }
}

