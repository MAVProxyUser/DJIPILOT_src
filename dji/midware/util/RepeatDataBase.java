package dji.midware.util;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class RepeatDataBase implements DJIDataCallBack, Runnable {
    public interface Interceptor {
        boolean accept(Ccode arg1);
    }

    public final String TAG;
    private int count;
    private DJIDataSyncListener lqD;
    private DJIDataCallBack lqE;
    private Interceptor lqF;
    private int lqG;
    private int lqH;
    private String tag;

    public RepeatDataBase(DJIDataSyncListener dJIDataSyncListener0, int v, int v1, DJIDataCallBack dJIDataCallBack0) {
    }

    public RepeatDataBase(DJIDataSyncListener dJIDataSyncListener0, int v, DJIDataCallBack dJIDataCallBack0) {
    }

    public RepeatDataBase(DJIDataSyncListener dJIDataSyncListener0, DJIDataCallBack dJIDataCallBack0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
    }

    public RepeatDataBase Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interceptor repeatDataBase$Interceptor0) {
    }

    private void dJu() {

        class dji.midware.util.RepeatDataBase.1 implements DJIDataCallBack {
            final RepeatDataBase lqI;

            dji.midware.util.RepeatDataBase.1(RepeatDataBase repeatDataBase0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dJv() {

        class dji.midware.util.RepeatDataBase.2 implements DJIDataCallBack {
            final RepeatDataBase lqI;

            dji.midware.util.RepeatDataBase.2(RepeatDataBase repeatDataBase0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onFailure(Ccode ccode0) {
    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onSuccess(Object object0) {
    }

    @Override
    public void run() {
    }

    public void start() {
    }

    public RepeatDataBase zJ(String s) {
        this.tag = s;
        return this;
    }
}

